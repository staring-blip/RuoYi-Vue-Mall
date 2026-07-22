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

import com.ruoyi.mall.domain.MallShop;

import com.ruoyi.mall.service.IMallShopService;

import com.ruoyi.mall.service.support.MallMerchantScopeService;



@RestController

@RequestMapping("/mall/shop")

public class MallShopController extends BaseController

{

    @Autowired

    private IMallShopService mallShopService;



    @Autowired

    private MallMerchantScopeService merchantScopeService;



    @PreAuthorize("@ss.hasPermi('mall:shop:list')")

    @GetMapping("/list")

    public TableDataInfo list(MallShop mallShop)

    {

        merchantScopeService.applyShopQueryScope(mallShop);

        startPage();

        return getDataTable(mallShopService.selectMallShopList(mallShop));

    }



    @PreAuthorize("@ss.hasPermi('mall:shop:export')")

    @Log(title = "Shop", businessType = BusinessType.EXPORT)

    @PostMapping("/export")

    public void export(HttpServletResponse response, MallShop mallShop)

    {

        merchantScopeService.applyShopQueryScope(mallShop);

        List<MallShop> list = mallShopService.selectMallShopList(mallShop);

        new ExcelUtil<MallShop>(MallShop.class).exportExcel(response, list, "shop");

    }



    @PreAuthorize("@ss.hasPermi('mall:shop:query')")

    @GetMapping("/{shopId}")

    public AjaxResult getInfo(@PathVariable Long shopId)

    {

        MallShop shop = mallShopService.selectMallShopByShopId(shopId);

        merchantScopeService.assertShop(shop);

        return success(shop);

    }



    @PreAuthorize("@ss.hasPermi('mall:shop:add')")

    @Log(title = "Shop", businessType = BusinessType.INSERT)

    @PostMapping

    public AjaxResult add(@Validated @RequestBody MallShop mallShop)

    {

        merchantScopeService.applyWriteScope(mallShop);

        mallShop.setCreateBy(getUsername());

        return toAjax(mallShopService.insertMallShop(mallShop));

    }



    @PreAuthorize("@ss.hasPermi('mall:shop:edit')")

    @Log(title = "Shop", businessType = BusinessType.UPDATE)

    @PutMapping

    public AjaxResult edit(@Validated @RequestBody MallShop mallShop)

    {

        MallShop existing = mallShopService.selectMallShopByShopId(mallShop.getShopId());

        merchantScopeService.assertShop(existing);

        merchantScopeService.applyWriteScope(mallShop);

        merchantScopeService.applyMerchantShopWriteRules(mallShop, existing);

        mallShop.setUpdateBy(getUsername());

        return toAjax(mallShopService.updateMallShop(mallShop));

    }



    @PreAuthorize("@ss.hasPermi('mall:shop:remove')")

    @Log(title = "Shop", businessType = BusinessType.DELETE)

    @DeleteMapping("/{shopIds}")

    public AjaxResult remove(@PathVariable Long[] shopIds)

    {

        merchantScopeService.assertShopIds(shopIds);

        return toAjax(mallShopService.deleteMallShopByShopIds(shopIds));

    }

}

