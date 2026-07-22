package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallOrder;

public interface IMallOrderService
{
    MallOrder selectMallOrderByOrderId(Long orderId);

    List<MallOrder> selectMallOrderList(MallOrder mallOrder);

    boolean checkOrderNoUnique(MallOrder mallOrder);

    int insertMallOrder(MallOrder mallOrder);

    int updateMallOrder(MallOrder mallOrder);

    int shipMallOrder(MallOrder mallOrder);

    int cancelMallOrder(Long orderId, String updateBy);

    int deleteMallOrderByOrderIds(Long[] orderIds);

    int deleteMallOrderByOrderId(Long orderId);
}
