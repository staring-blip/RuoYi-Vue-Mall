package com.ruoyi.mall.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 积分流水对象 mall_points_log
 */
public class MallPointsLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long logId;

    @NotNull(message = "会员不能为空")
    private Long memberId;

    @Excel(name = "会员昵称")
    private String nickname;

    @Excel(name = "手机号")
    private String phone;

    @Excel(name = "变动类型", readConverterExp = "0=增加,1=减少")
    @NotBlank(message = "变动类型不能为空")
    private String changeType;

    @Excel(name = "变动积分")
    @NotNull(message = "变动积分不能为空")
    private Integer changePoints;

    @Excel(name = "变动前积分")
    private Integer beforePoints;

    @Excel(name = "变动后积分")
    private Integer afterPoints;

    @Excel(name = "来源类型", readConverterExp = "1=订单,2=签到,3=管理员,4=兑换,5=退款")
    private String sourceType;

    @Excel(name = "来源ID")
    private Long sourceId;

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

    public Integer getChangePoints() { return changePoints; }
    public void setChangePoints(Integer changePoints) { this.changePoints = changePoints; }

    public Integer getBeforePoints() { return beforePoints; }
    public void setBeforePoints(Integer beforePoints) { this.beforePoints = beforePoints; }

    public Integer getAfterPoints() { return afterPoints; }
    public void setAfterPoints(Integer afterPoints) { this.afterPoints = afterPoints; }

    public String getSourceType() { return sourceType; }
    public void setSourceType(String sourceType) { this.sourceType = sourceType; }

    public Long getSourceId() { return sourceId; }
    public void setSourceId(Long sourceId) { this.sourceId = sourceId; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("logId", getLogId())
            .append("memberId", getMemberId())
            .append("changeType", getChangeType())
            .append("changePoints", getChangePoints())
            .append("beforePoints", getBeforePoints())
            .append("afterPoints", getAfterPoints())
            .append("sourceType", getSourceType())
            .append("sourceId", getSourceId())
            .toString();
    }
}
