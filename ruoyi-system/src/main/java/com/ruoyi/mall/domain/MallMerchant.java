package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * Merchant mall_merchant
 */
public class MallMerchant extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long merchantId;

    @Excel(name = "merchant name")
    @NotBlank(message = "merchant name required")
    private String merchantName;

    @Excel(name = "contact")
    @NotBlank(message = "contact required")
    private String contact;

    @Excel(name = "phone")
    @NotBlank(message = "phone required")
    private String phone;

    @Excel(name = "license no")
    @NotBlank(message = "license no required")
    private String licenseNo;

    @Excel(name = "license pic")
    private String licensePic;

    @Excel(name = "deposit")
    private BigDecimal deposit;

    @Excel(name = "status", readConverterExp = "0=Pending,1=Approved,2=Rejected")
    private String status;

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public String getMerchantName() { return merchantName; }
    public void setMerchantName(String merchantName) { this.merchantName = merchantName; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getLicenseNo() { return licenseNo; }
    public void setLicenseNo(String licenseNo) { this.licenseNo = licenseNo; }

    public String getLicensePic() { return licensePic; }
    public void setLicensePic(String licensePic) { this.licensePic = licensePic; }

    public BigDecimal getDeposit() { return deposit; }
    public void setDeposit(BigDecimal deposit) { this.deposit = deposit; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("merchantId", getMerchantId())
            .append("merchantName", getMerchantName())
            .append("contact", getContact())
            .append("phone", getPhone())
            .append("licenseNo", getLicenseNo())
            .append("deposit", getDeposit())
            .append("status", getStatus())
            .toString();
    }
}
