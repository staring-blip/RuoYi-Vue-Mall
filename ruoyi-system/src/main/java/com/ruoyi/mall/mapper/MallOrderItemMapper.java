package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallOrderItem;

public interface MallOrderItemMapper
{
    MallOrderItem selectMallOrderItemByItemId(Long itemId);

    List<MallOrderItem> selectMallOrderItemList(MallOrderItem mallOrderItem);

    int insertMallOrderItem(MallOrderItem mallOrderItem);

    int updateMallOrderItem(MallOrderItem mallOrderItem);

    int deleteMallOrderItemByItemId(Long itemId);

    int deleteMallOrderItemByItemIds(Long[] itemIds);
}
