package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import com.ruoyi.common.annotation.Excel;

/**
 * Product sales report row
 */
public class MallReportProductVo
{
    @Excel(name = "product id")
    private Long productId;

    @Excel(name = "product name")
    private String productName;

    @Excel(name = "sales qty")
    private Long salesQty;

    @Excel(name = "sales amount")
    private BigDecimal salesAmount;

    @Excel(name = "order count")
    private Long orderCount;

    public Long getProductId()
    {
        return productId;
    }

    public void setProductId(Long productId)
    {
        this.productId = productId;
    }

    public String getProductName()
    {
        return productName;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public Long getSalesQty()
    {
        return salesQty;
    }

    public void setSalesQty(Long salesQty)
    {
        this.salesQty = salesQty;
    }

    public BigDecimal getSalesAmount()
    {
        return salesAmount;
    }

    public void setSalesAmount(BigDecimal salesAmount)
    {
        this.salesAmount = salesAmount;
    }

    public Long getOrderCount()
    {
        return orderCount;
    }

    public void setOrderCount(Long orderCount)
    {
        this.orderCount = orderCount;
    }
}
