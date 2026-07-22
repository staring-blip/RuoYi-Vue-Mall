package com.ruoyi.mall.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class MallAttrValue extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long valueId;

    @Excel(name = "属性ID")
    private Long attrId;

    @Excel(name = "属性名称")
    private String attrName;

    @Excel(name = "属性值")
    private String valueName;

    @Excel(name = "显示顺序")
    private Integer sort;

    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getValueId() { return valueId; }
    public void setValueId(Long valueId) { this.valueId = valueId; }

    @NotNull(message = "所属属性不能为空")
    public Long getAttrId() { return attrId; }
    public void setAttrId(Long attrId) { this.attrId = attrId; }

    public String getAttrName() { return attrName; }
    public void setAttrName(String attrName) { this.attrName = attrName; }

    @NotBlank(message = "属性值不能为空")
    @Size(max = 50, message = "属性值长度不能超过50个字符")
    public String getValueName() { return valueName; }
    public void setValueName(String valueName) { this.valueName = valueName; }

    @NotNull(message = "显示顺序不能为空")
    public Integer getSort() { return sort; }
    public void setSort(Integer sort) { this.sort = sort; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("valueId", getValueId()).append("attrId", getAttrId())
            .append("valueName", getValueName()).append("sort", getSort())
            .toString();
    }
}
