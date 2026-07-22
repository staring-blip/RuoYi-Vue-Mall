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
import com.ruoyi.mall.domain.MallOrderItem;
import com.ruoyi.mall.service.IMallOrderItemService;
import com.ruoyi.mall.service.support.MallMerchantScopeService;

@RestController
@RequestMapping("/mall/orderItem")
public class MallOrderItemController extends BaseController
{
    @Autowired
    private IMallOrderItemService mallOrderItemService;

    @Autowired
    private MallMerchantScopeService merchantScopeService;

    @PreAuthorize("@ss.hasPermi('mall:orderItem:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallOrderItem mallOrderItem)
    {
        merchantScopeService.applyOrderJoinQueryScope(mallOrderItem);
        startPage();
        return getDataTable(mallOrderItemService.selectMallOrderItemList(mallOrderItem));
    }

    @PreAuthorize("@ss.hasPermi('mall:orderItem:export')")
    @Log(title = "订单明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallOrderItem mallOrderItem)
    {
        merchantScopeService.applyOrderJoinQueryScope(mallOrderItem);
        List<MallOrderItem> list = mallOrderItemService.selectMallOrderItemList(mallOrderItem);
        new ExcelUtil<MallOrderItem>(MallOrderItem.class).exportExcel(response, list, "订单明细数据");
    }

    @PreAuthorize("@ss.hasPermi('mall:orderItem:query')")
    @GetMapping("/{itemId}")
    public AjaxResult getInfo(@PathVariable Long itemId)
    {
        MallOrderItem item = mallOrderItemService.selectMallOrderItemByItemId(itemId);
        if (item != null)
        {
            merchantScopeService.assertOrderId(item.getOrderId());
        }
        return success(item);
    }

    @PreAuthorize("@ss.hasPermi('mall:orderItem:add')")
    @Log(title = "订单明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallOrderItem mallOrderItem)
    {
        merchantScopeService.assertOrderId(mallOrderItem.getOrderId());
        mallOrderItem.setCreateBy(getUsername());
        return toAjax(mallOrderItemService.insertMallOrderItem(mallOrderItem));
    }

    @PreAuthorize("@ss.hasPermi('mall:orderItem:edit')")
    @Log(title = "订单明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallOrderItem mallOrderItem)
    {
        MallOrderItem existing = mallOrderItemService.selectMallOrderItemByItemId(mallOrderItem.getItemId());
        if (existing != null)
        {
            merchantScopeService.assertOrderId(existing.getOrderId());
        }
        merchantScopeService.assertOrderId(mallOrderItem.getOrderId());
        mallOrderItem.setUpdateBy(getUsername());
        return toAjax(mallOrderItemService.updateMallOrderItem(mallOrderItem));
    }

    @PreAuthorize("@ss.hasPermi('mall:orderItem:remove')")
    @Log(title = "订单明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{itemIds}")
    public AjaxResult remove(@PathVariable Long[] itemIds)
    {
        merchantScopeService.assertOrderItemIds(itemIds);
        return toAjax(mallOrderItemService.deleteMallOrderItemByItemIds(itemIds));
    }
}
