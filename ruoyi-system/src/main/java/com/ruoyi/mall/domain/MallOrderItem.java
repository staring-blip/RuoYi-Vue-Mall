package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class MallOrderItem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long itemId;

    @NotNull(message = "order required")
    private Long orderId;

    @Excel(name = "order no")
    private String orderNo;

    @NotNull(message = "product required")
    private Long productId;

    @NotNull(message = "sku required")
    private Long skuId;

    @Excel(name = "product name")
    private String productName;

    @Excel(name = "sku name")
    private String skuName;

    private String pic;

    @Excel(name = "price")
    @NotNull(message = "price required")
    private BigDecimal price;

    @Excel(name = "quantity")
    @NotNull(message = "quantity required")
    private Integer quantity;

    @Excel(name = "total amount")
    private BigDecimal totalAmount;

    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Long getSkuId() { return skuId; }
    public void setSkuId(Long skuId) { this.skuId = skuId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getSkuName() { return skuName; }
    public void setSkuName(String skuName) { this.skuName = skuName; }

    public String getPic() { return pic; }
    public void setPic(String pic) { this.pic = pic; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("itemId", getItemId())
            .append("orderId", getOrderId())
            .append("productId", getProductId())
            .append("skuId", getSkuId())
            .append("quantity", getQuantity())
            .toString();
    }
}
