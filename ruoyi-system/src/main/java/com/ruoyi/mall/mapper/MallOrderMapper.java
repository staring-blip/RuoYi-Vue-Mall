package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallOrder;

public interface MallOrderMapper
{
    MallOrder selectMallOrderByOrderId(Long orderId);

    MallOrder checkOrderNoUnique(String orderNo);

    List<MallOrder> selectMallOrderList(MallOrder mallOrder);

    int insertMallOrder(MallOrder mallOrder);

    int updateMallOrder(MallOrder mallOrder);

    int deleteMallOrderByOrderId(Long orderId);

    int deleteMallOrderByOrderIds(Long[] orderIds);
}
