package com.ruoyi.mall.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallOrderItem;
import com.ruoyi.mall.mapper.MallOrderItemMapper;
import com.ruoyi.mall.service.IMallOrderItemService;

@Service
public class MallOrderItemServiceImpl implements IMallOrderItemService
{
    @Autowired
    private MallOrderItemMapper mallOrderItemMapper;

    @Override
    public MallOrderItem selectMallOrderItemByItemId(Long itemId)
    {
        return mallOrderItemMapper.selectMallOrderItemByItemId(itemId);
    }

    @Override
    public List<MallOrderItem> selectMallOrderItemList(MallOrderItem mallOrderItem)
    {
        return mallOrderItemMapper.selectMallOrderItemList(mallOrderItem);
    }

    @Override
    public int insertMallOrderItem(MallOrderItem mallOrderItem)
    {
        fillTotalAmount(mallOrderItem);
        return mallOrderItemMapper.insertMallOrderItem(mallOrderItem);
    }

    @Override
    public int updateMallOrderItem(MallOrderItem mallOrderItem)
    {
        fillTotalAmount(mallOrderItem);
        return mallOrderItemMapper.updateMallOrderItem(mallOrderItem);
    }

    @Override
    public int deleteMallOrderItemByItemIds(Long[] itemIds)
    {
        return mallOrderItemMapper.deleteMallOrderItemByItemIds(itemIds);
    }

    @Override
    public int deleteMallOrderItemByItemId(Long itemId)
    {
        return mallOrderItemMapper.deleteMallOrderItemByItemId(itemId);
    }

    private void fillTotalAmount(MallOrderItem mallOrderItem)
    {
        if (StringUtils.isNotNull(mallOrderItem.getPrice()) && StringUtils.isNotNull(mallOrderItem.getQuantity()))
        {
            mallOrderItem.setTotalAmount(mallOrderItem.getPrice().multiply(new BigDecimal(mallOrderItem.getQuantity())));
        }
    }
}
