package com.ruoyi.mall.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class MallAttr extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long attrId;

    @Excel(name = "商品类型ID")
    private Long typeId;

    @Excel(name = "类型名称")
    private String typeName;

    @Excel(name = "属性名称")
    private String attrName;

    @Excel(name = "属性类型", readConverterExp = "0=销售属性,1=基础属性")
    private String attrType;

    @Excel(name = "显示顺序")
    private Integer sort;

    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getAttrId() { return attrId; }
    public void setAttrId(Long attrId) { this.attrId = attrId; }

    @NotNull(message = "商品类型不能为空")
    public Long getTypeId() { return typeId; }
    public void setTypeId(Long typeId) { this.typeId = typeId; }

    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }

    @NotBlank(message = "属性名称不能为空")
    @Size(max = 50, message = "属性名称长度不能超过50个字符")
    public String getAttrName() { return attrName; }
    public void setAttrName(String attrName) { this.attrName = attrName; }

    public String getAttrType() { return attrType; }
    public void setAttrType(String attrType) { this.attrType = attrType; }

    @NotNull(message = "显示顺序不能为空")
    public Integer getSort() { return sort; }
    public void setSort(Integer sort) { this.sort = sort; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("attrId", getAttrId()).append("typeId", getTypeId())
            .append("attrName", getAttrName()).append("attrType", getAttrType())
            .append("sort", getSort()).append("status", getStatus())
            .toString();
    }
}
