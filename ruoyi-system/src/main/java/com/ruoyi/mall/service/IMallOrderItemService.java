package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallOrderItem;

public interface IMallOrderItemService
{
    MallOrderItem selectMallOrderItemByItemId(Long itemId);

    List<MallOrderItem> selectMallOrderItemList(MallOrderItem mallOrderItem);

    int insertMallOrderItem(MallOrderItem mallOrderItem);

    int updateMallOrderItem(MallOrderItem mallOrderItem);

    int deleteMallOrderItemByItemIds(Long[] itemIds);

    int deleteMallOrderItemByItemId(Long itemId);
}
