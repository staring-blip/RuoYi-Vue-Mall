package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * Payment log mall_pay_log
 */
public class MallPayLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long logId;

    @NotNull(message = "order required")
    private Long orderId;

    @Excel(name = "order no")
    private String orderNo;

    @Excel(name = "pay no")
    @NotBlank(message = "pay no required")
    private String payNo;

    @Excel(name = "pay type", readConverterExp = "1=WeChat,2=Alipay,3=Balance,4=Bank")
    @NotBlank(message = "pay type required")
    private String payType;

    @Excel(name = "amount")
    @NotNull(message = "amount required")
    private BigDecimal amount;

    @Excel(name = "pay status", readConverterExp = "0=Pending,1=Success,2=Failed,3=Refunded")
    private String payStatus;

    @Excel(name = "refund amount")
    private BigDecimal refundAmount;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "pay time", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date payTime;

    public Long getLogId() { return logId; }
    public void setLogId(Long logId) { this.logId = logId; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }

    public String getPayNo() { return payNo; }
    public void setPayNo(String payNo) { this.payNo = payNo; }

    public String getPayType() { return payType; }
    public void setPayType(String payType) { this.payType = payType; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getPayStatus() { return payStatus; }
    public void setPayStatus(String payStatus) { this.payStatus = payStatus; }

    public BigDecimal getRefundAmount() { return refundAmount; }
    public void setRefundAmount(BigDecimal refundAmount) { this.refundAmount = refundAmount; }

    public Date getPayTime() { return payTime; }
    public void setPayTime(Date payTime) { this.payTime = payTime; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("logId", getLogId())
            .append("orderId", getOrderId())
            .append("payNo", getPayNo())
            .append("payType", getPayType())
            .append("amount", getAmount())
            .append("payStatus", getPayStatus())
            .append("refundAmount", getRefundAmount())
            .append("payTime", getPayTime())
            .toString();
    }
}
