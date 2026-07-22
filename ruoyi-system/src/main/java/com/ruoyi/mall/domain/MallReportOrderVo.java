package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import com.ruoyi.common.annotation.Excel;

/**
 * Order report row
 */
public class MallReportOrderVo
{
    @Excel(name = "stat date")
    private String statDate;

    @Excel(name = "order count")
    private Long orderCount;

    @Excel(name = "paid count")
    private Long paidCount;

    @Excel(name = "paid amount")
    private BigDecimal paidAmount;

    @Excel(name = "unpaid count")
    private Long unpaidCount;

    public String getStatDate()
    {
        return statDate;
    }

    public void setStatDate(String statDate)
    {
        this.statDate = statDate;
    }

    public Long getOrderCount()
    {
        return orderCount;
    }

    public void setOrderCount(Long orderCount)
    {
        this.orderCount = orderCount;
    }

    public Long getPaidCount()
    {
        return paidCount;
    }

    public void setPaidCount(Long paidCount)
    {
        this.paidCount = paidCount;
    }

    public BigDecimal getPaidAmount()
    {
        return paidAmount;
    }

    public void setPaidAmount(BigDecimal paidAmount)
    {
        this.paidAmount = paidAmount;
    }

    public Long getUnpaidCount()
    {
        return unpaidCount;
    }

    public void setUnpaidCount(Long unpaidCount)
    {
        this.unpaidCount = unpaidCount;
    }
}
