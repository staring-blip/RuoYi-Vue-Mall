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

import com.ruoyi.mall.domain.MallQa;

import com.ruoyi.mall.service.IMallQaService;

import com.ruoyi.mall.service.support.MallMerchantScopeService;



@RestController

@RequestMapping("/mall/qa")

public class MallQaController extends BaseController

{

    @Autowired

    private IMallQaService mallQaService;



    @Autowired

    private MallMerchantScopeService merchantScopeService;



    @PreAuthorize("@ss.hasPermi('mall:qa:list')")

    @GetMapping("/list")

    public TableDataInfo list(MallQa mallQa)

    {

        merchantScopeService.applyJoinQueryScope(mallQa);

        startPage();

        return getDataTable(mallQaService.selectMallQaList(mallQa));

    }



    @PreAuthorize("@ss.hasPermi('mall:qa:export')")

    @Log(title = "Product QA", businessType = BusinessType.EXPORT)

    @PostMapping("/export")

    public void export(HttpServletResponse response, MallQa mallQa)

    {

        merchantScopeService.applyJoinQueryScope(mallQa);

        List<MallQa> list = mallQaService.selectMallQaList(mallQa);

        new ExcelUtil<MallQa>(MallQa.class).exportExcel(response, list, "product_qa");

    }



    @PreAuthorize("@ss.hasPermi('mall:qa:query')")

    @GetMapping("/{qaId}")

    public AjaxResult getInfo(@PathVariable Long qaId)

    {

        MallQa qa = mallQaService.selectMallQaByQaId(qaId);

        if (qa != null)

        {

            merchantScopeService.assertProductId(qa.getProductId());

        }

        return success(qa);

    }



    @PreAuthorize("@ss.hasPermi('mall:qa:add')")

    @Log(title = "Product QA", businessType = BusinessType.INSERT)

    @PostMapping

    public AjaxResult add(@Validated @RequestBody MallQa mallQa)

    {

        merchantScopeService.assertProductId(mallQa.getProductId());

        mallQa.setCreateBy(getUsername());

        return toAjax(mallQaService.insertMallQa(mallQa));

    }



    @PreAuthorize("@ss.hasPermi('mall:qa:edit')")

    @Log(title = "Product QA", businessType = BusinessType.UPDATE)

    @PutMapping

    public AjaxResult edit(@Validated @RequestBody MallQa mallQa)

    {

        MallQa existing = mallQaService.selectMallQaByQaId(mallQa.getQaId());

        if (existing != null)

        {

            merchantScopeService.assertProductId(existing.getProductId());

        }

        merchantScopeService.assertProductId(mallQa.getProductId());

        mallQa.setUpdateBy(getUsername());

        return toAjax(mallQaService.updateMallQa(mallQa));

    }



    @PreAuthorize("@ss.hasPermi('mall:qa:remove')")

    @Log(title = "Product QA", businessType = BusinessType.DELETE)

    @DeleteMapping("/{qaIds}")

    public AjaxResult remove(@PathVariable Long[] qaIds)

    {

        for (Long qaId : qaIds)

        {

            MallQa qa = mallQaService.selectMallQaByQaId(qaId);

            if (qa != null)

            {

                merchantScopeService.assertProductId(qa.getProductId());

            }

        }

        return toAjax(mallQaService.deleteMallQaByQaIds(qaIds));

    }

}


