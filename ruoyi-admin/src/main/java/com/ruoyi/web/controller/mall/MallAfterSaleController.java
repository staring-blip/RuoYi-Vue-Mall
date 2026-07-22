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
import com.ruoyi.mall.domain.MallAfterSale;
import com.ruoyi.mall.service.IMallAfterSaleService;
import com.ruoyi.mall.service.support.MallMerchantScopeService;

@RestController
@RequestMapping("/mall/afterSale")
public class MallAfterSaleController extends BaseController
{
    @Autowired
    private IMallAfterSaleService mallAfterSaleService;

    @Autowired
    private MallMerchantScopeService merchantScopeService;

    @PreAuthorize("@ss.hasPermi('mall:afterSale:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallAfterSale mallAfterSale)
    {
        merchantScopeService.applyOrderJoinQueryScope(mallAfterSale);
        startPage();
        return getDataTable(mallAfterSaleService.selectMallAfterSaleList(mallAfterSale));
    }

    @PreAuthorize("@ss.hasPermi('mall:afterSale:export')")
    @Log(title = "售后管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallAfterSale mallAfterSale)
    {
        merchantScopeService.applyOrderJoinQueryScope(mallAfterSale);
        List<MallAfterSale> list = mallAfterSaleService.selectMallAfterSaleList(mallAfterSale);
        new ExcelUtil<MallAfterSale>(MallAfterSale.class).exportExcel(response, list, "售后数据");
    }

    @PreAuthorize("@ss.hasPermi('mall:afterSale:query')")
    @GetMapping("/{afterSaleId}")
    public AjaxResult getInfo(@PathVariable Long afterSaleId)
    {
        MallAfterSale afterSale = mallAfterSaleService.selectMallAfterSaleByAfterSaleId(afterSaleId);
        if (afterSale != null)
        {
            merchantScopeService.assertOrderId(afterSale.getOrderId());
        }
        return success(afterSale);
    }

    @PreAuthorize("@ss.hasPermi('mall:afterSale:add')")
    @Log(title = "售后管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallAfterSale mallAfterSale)
    {
        merchantScopeService.assertOrderId(mallAfterSale.getOrderId());
        mallAfterSale.setCreateBy(getUsername());
        return toAjax(mallAfterSaleService.insertMallAfterSale(mallAfterSale));
    }

    @PreAuthorize("@ss.hasPermi('mall:afterSale:edit')")
    @Log(title = "售后管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallAfterSale mallAfterSale)
    {
        MallAfterSale existing = mallAfterSaleService.selectMallAfterSaleByAfterSaleId(mallAfterSale.getAfterSaleId());
        if (existing != null)
        {
            merchantScopeService.assertOrderId(existing.getOrderId());
        }
        merchantScopeService.assertOrderId(mallAfterSale.getOrderId());
        mallAfterSale.setUpdateBy(getUsername());
        return toAjax(mallAfterSaleService.updateMallAfterSale(mallAfterSale));
    }

    @PreAuthorize("@ss.hasPermi('mall:afterSale:remove')")
    @Log(title = "售后管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{afterSaleIds}")
    public AjaxResult remove(@PathVariable Long[] afterSaleIds)
    {
        merchantScopeService.assertAfterSaleIds(afterSaleIds);
        return toAjax(mallAfterSaleService.deleteMallAfterSaleByAfterSaleIds(afterSaleIds));
    }
}
