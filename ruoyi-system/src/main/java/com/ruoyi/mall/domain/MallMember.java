package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class MallMember extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long memberId;

    private Long userId;

    @Excel(name = "nickname")
    @NotBlank(message = "nickname required")
    private String nickname;

    @Excel(name = "phone")
    @NotBlank(message = "phone required")
    private String phone;

    private String avatar;

    @Excel(name = "level id")
    private Long levelId;

    @Excel(name = "total amount")
    private BigDecimal totalAmount;

    @Excel(name = "points")
    private Integer points;

    @Excel(name = "balance")
    private BigDecimal balance;

    @Excel(name = "status", readConverterExp = "0=normal,1=disabled")
    private String status;

    @Excel(name = "tags")
    private String tags;

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }

    public Long getLevelId() { return levelId; }
    public void setLevelId(Long levelId) { this.levelId = levelId; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public Integer getPoints() { return points; }
    public void setPoints(Integer points) { this.points = points; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("memberId", getMemberId())
            .append("nickname", getNickname())
            .append("phone", getPhone())
            .toString();
    }
}
