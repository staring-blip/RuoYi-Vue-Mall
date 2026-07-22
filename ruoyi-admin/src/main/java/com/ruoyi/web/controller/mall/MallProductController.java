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

import com.ruoyi.mall.domain.MallProduct;

import com.ruoyi.mall.service.IMallProductService;

import com.ruoyi.mall.service.support.MallMerchantScopeService;



@RestController

@RequestMapping("/mall/product")

public class MallProductController extends BaseController

{

    @Autowired

    private IMallProductService mallProductService;



    @Autowired

    private MallMerchantScopeService merchantScopeService;



    @PreAuthorize("@ss.hasPermi('mall:product:list')")

    @GetMapping("/list")

    public TableDataInfo list(MallProduct mallProduct)

    {

        merchantScopeService.applyProductQueryScope(mallProduct);

        startPage();

        return getDataTable(mallProductService.selectMallProductList(mallProduct));

    }



    @PreAuthorize("@ss.hasPermi('mall:product:export')")

    @Log(title = "商品管理", businessType = BusinessType.EXPORT)

    @PostMapping("/export")

    public void export(HttpServletResponse response, MallProduct mallProduct)

    {

        merchantScopeService.applyProductQueryScope(mallProduct);

        List<MallProduct> list = mallProductService.selectMallProductList(mallProduct);

        new ExcelUtil<MallProduct>(MallProduct.class).exportExcel(response, list, "商品数据");

    }



    @PreAuthorize("@ss.hasPermi('mall:product:query')")

    @GetMapping("/{productId}")

    public AjaxResult getInfo(@PathVariable Long productId)

    {

        MallProduct product = mallProductService.selectMallProductByProductId(productId);

        merchantScopeService.assertProduct(product);

        return success(product);

    }



    @PreAuthorize("@ss.hasPermi('mall:product:add')")

    @Log(title = "商品管理", businessType = BusinessType.INSERT)

    @PostMapping

    public AjaxResult add(@Validated @RequestBody MallProduct mallProduct)

    {

        merchantScopeService.applyWriteScope(mallProduct);

        merchantScopeService.applyMerchantProductWriteRules(mallProduct, null, true);

        mallProduct.setCreateBy(getUsername());

        return toAjax(mallProductService.insertMallProduct(mallProduct));

    }



    @PreAuthorize("@ss.hasPermi('mall:product:edit')")

    @Log(title = "商品管理", businessType = BusinessType.UPDATE)

    @PutMapping

    public AjaxResult edit(@Validated @RequestBody MallProduct mallProduct)

    {

        MallProduct existing = mallProductService.selectMallProductByProductId(mallProduct.getProductId());

        merchantScopeService.assertProduct(existing);

        merchantScopeService.applyWriteScope(mallProduct);

        merchantScopeService.applyMerchantProductWriteRules(mallProduct, existing, false);

        mallProduct.setUpdateBy(getUsername());

        return toAjax(mallProductService.updateMallProduct(mallProduct));

    }



    @PreAuthorize("@ss.hasPermi('mall:product:remove')")

    @Log(title = "商品管理", businessType = BusinessType.DELETE)

    @DeleteMapping("/{productIds}")

    public AjaxResult remove(@PathVariable Long[] productIds)

    {

        merchantScopeService.assertProductIds(productIds);

        return toAjax(mallProductService.deleteMallProductByProductIds(productIds));

    }

}


