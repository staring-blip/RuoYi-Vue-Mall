package com.ruoyi.mall.domain;

import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * freight template mall_freight_template
 */
public class MallFreightTemplate extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long templateId;

    @Excel(name = "template name")
    @NotBlank(message = "template name required")
    private String templateName;

    @Excel(name = "charge type", readConverterExp = "1=by piece,2=by weight")
    private String chargeType;

    @Excel(name = "status", readConverterExp = "0=normal,1=disabled")
    private String status;

    public Long getTemplateId() { return templateId; }
    public void setTemplateId(Long templateId) { this.templateId = templateId; }

    public String getTemplateName() { return templateName; }
    public void setTemplateName(String templateName) { this.templateName = templateName; }

    public String getChargeType() { return chargeType; }
    public void setChargeType(String chargeType) { this.chargeType = chargeType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("templateId", getTemplateId())
            .append("templateName", getTemplateName())
            .append("chargeType", getChargeType())
            .append("status", getStatus())
            .toString();
    }
}
