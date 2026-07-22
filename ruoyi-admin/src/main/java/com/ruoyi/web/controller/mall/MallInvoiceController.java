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

import com.ruoyi.mall.domain.MallInvoice;

import com.ruoyi.mall.service.IMallInvoiceService;

import com.ruoyi.mall.service.support.MallMerchantScopeService;



@RestController

@RequestMapping("/mall/invoice")

public class MallInvoiceController extends BaseController

{

    @Autowired

    private IMallInvoiceService mallInvoiceService;



    @Autowired

    private MallMerchantScopeService merchantScopeService;



    @PreAuthorize("@ss.hasPermi('mall:invoice:list')")

    @GetMapping("/list")

    public TableDataInfo list(MallInvoice mallInvoice)

    {

        merchantScopeService.applyOrderJoinQueryScope(mallInvoice);

        startPage();

        return getDataTable(mallInvoiceService.selectMallInvoiceList(mallInvoice));

    }



    @PreAuthorize("@ss.hasPermi('mall:invoice:export')")

    @Log(title = "Invoice", businessType = BusinessType.EXPORT)

    @PostMapping("/export")

    public void export(HttpServletResponse response, MallInvoice mallInvoice)

    {

        merchantScopeService.applyOrderJoinQueryScope(mallInvoice);

        List<MallInvoice> list = mallInvoiceService.selectMallInvoiceList(mallInvoice);

        new ExcelUtil<MallInvoice>(MallInvoice.class).exportExcel(response, list, "invoice");

    }



    @PreAuthorize("@ss.hasPermi('mall:invoice:query')")

    @GetMapping("/{invoiceId}")

    public AjaxResult getInfo(@PathVariable Long invoiceId)

    {

        MallInvoice invoice = mallInvoiceService.selectMallInvoiceByInvoiceId(invoiceId);

        if (invoice != null)

        {

            merchantScopeService.assertOrderId(invoice.getOrderId());

        }

        return success(invoice);

    }



    @PreAuthorize("@ss.hasPermi('mall:invoice:add')")

    @Log(title = "Invoice", businessType = BusinessType.INSERT)

    @PostMapping

    public AjaxResult add(@Validated @RequestBody MallInvoice mallInvoice)

    {

        merchantScopeService.assertOrderId(mallInvoice.getOrderId());

        mallInvoice.setCreateBy(getUsername());

        return toAjax(mallInvoiceService.insertMallInvoice(mallInvoice));

    }



    @PreAuthorize("@ss.hasPermi('mall:invoice:edit')")

    @Log(title = "Invoice", businessType = BusinessType.UPDATE)

    @PutMapping

    public AjaxResult edit(@Validated @RequestBody MallInvoice mallInvoice)

    {

        MallInvoice existing = mallInvoiceService.selectMallInvoiceByInvoiceId(mallInvoice.getInvoiceId());

        if (existing != null)

        {

            merchantScopeService.assertOrderId(existing.getOrderId());

        }

        merchantScopeService.assertOrderId(mallInvoice.getOrderId());

        mallInvoice.setUpdateBy(getUsername());

        return toAjax(mallInvoiceService.updateMallInvoice(mallInvoice));

    }



    @PreAuthorize("@ss.hasPermi('mall:invoice:remove')")

    @Log(title = "Invoice", businessType = BusinessType.DELETE)

    @DeleteMapping("/{invoiceIds}")

    public AjaxResult remove(@PathVariable Long[] invoiceIds)

    {

        merchantScopeService.assertInvoiceIds(invoiceIds);

        return toAjax(mallInvoiceService.deleteMallInvoiceByInvoiceIds(invoiceIds));

    }

}

