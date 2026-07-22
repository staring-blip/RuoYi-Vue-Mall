package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 分销员对象 mall_distributor
 */
public class MallDistributor extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long distributorId;

    @NotNull(message = "会员不能为空")
    private Long memberId;

    @Excel(name = "会员昵称")
    private String nickname;

    @Excel(name = "手机号")
    private String phone;

    @Excel(name = "佣金比例")
    @NotNull(message = "佣金比例不能为空")
    private BigDecimal commissionRate;

    @Excel(name = "累计佣金")
    private BigDecimal totalCommission;

    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getDistributorId() { return distributorId; }
    public void setDistributorId(Long distributorId) { this.distributorId = distributorId; }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public BigDecimal getCommissionRate() { return commissionRate; }
    public void setCommissionRate(BigDecimal commissionRate) { this.commissionRate = commissionRate; }

    public BigDecimal getTotalCommission() { return totalCommission; }
    public void setTotalCommission(BigDecimal totalCommission) { this.totalCommission = totalCommission; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("distributorId", getDistributorId())
            .append("memberId", getMemberId())
            .append("commissionRate", getCommissionRate())
            .append("totalCommission", getTotalCommission())
            .append("status", getStatus())
            .toString();
    }
}
