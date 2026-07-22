# ���� B5.5��������· API �̻������飨���� 8081 ���У���֤���ѹرգ�
# �÷���powershell -ExecutionPolicy Bypass -File scripts/verify_taskB55_api_scope.ps1

$base = "http://127.0.0.1:8081"
$headers = @{ "Content-Type" = "application/json" }

function Login-Merchant {
    param([string]$Username)
    $body = @{ username = $Username; password = "admin123"; code = ""; uuid = "" } | ConvertTo-Json
    $resp = Invoke-RestMethod -Uri "$base/login" -Method Post -Headers $headers -Body $body
    if (-not $resp.token) { throw "login failed for $Username : $($resp | ConvertTo-Json -Compress)" }
    return @{ Authorization = "Bearer $($resp.token)" }
}

function Get-ListTotal {
    param([hashtable]$AuthHeaders, [string]$Path)
    $resp = Invoke-RestMethod -Uri "$base$Path?pageNum=1&pageSize=100" -Headers $AuthHeaders
    return [int]$resp.total
}

function Get-DetailCode {
    param([hashtable]$AuthHeaders, [string]$Path)
    try {
        Invoke-WebRequest -Uri "$base$Path" -Headers $AuthHeaders -UseBasicParsing | Out-Null
        return 200
    } catch {
        if ($_.Exception.Response) { return [int]$_.Exception.Response.StatusCode.value__ }
        return 0
    }
}

Write-Host "=== merchant1 list counts ==="
$h1 = Login-Merchant "merchant1"
Write-Host ("order:      {0}" -f (Get-ListTotal $h1 "/mall/order/list"))
Write-Host ("orderItem:  {0}" -f (Get-ListTotal $h1 "/mall/orderItem/list"))
Write-Host ("afterSale:  {0}" -f (Get-ListTotal $h1 "/mall/afterSale/list"))
Write-Host ("payLog:     {0}" -f (Get-ListTotal $h1 "/mall/payLog/list"))

Write-Host "`n=== merchant1 forbidden detail (expect 403) ==="
Write-Host ("order/3:       {0}" -f (Get-DetailCode $h1 "/mall/order/3"))
Write-Host ("orderItem/3:   {0}" -f (Get-DetailCode $h1 "/mall/orderItem/3"))
Write-Host ("afterSale/3:   {0}" -f (Get-DetailCode $h1 "/mall/afterSale/3"))
Write-Host ("payLog/2:      {0}" -f (Get-DetailCode $h1 "/mall/payLog/2"))

Write-Host "`n=== merchant2 list counts ==="
$h2 = Login-Merchant "merchant2"
Write-Host ("order:      {0}" -f (Get-ListTotal $h2 "/mall/order/list"))
Write-Host ("orderItem:  {0}" -f (Get-ListTotal $h2 "/mall/orderItem/list"))
Write-Host ("afterSale:  {0}" -f (Get-ListTotal $h2 "/mall/afterSale/list"))
Write-Host ("payLog:     {0}" -f (Get-ListTotal $h2 "/mall/payLog/list"))

Write-Host "`nDone."
