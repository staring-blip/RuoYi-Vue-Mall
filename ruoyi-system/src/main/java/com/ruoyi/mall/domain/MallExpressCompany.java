package com.ruoyi.mall.domain;

import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * express company mall_express_company
 */
public class MallExpressCompany extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long companyId;

    @Excel(name = "company name")
    @NotBlank(message = "company name required")
    private String companyName;

    @Excel(name = "company code")
    @NotBlank(message = "company code required")
    private String companyCode;

    @Excel(name = "sort")
    private Integer sort;

    @Excel(name = "status", readConverterExp = "0=normal,1=disabled")
    private String status;

    public Long getCompanyId() { return companyId; }
    public void setCompanyId(Long companyId) { this.companyId = companyId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getCompanyCode() { return companyCode; }
    public void setCompanyCode(String companyCode) { this.companyCode = companyCode; }

    public Integer getSort() { return sort; }
    public void setSort(Integer sort) { this.sort = sort; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("companyId", getCompanyId())
            .append("companyName", getCompanyName())
            .append("companyCode", getCompanyCode())
            .append("sort", getSort())
            .append("status", getStatus())
            .toString();
    }
}
