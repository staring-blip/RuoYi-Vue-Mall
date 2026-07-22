package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.mall.MerchantScoped;

/**
 * Merchant settlement mall_settlement
 */
public class MallSettlement extends BaseEntity implements MerchantScoped
{
    private static final long serialVersionUID = 1L;

    private Long settlementId;

    @Excel(name = "merchant id")
    @NotNull(message = "merchant id required")
    private Long merchantId;

    @Excel(name = "period")
    @NotBlank(message = "period required")
    private String period;

    @Excel(name = "order amount")
    @NotNull(message = "order amount required")
    private BigDecimal orderAmount;

    @Excel(name = "commission amount")
    private BigDecimal commissionAmount;

    @Excel(name = "settle amount")
    @NotNull(message = "settle amount required")
    private BigDecimal settleAmount;

    @Excel(name = "status", readConverterExp = "0=Pending,1=Settled,2=Rejected")
    private String status;

    public Long getSettlementId() { return settlementId; }
    public void setSettlementId(Long settlementId) { this.settlementId = settlementId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }

    public BigDecimal getOrderAmount() { return orderAmount; }
    public void setOrderAmount(BigDecimal orderAmount) { this.orderAmount = orderAmount; }

    public BigDecimal getCommissionAmount() { return commissionAmount; }
    public void setCommissionAmount(BigDecimal commissionAmount) { this.commissionAmount = commissionAmount; }

    public BigDecimal getSettleAmount() { return settleAmount; }
    public void setSettleAmount(BigDecimal settleAmount) { this.settleAmount = settleAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("settlementId", getSettlementId())
            .append("merchantId", getMerchantId())
            .append("period", getPeriod())
            .append("orderAmount", getOrderAmount())
            .append("commissionAmount", getCommissionAmount())
            .append("settleAmount", getSettleAmount())
            .append("status", getStatus())
            .toString();
    }
}
