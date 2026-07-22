package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import com.ruoyi.common.annotation.Excel;

/**
 * Member activity report row
 */
public class MallReportMemberVo
{
    @Excel(name = "member id")
    private Long memberId;

    @Excel(name = "nickname")
    private String nickname;

    @Excel(name = "phone")
    private String phone;

    @Excel(name = "reg date")
    private String regDate;

    @Excel(name = "order count")
    private Long orderCount;

    @Excel(name = "total spent")
    private BigDecimal totalSpent;

    public Long getMemberId()
    {
        return memberId;
    }

    public void setMemberId(Long memberId)
    {
        this.memberId = memberId;
    }

    public String getNickname()
    {
        return nickname;
    }

    public void setNickname(String nickname)
    {
        this.nickname = nickname;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public String getRegDate()
    {
        return regDate;
    }

    public void setRegDate(String regDate)
    {
        this.regDate = regDate;
    }

    public Long getOrderCount()
    {
        return orderCount;
    }

    public void setOrderCount(Long orderCount)
    {
        this.orderCount = orderCount;
    }

    public BigDecimal getTotalSpent()
    {
        return totalSpent;
    }

    public void setTotalSpent(BigDecimal totalSpent)
    {
        this.totalSpent = totalSpent;
    }
}
