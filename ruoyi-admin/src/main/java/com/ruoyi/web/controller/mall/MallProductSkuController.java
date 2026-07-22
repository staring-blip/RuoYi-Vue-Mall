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

import com.ruoyi.mall.domain.MallProductSku;

import com.ruoyi.mall.service.IMallProductSkuService;

import com.ruoyi.mall.service.support.MallMerchantScopeService;



@RestController

@RequestMapping("/mall/productSku")

public class MallProductSkuController extends BaseController

{

    @Autowired

    private IMallProductSkuService mallProductSkuService;



    @Autowired

    private MallMerchantScopeService merchantScopeService;



    @PreAuthorize("@ss.hasPermi('mall:productSku:list')")

    @GetMapping("/list")

    public TableDataInfo list(MallProductSku mallProductSku)

    {

        merchantScopeService.applyJoinQueryScope(mallProductSku);

        startPage();

        return getDataTable(mallProductSkuService.selectMallProductSkuList(mallProductSku));

    }



    @PreAuthorize("@ss.hasPermi('mall:productSku:export')")

    @Log(title = "SKU管理", businessType = BusinessType.EXPORT)

    @PostMapping("/export")

    public void export(HttpServletResponse response, MallProductSku mallProductSku)

    {

        merchantScopeService.applyJoinQueryScope(mallProductSku);

        List<MallProductSku> list = mallProductSkuService.selectMallProductSkuList(mallProductSku);

        new ExcelUtil<MallProductSku>(MallProductSku.class).exportExcel(response, list, "SKU数据");

    }



    @PreAuthorize("@ss.hasPermi('mall:productSku:query')")

    @GetMapping("/{skuId}")

    public AjaxResult getInfo(@PathVariable Long skuId)

    {

        MallProductSku sku = mallProductSkuService.selectMallProductSkuBySkuId(skuId);

        if (sku != null)

        {

            merchantScopeService.assertProductId(sku.getProductId());

        }

        return success(sku);

    }



    @PreAuthorize("@ss.hasPermi('mall:productSku:add')")

    @Log(title = "SKU管理", businessType = BusinessType.INSERT)

    @PostMapping

    public AjaxResult add(@Validated @RequestBody MallProductSku mallProductSku)

    {

        merchantScopeService.assertProductId(mallProductSku.getProductId());

        mallProductSku.setCreateBy(getUsername());

        return toAjax(mallProductSkuService.insertMallProductSku(mallProductSku));

    }



    @PreAuthorize("@ss.hasPermi('mall:productSku:edit')")

    @Log(title = "SKU管理", businessType = BusinessType.UPDATE)

    @PutMapping

    public AjaxResult edit(@Validated @RequestBody MallProductSku mallProductSku)

    {

        MallProductSku existing = mallProductSkuService.selectMallProductSkuBySkuId(mallProductSku.getSkuId());

        if (existing != null)

        {

            merchantScopeService.assertProductId(existing.getProductId());

        }

        merchantScopeService.assertProductId(mallProductSku.getProductId());

        mallProductSku.setUpdateBy(getUsername());

        return toAjax(mallProductSkuService.updateMallProductSku(mallProductSku));

    }



    @PreAuthorize("@ss.hasPermi('mall:productSku:remove')")

    @Log(title = "SKU管理", businessType = BusinessType.DELETE)

    @DeleteMapping("/{skuIds}")

    public AjaxResult remove(@PathVariable Long[] skuIds)

    {

        for (Long skuId : skuIds)

        {

            MallProductSku sku = mallProductSkuService.selectMallProductSkuBySkuId(skuId);

            if (sku != null)

            {

                merchantScopeService.assertProductId(sku.getProductId());

            }

        }

        return toAjax(mallProductSkuService.deleteMallProductSkuBySkuIds(skuIds));

    }

}


