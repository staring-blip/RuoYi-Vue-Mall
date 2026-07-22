package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class MallAfterSale extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long afterSaleId;

    @NotNull(message = "order required")
    private Long orderId;

    @Excel(name = "order no")
    private String orderNo;

    private Long orderItemId;

    @Excel(name = "product name")
    private String productName;

    @Excel(name = "member id")
    private Long memberId;

    @Excel(name = "type", dictType = "mall_after_sale_type")
    @NotBlank(message = "type required")
    private String type;

    @Excel(name = "reason")
    private String reason;

    @Excel(name = "amount")
    private BigDecimal amount;

    @Excel(name = "status", dictType = "mall_after_sale_status")
    private String status;

    private String pics;

    public Long getAfterSaleId() { return afterSaleId; }
    public void setAfterSaleId(Long afterSaleId) { this.afterSaleId = afterSaleId; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }

    public Long getOrderItemId() { return orderItemId; }
    public void setOrderItemId(Long orderItemId) { this.orderItemId = orderItemId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPics() { return pics; }
    public void setPics(String pics) { this.pics = pics; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("afterSaleId", getAfterSaleId())
            .append("orderId", getOrderId())
            .append("type", getType())
            .append("status", getStatus())
            .toString();
    }
}
