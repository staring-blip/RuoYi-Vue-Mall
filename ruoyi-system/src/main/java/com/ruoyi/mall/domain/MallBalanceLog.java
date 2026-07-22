package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 余额流水对象 mall_balance_log
 */
public class MallBalanceLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long logId;

    @NotNull(message = "会员不能为空")
    private Long memberId;

    @Excel(name = "会员昵称")
    private String nickname;

    @Excel(name = "手机号")
    private String phone;

    @Excel(name = "变动类型", readConverterExp = "0=充值,1=消费,2=退款")
    @NotBlank(message = "变动类型不能为空")
    private String changeType;

    @Excel(name = "变动金额")
    @NotNull(message = "变动金额不能为空")
    private BigDecimal changeAmount;

    @Excel(name = "变动前余额")
    private BigDecimal beforeBalance;

    @Excel(name = "变动后余额")
    private BigDecimal afterBalance;

    public Long getLogId() { return logId; }
    public void setLogId(Long logId) { this.logId = logId; }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getChangeType() { return changeType; }
    public void setChangeType(String changeType) { this.changeType = changeType; }

    public BigDecimal getChangeAmount() { return changeAmount; }
    public void setChangeAmount(BigDecimal changeAmount) { this.changeAmount = changeAmount; }

    public BigDecimal getBeforeBalance() { return beforeBalance; }
    public void setBeforeBalance(BigDecimal beforeBalance) { this.beforeBalance = beforeBalance; }

    public BigDecimal getAfterBalance() { return afterBalance; }
    public void setAfterBalance(BigDecimal afterBalance) { this.afterBalance = afterBalance; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("logId", getLogId())
            .append("memberId", getMemberId())
            .append("changeType", getChangeType())
            .append("changeAmount", getChangeAmount())
            .append("beforeBalance", getBeforeBalance())
            .append("afterBalance", getAfterBalance())
            .toString();
    }
}
