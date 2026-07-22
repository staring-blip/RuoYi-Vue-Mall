package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class MallMemberLevel extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long levelId;

    @Excel(name = "level name")
    @NotBlank(message = "level name required")
    private String levelName;

    @Excel(name = "min amount")
    @NotNull(message = "min amount required")
    private BigDecimal minAmount;

    @Excel(name = "discount rate")
    @NotNull(message = "discount rate required")
    private BigDecimal discountRate;

    @Excel(name = "benefits")
    private String benefits;

    @Excel(name = "sort")
    private Integer sort;

    @Excel(name = "status", readConverterExp = "0=normal,1=disabled")
    private String status;

    public Long getLevelId() { return levelId; }
    public void setLevelId(Long levelId) { this.levelId = levelId; }

    public String getLevelName() { return levelName; }
    public void setLevelName(String levelName) { this.levelName = levelName; }

    public BigDecimal getMinAmount() { return minAmount; }
    public void setMinAmount(BigDecimal minAmount) { this.minAmount = minAmount; }

    public BigDecimal getDiscountRate() { return discountRate; }
    public void setDiscountRate(BigDecimal discountRate) { this.discountRate = discountRate; }

    public String getBenefits() { return benefits; }
    public void setBenefits(String benefits) { this.benefits = benefits; }

    public Integer getSort() { return sort; }
    public void setSort(Integer sort) { this.sort = sort; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("levelId", getLevelId())
            .append("levelName", getLevelName())
            .append("minAmount", getMinAmount())
            .append("discountRate", getDiscountRate())
            .toString();
    }
}
