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
import com.ruoyi.mall.domain.MallOrder;
import com.ruoyi.mall.service.IMallOrderService;
import com.ruoyi.mall.service.support.MallMerchantScopeService;

@RestController
@RequestMapping("/mall/order")
public class MallOrderController extends BaseController
{
    @Autowired
    private IMallOrderService mallOrderService;

    @Autowired
    private MallMerchantScopeService merchantScopeService;

    @PreAuthorize("@ss.hasPermi('mall:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallOrder mallOrder)
    {
        merchantScopeService.applyOrderQueryScope(mallOrder);
        startPage();
        return getDataTable(mallOrderService.selectMallOrderList(mallOrder));
    }

    @PreAuthorize("@ss.hasPermi('mall:order:export')")
    @Log(title = "Order", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallOrder mallOrder)
    {
        merchantScopeService.applyOrderQueryScope(mallOrder);
        List<MallOrder> list = mallOrderService.selectMallOrderList(mallOrder);
        new ExcelUtil<MallOrder>(MallOrder.class).exportExcel(response, list, "order_data");
    }

    @PreAuthorize("@ss.hasPermi('mall:order:query')")
    @GetMapping("/{orderId}")
    public AjaxResult getInfo(@PathVariable Long orderId)
    {
        MallOrder order = mallOrderService.selectMallOrderByOrderId(orderId);
        merchantScopeService.assertOrder(order);
        return success(order);
    }

    @PreAuthorize("@ss.hasPermi('mall:order:add')")
    @Log(title = "Order", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallOrder mallOrder)
    {
        merchantScopeService.applyWriteScope(mallOrder);
        if (!mallOrderService.checkOrderNoUnique(mallOrder))
        {
            return error("order no already exists: " + mallOrder.getOrderNo());
        }
        mallOrder.setCreateBy(getUsername());
        return toAjax(mallOrderService.insertMallOrder(mallOrder));
    }

    @PreAuthorize("@ss.hasPermi('mall:order:edit')")
    @Log(title = "Order", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallOrder mallOrder)
    {
        MallOrder existing = mallOrderService.selectMallOrderByOrderId(mallOrder.getOrderId());
        merchantScopeService.assertOrder(existing);
        merchantScopeService.applyWriteScope(mallOrder);
        merchantScopeService.applyMerchantOrderWriteRules(mallOrder, existing);
        if (!mallOrderService.checkOrderNoUnique(mallOrder))
        {
            return error("order no already exists: " + mallOrder.getOrderNo());
        }
        mallOrder.setUpdateBy(getUsername());
        return toAjax(mallOrderService.updateMallOrder(mallOrder));
    }

    @PreAuthorize("@ss.hasPermi('mall:order:ship')")
    @Log(title = "Order Ship", businessType = BusinessType.UPDATE)
    @PutMapping("/ship")
    public AjaxResult ship(@RequestBody MallOrder mallOrder)
    {
        MallOrder existing = mallOrderService.selectMallOrderByOrderId(mallOrder.getOrderId());
        merchantScopeService.assertOrder(existing);
        mallOrder.setUpdateBy(getUsername());
        return toAjax(mallOrderService.shipMallOrder(mallOrder));
    }

    @PreAuthorize("@ss.hasPermi('mall:order:cancel')")
    @Log(title = "Order Cancel", businessType = BusinessType.UPDATE)
    @PutMapping("/cancel/{orderId}")
    public AjaxResult cancel(@PathVariable Long orderId)
    {
        merchantScopeService.assertOrderId(orderId);
        return toAjax(mallOrderService.cancelMallOrder(orderId, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('mall:order:remove')")
    @Log(title = "Order", businessType = BusinessType.DELETE)
    @DeleteMapping("/{orderIds}")
    public AjaxResult remove(@PathVariable Long[] orderIds)
    {
        merchantScopeService.assertOrderIds(orderIds);
        return toAjax(mallOrderService.deleteMallOrderByOrderIds(orderIds));
    }
}
