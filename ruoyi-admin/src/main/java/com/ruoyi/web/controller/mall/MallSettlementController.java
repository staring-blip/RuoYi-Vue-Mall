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

import com.ruoyi.mall.domain.MallSettlement;

import com.ruoyi.mall.service.IMallSettlementService;

import com.ruoyi.mall.service.support.MallMerchantScopeService;



@RestController

@RequestMapping("/mall/settlement")

public class MallSettlementController extends BaseController

{

    @Autowired

    private IMallSettlementService mallSettlementService;



    @Autowired

    private MallMerchantScopeService merchantScopeService;



    @PreAuthorize("@ss.hasPermi('mall:settlement:list')")

    @GetMapping("/list")

    public TableDataInfo list(MallSettlement mallSettlement)

    {

        merchantScopeService.applySettlementQueryScope(mallSettlement);

        startPage();

        return getDataTable(mallSettlementService.selectMallSettlementList(mallSettlement));

    }



    @PreAuthorize("@ss.hasPermi('mall:settlement:export')")

    @Log(title = "Settlement", businessType = BusinessType.EXPORT)

    @PostMapping("/export")

    public void export(HttpServletResponse response, MallSettlement mallSettlement)

    {

        merchantScopeService.applySettlementQueryScope(mallSettlement);

        List<MallSettlement> list = mallSettlementService.selectMallSettlementList(mallSettlement);

        new ExcelUtil<MallSettlement>(MallSettlement.class).exportExcel(response, list, "settlement");

    }



    @PreAuthorize("@ss.hasPermi('mall:settlement:query')")

    @GetMapping("/{settlementId}")

    public AjaxResult getInfo(@PathVariable Long settlementId)

    {

        MallSettlement settlement = mallSettlementService.selectMallSettlementBySettlementId(settlementId);

        merchantScopeService.assertSettlement(settlement);

        return success(settlement);

    }



    @PreAuthorize("@ss.hasPermi('mall:settlement:add')")

    @Log(title = "Settlement", businessType = BusinessType.INSERT)

    @PostMapping

    public AjaxResult add(@Validated @RequestBody MallSettlement mallSettlement)

    {

        merchantScopeService.applyWriteScope(mallSettlement);

        if (!mallSettlementService.checkMerchantPeriodUnique(mallSettlement))

        {

            return error("add failed, settlement for merchant and period already exists");

        }

        mallSettlement.setCreateBy(getUsername());

        return toAjax(mallSettlementService.insertMallSettlement(mallSettlement));

    }



    @PreAuthorize("@ss.hasPermi('mall:settlement:edit')")

    @Log(title = "Settlement", businessType = BusinessType.UPDATE)

    @PutMapping

    public AjaxResult edit(@Validated @RequestBody MallSettlement mallSettlement)

    {

        MallSettlement existing = mallSettlementService.selectMallSettlementBySettlementId(mallSettlement.getSettlementId());

        merchantScopeService.assertSettlement(existing);

        merchantScopeService.applyWriteScope(mallSettlement);

        merchantScopeService.applyMerchantSettlementWriteRules(mallSettlement, existing);

        if (!mallSettlementService.checkMerchantPeriodUnique(mallSettlement))

        {

            return error("update failed, settlement for merchant and period already exists");

        }

        mallSettlement.setUpdateBy(getUsername());

        return toAjax(mallSettlementService.updateMallSettlement(mallSettlement));

    }



    @PreAuthorize("@ss.hasPermi('mall:settlement:remove')")

    @Log(title = "Settlement", businessType = BusinessType.DELETE)

    @DeleteMapping("/{settlementIds}")

    public AjaxResult remove(@PathVariable Long[] settlementIds)

    {

        merchantScopeService.assertSettlementIds(settlementIds);

        return toAjax(mallSettlementService.deleteMallSettlementBySettlementIds(settlementIds));

    }

}

