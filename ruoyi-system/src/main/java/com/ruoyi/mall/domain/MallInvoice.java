package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * Invoice request mall_invoice
 */
public class MallInvoice extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long invoiceId;

    @NotNull(message = "order required")
    private Long orderId;

    @Excel(name = "order no")
    private String orderNo;

    @NotNull(message = "member required")
    private Long memberId;

    @Excel(name = "nickname")
    private String nickname;

    @Excel(name = "phone")
    private String phone;

    @Excel(name = "invoice type", readConverterExp = "1=Personal,2=Company")
    @NotBlank(message = "invoice type required")
    private String invoiceType;

    @Excel(name = "title")
    @NotBlank(message = "title required")
    private String title;

    @Excel(name = "tax no")
    private String taxNo;

    @Excel(name = "amount")
    @NotNull(message = "amount required")
    private BigDecimal amount;

    @Excel(name = "status", readConverterExp = "0=Pending,1=Issued,2=Rejected")
    private String status;

    public Long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(Long invoiceId) { this.invoiceId = invoiceId; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getInvoiceType() { return invoiceType; }
    public void setInvoiceType(String invoiceType) { this.invoiceType = invoiceType; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTaxNo() { return taxNo; }
    public void setTaxNo(String taxNo) { this.taxNo = taxNo; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("invoiceId", getInvoiceId())
            .append("orderId", getOrderId())
            .append("memberId", getMemberId())
            .append("invoiceType", getInvoiceType())
            .append("title", getTitle())
            .append("amount", getAmount())
            .append("status", getStatus())
            .toString();
    }
}
