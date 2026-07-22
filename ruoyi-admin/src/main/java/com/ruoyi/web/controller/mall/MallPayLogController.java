package com.ruoyi.web.controller.mall;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mall.domain.MallPayLog;
import com.ruoyi.mall.service.IMallPayLogService;
import com.ruoyi.mall.service.support.MallMerchantScopeService;

/**
 * Payment log controller
 */
@RestController
@RequestMapping("/mall/payLog")
public class MallPayLogController extends BaseController
{
    @Autowired
    private IMallPayLogService mallPayLogService;

    @Autowired
    private MallMerchantScopeService merchantScopeService;

    @PreAuthorize("@ss.hasPermi('mall:payLog:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallPayLog mallPayLog)
    {
        merchantScopeService.applyOrderJoinQueryScope(mallPayLog);
        startPage();
        return getDataTable(mallPayLogService.selectMallPayLogList(mallPayLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:payLog:export')")
    @Log(title = "PayLog", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallPayLog mallPayLog)
    {
        merchantScopeService.applyOrderJoinQueryScope(mallPayLog);
        List<MallPayLog> list = mallPayLogService.selectMallPayLogList(mallPayLog);
        new ExcelUtil<MallPayLog>(MallPayLog.class).exportExcel(response, list, "pay_log");
    }

    @PreAuthorize("@ss.hasPermi('mall:payLog:query')")
    @GetMapping("/{logId}")
    public AjaxResult getInfo(@PathVariable Long logId)
    {
        MallPayLog payLog = mallPayLogService.selectMallPayLogByLogId(logId);
        if (payLog != null)
        {
            merchantScopeService.assertOrderId(payLog.getOrderId());
        }
        return success(payLog);
    }

    @PreAuthorize("@ss.hasPermi('mall:payLog:add')")
    @Log(title = "PayLog", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallPayLog mallPayLog)
    {
        merchantScopeService.assertOrderId(mallPayLog.getOrderId());
        if (!mallPayLogService.checkPayNoUnique(mallPayLog))
        {
            return error("add failed, pay no already exists");
        }
        mallPayLog.setCreateBy(getUsername());
        return toAjax(mallPayLogService.insertMallPayLog(mallPayLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:payLog:edit')")
    @Log(title = "PayLog", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallPayLog mallPayLog)
    {
        MallPayLog existing = mallPayLogService.selectMallPayLogByLogId(mallPayLog.getLogId());
        if (existing != null)
        {
            merchantScopeService.assertOrderId(existing.getOrderId());
        }
        merchantScopeService.assertOrderId(mallPayLog.getOrderId());
        if (!mallPayLogService.checkPayNoUnique(mallPayLog))
        {
            return error("update failed, pay no already exists");
        }
        mallPayLog.setUpdateBy(getUsername());
        return toAjax(mallPayLogService.updateMallPayLog(mallPayLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:payLog:remove')")
    @Log(title = "PayLog", businessType = BusinessType.DELETE)
    @DeleteMapping("/{logIds}")
    public AjaxResult remove(@PathVariable Long[] logIds)
    {
        merchantScopeService.assertPayLogIds(logIds);
        return toAjax(mallPayLogService.deleteMallPayLogByLogIds(logIds));
    }
}
