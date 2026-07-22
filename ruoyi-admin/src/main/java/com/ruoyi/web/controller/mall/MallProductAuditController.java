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

import com.ruoyi.mall.domain.MallProductAudit;

import com.ruoyi.mall.service.IMallProductAuditService;

import com.ruoyi.mall.service.support.MallMerchantScopeService;



@RestController

@RequestMapping("/mall/productAudit")

public class MallProductAuditController extends BaseController

{

    @Autowired

    private IMallProductAuditService mallProductAuditService;



    @Autowired

    private MallMerchantScopeService merchantScopeService;



    @PreAuthorize("@ss.hasPermi('mall:productAudit:list')")

    @GetMapping("/list")

    public TableDataInfo list(MallProductAudit mallProductAudit)

    {

        merchantScopeService.applyProductAuditQueryScope(mallProductAudit);

        startPage();

        return getDataTable(mallProductAuditService.selectMallProductAuditList(mallProductAudit));

    }



    @PreAuthorize("@ss.hasPermi('mall:productAudit:export')")

    @Log(title = "ProductAudit", businessType = BusinessType.EXPORT)

    @PostMapping("/export")

    public void export(HttpServletResponse response, MallProductAudit mallProductAudit)

    {

        merchantScopeService.applyProductAuditQueryScope(mallProductAudit);

        List<MallProductAudit> list = mallProductAuditService.selectMallProductAuditList(mallProductAudit);

        new ExcelUtil<MallProductAudit>(MallProductAudit.class).exportExcel(response, list, "product_audit");

    }



    @PreAuthorize("@ss.hasPermi('mall:productAudit:query')")

    @GetMapping("/{auditId}")

    public AjaxResult getInfo(@PathVariable Long auditId)

    {

        MallProductAudit audit = mallProductAuditService.selectMallProductAuditByAuditId(auditId);

        merchantScopeService.assertProductAudit(audit);

        return success(audit);

    }



    @PreAuthorize("@ss.hasPermi('mall:productAudit:add')")

    @Log(title = "ProductAudit", businessType = BusinessType.INSERT)

    @PostMapping

    public AjaxResult add(@Validated @RequestBody MallProductAudit mallProductAudit)

    {

        merchantScopeService.assertProductId(mallProductAudit.getProductId());

        merchantScopeService.applyWriteScope(mallProductAudit);

        mallProductAudit.setCreateBy(getUsername());

        return toAjax(mallProductAuditService.insertMallProductAudit(mallProductAudit));

    }



    @PreAuthorize("@ss.hasPermi('mall:productAudit:edit')")

    @Log(title = "ProductAudit", businessType = BusinessType.UPDATE)

    @PutMapping

    public AjaxResult edit(@Validated @RequestBody MallProductAudit mallProductAudit)

    {

        MallProductAudit existing = mallProductAuditService.selectMallProductAuditByAuditId(mallProductAudit.getAuditId());

        merchantScopeService.assertProductAudit(existing);

        merchantScopeService.assertProductId(mallProductAudit.getProductId());

        merchantScopeService.applyWriteScope(mallProductAudit);

        merchantScopeService.applyMerchantProductAuditWriteRules(mallProductAudit, existing);

        if (mallProductAudit.getAuditBy() == null || mallProductAudit.getAuditBy().isEmpty())

        {

            if (mallProductAudit.getAuditStatus() != null && !"0".equals(mallProductAudit.getAuditStatus()))

            {

                mallProductAudit.setAuditBy(getUsername());

            }

        }

        mallProductAudit.setUpdateBy(getUsername());

        return toAjax(mallProductAuditService.updateMallProductAudit(mallProductAudit));

    }



    @PreAuthorize("@ss.hasPermi('mall:productAudit:remove')")

    @Log(title = "ProductAudit", businessType = BusinessType.DELETE)

    @DeleteMapping("/{auditIds}")

    public AjaxResult remove(@PathVariable Long[] auditIds)

    {

        merchantScopeService.assertProductAuditIds(auditIds);

        return toAjax(mallProductAuditService.deleteMallProductAuditByAuditIds(auditIds));

    }

}

