package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * freight rule mall_freight_rule
 */
public class MallFreightRule extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long ruleId;

    @NotNull(message = "template id required")
    private Long templateId;

    @Excel(name = "template name")
    private String templateName;

    @Excel(name = "region names")
    @NotBlank(message = "region names required")
    private String regionNames;

    @Excel(name = "first unit")
    private BigDecimal firstWeight;

    @Excel(name = "first fee")
    @NotNull(message = "first fee required")
    private BigDecimal firstFee;

    @Excel(name = "continue unit")
    private BigDecimal continueWeight;

    @Excel(name = "continue fee")
    private BigDecimal continueFee;

    @Excel(name = "free amount")
    private BigDecimal freeAmount;

    public Long getRuleId() { return ruleId; }
    public void setRuleId(Long ruleId) { this.ruleId = ruleId; }

    public Long getTemplateId() { return templateId; }
    public void setTemplateId(Long templateId) { this.templateId = templateId; }

    public String getTemplateName() { return templateName; }
    public void setTemplateName(String templateName) { this.templateName = templateName; }

    public String getRegionNames() { return regionNames; }
    public void setRegionNames(String regionNames) { this.regionNames = regionNames; }

    public BigDecimal getFirstWeight() { return firstWeight; }
    public void setFirstWeight(BigDecimal firstWeight) { this.firstWeight = firstWeight; }

    public BigDecimal getFirstFee() { return firstFee; }
    public void setFirstFee(BigDecimal firstFee) { this.firstFee = firstFee; }

    public BigDecimal getContinueWeight() { return continueWeight; }
    public void setContinueWeight(BigDecimal continueWeight) { this.continueWeight = continueWeight; }

    public BigDecimal getContinueFee() { return continueFee; }
    public void setContinueFee(BigDecimal continueFee) { this.continueFee = continueFee; }

    public BigDecimal getFreeAmount() { return freeAmount; }
    public void setFreeAmount(BigDecimal freeAmount) { this.freeAmount = freeAmount; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("ruleId", getRuleId())
            .append("templateId", getTemplateId())
            .append("templateName", getTemplateName())
            .append("regionNames", getRegionNames())
            .append("firstWeight", getFirstWeight())
            .append("firstFee", getFirstFee())
            .append("continueWeight", getContinueWeight())
            .append("continueFee", getContinueFee())
            .append("freeAmount", getFreeAmount())
            .toString();
    }
}
