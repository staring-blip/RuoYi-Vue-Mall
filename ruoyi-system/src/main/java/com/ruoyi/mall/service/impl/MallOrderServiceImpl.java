package com.ruoyi.mall.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallOrder;
import com.ruoyi.mall.mapper.MallOrderMapper;
import com.ruoyi.mall.service.IMallOrderService;

@Service
public class MallOrderServiceImpl implements IMallOrderService
{
    @Autowired
    private MallOrderMapper mallOrderMapper;

    @Override
    public MallOrder selectMallOrderByOrderId(Long orderId)
    {
        return mallOrderMapper.selectMallOrderByOrderId(orderId);
    }

    @Override
    public List<MallOrder> selectMallOrderList(MallOrder mallOrder)
    {
        return mallOrderMapper.selectMallOrderList(mallOrder);
    }

    @Override
    public boolean checkOrderNoUnique(MallOrder mallOrder)
    {
        Long orderId = StringUtils.isNull(mallOrder.getOrderId()) ? -1L : mallOrder.getOrderId();
        MallOrder info = mallOrderMapper.checkOrderNoUnique(mallOrder.getOrderNo());
        if (StringUtils.isNotNull(info) && info.getOrderId().longValue() != orderId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallOrder(MallOrder mallOrder)
    {
        return mallOrderMapper.insertMallOrder(mallOrder);
    }

    @Override
    public int updateMallOrder(MallOrder mallOrder)
    {
        return mallOrderMapper.updateMallOrder(mallOrder);
    }

    @Override
    public int shipMallOrder(MallOrder mallOrder)
    {
        MallOrder dbOrder = mallOrderMapper.selectMallOrderByOrderId(mallOrder.getOrderId());
        if (dbOrder == null)
        {
            throw new ServiceException("order not found");
        }
        if (!"1".equals(dbOrder.getOrderStatus()))
        {
            throw new ServiceException("only pending shipment orders can be shipped");
        }
        MallOrder update = new MallOrder();
        update.setOrderId(mallOrder.getOrderId());
        update.setOrderStatus("2");
        update.setExpressCompany(mallOrder.getExpressCompany());
        update.setExpressNo(mallOrder.getExpressNo());
        update.setDeliveryTime(new Date());
        update.setUpdateBy(mallOrder.getUpdateBy());
        return mallOrderMapper.updateMallOrder(update);
    }

    @Override
    public int cancelMallOrder(Long orderId, String updateBy)
    {
        MallOrder dbOrder = mallOrderMapper.selectMallOrderByOrderId(orderId);
        if (dbOrder == null)
        {
            throw new ServiceException("order not found");
        }
        if (!"0".equals(dbOrder.getOrderStatus()) && !"1".equals(dbOrder.getOrderStatus()))
        {
            throw new ServiceException("only pending payment or pending shipment orders can be cancelled");
        }
        MallOrder update = new MallOrder();
        update.setOrderId(orderId);
        update.setOrderStatus("4");
        update.setUpdateBy(updateBy);
        return mallOrderMapper.updateMallOrder(update);
    }

    @Override
    public int deleteMallOrderByOrderIds(Long[] orderIds)
    {
        return mallOrderMapper.deleteMallOrderByOrderIds(orderIds);
    }

    @Override
    public int deleteMallOrderByOrderId(Long orderId)
    {
        return mallOrderMapper.deleteMallOrderByOrderId(orderId);
    }
}
