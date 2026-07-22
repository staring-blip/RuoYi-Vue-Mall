package com.ruoyi.mall.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.mall.MerchantScoped;

/**
 * Shop mall_shop
 */
public class MallShop extends BaseEntity implements MerchantScoped
{
    private static final long serialVersionUID = 1L;

    private Long shopId;

    @NotNull(message = "merchant required")
    private Long merchantId;

    @Excel(name = "merchant name")
    private String merchantName;

    @Excel(name = "shop name")
    @NotBlank(message = "shop name required")
    private String shopName;

    @Excel(name = "logo")
    private String logo;

    @Excel(name = "description")
    private String description;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "expire time", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date expireTime;

    @Excel(name = "status", readConverterExp = "0=Open,1=Closed")
    private String status;

    public Long getShopId() { return shopId; }
    public void setShopId(Long shopId) { this.shopId = shopId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public String getMerchantName() { return merchantName; }
    public void setMerchantName(String merchantName) { this.merchantName = merchantName; }

    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }

    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getExpireTime() { return expireTime; }
    public void setExpireTime(Date expireTime) { this.expireTime = expireTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("shopId", getShopId())
            .append("merchantId", getMerchantId())
            .append("shopName", getShopName())
            .append("status", getStatus())
            .toString();
    }
}
