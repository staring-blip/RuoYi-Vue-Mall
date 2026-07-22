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
import com.ruoyi.mall.domain.MallMerchant;
import com.ruoyi.mall.service.IMallMerchantService;

@RestController
@RequestMapping("/mall/merchant")
public class MallMerchantController extends BaseController
{
    @Autowired
    private IMallMerchantService mallMerchantService;

    @PreAuthorize("@ss.hasPermi('mall:merchant:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallMerchant mallMerchant)
    {
        startPage();
        return getDataTable(mallMerchantService.selectMallMerchantList(mallMerchant));
    }

    @PreAuthorize("@ss.hasPermi('mall:merchant:export')")
    @Log(title = "Merchant", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallMerchant mallMerchant)
    {
        List<MallMerchant> list = mallMerchantService.selectMallMerchantList(mallMerchant);
        new ExcelUtil<MallMerchant>(MallMerchant.class).exportExcel(response, list, "merchant");
    }

    @PreAuthorize("@ss.hasPermi('mall:merchant:query')")
    @GetMapping("/{merchantId}")
    public AjaxResult getInfo(@PathVariable Long merchantId)
    {
        return success(mallMerchantService.selectMallMerchantByMerchantId(merchantId));
    }

    @PreAuthorize("@ss.hasPermi('mall:merchant:add')")
    @Log(title = "Merchant", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallMerchant mallMerchant)
    {
        if (!mallMerchantService.checkLicenseNoUnique(mallMerchant))
        {
            return error("add failed, license no already exists");
        }
        mallMerchant.setCreateBy(getUsername());
        return toAjax(mallMerchantService.insertMallMerchant(mallMerchant));
    }

    @PreAuthorize("@ss.hasPermi('mall:merchant:edit')")
    @Log(title = "Merchant", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallMerchant mallMerchant)
    {
        if (!mallMerchantService.checkLicenseNoUnique(mallMerchant))
        {
            return error("update failed, license no already exists");
        }
        mallMerchant.setUpdateBy(getUsername());
        return toAjax(mallMerchantService.updateMallMerchant(mallMerchant));
    }

    @PreAuthorize("@ss.hasPermi('mall:merchant:remove')")
    @Log(title = "Merchant", businessType = BusinessType.DELETE)
    @DeleteMapping("/{merchantIds}")
    public AjaxResult remove(@PathVariable Long[] merchantIds)
    {
        return toAjax(mallMerchantService.deleteMallMerchantByMerchantIds(merchantIds));
    }
}
