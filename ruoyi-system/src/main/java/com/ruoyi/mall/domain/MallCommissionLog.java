package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 佣金流水对象 mall_commission_log
 */
public class MallCommissionLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long logId;

    @NotNull(message = "分销员不能为空")
    private Long distributorId;

    @Excel(name = "分销员昵称")
    private String nickname;

    @Excel(name = "手机号")
    private String phone;

    @NotNull(message = "订单不能为空")
    private Long orderId;

    @Excel(name = "订单编号")
    private String orderNo;

    @Excel(name = "佣金金额")
    @NotNull(message = "佣金金额不能为空")
    private BigDecimal commissionAmount;

    @Excel(name = "结算状态", readConverterExp = "0=待结算,1=已结算")
    @NotBlank(message = "结算状态不能为空")
    private String status;

    public Long getLogId() { return logId; }
    public void setLogId(Long logId) { this.logId = logId; }

    public Long getDistributorId() { return distributorId; }
    public void setDistributorId(Long distributorId) { this.distributorId = distributorId; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }

    public BigDecimal getCommissionAmount() { return commissionAmount; }
    public void setCommissionAmount(BigDecimal commissionAmount) { this.commissionAmount = commissionAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("logId", getLogId())
            .append("distributorId", getDistributorId())
            .append("orderId", getOrderId())
            .append("commissionAmount", getCommissionAmount())
            .append("status", getStatus())
            .toString();
    }
}
