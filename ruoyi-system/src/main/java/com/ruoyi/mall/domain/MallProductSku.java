package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class MallProductSku extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long skuId;

    @NotNull(message = "所属商品不能为空")
    private Long productId;

    @Excel(name = "商品名称")
    private String productName;

    @Excel(name = "SKU编码")
    private String skuCode;

    @Excel(name = "规格名称")
    @NotBlank(message = "规格名称不能为空")
    private String skuName;

    @Excel(name = "规格JSON")
    private String specJson;

    private String pic;

    @Excel(name = "销售价")
    @NotNull(message = "销售价不能为空")
    private BigDecimal price;

    @Excel(name = "划线价")
    private BigDecimal originalPrice;

    @Excel(name = "成本价")
    private BigDecimal costPrice;

    @Excel(name = "库存")
    private Integer stock;

    @Excel(name = "预警库存")
    private Integer warnStock;

    @Excel(name = "销量")
    private Integer saleCount;

    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getSkuId() { return skuId; }
    public void setSkuId(Long skuId) { this.skuId = skuId; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getSkuCode() { return skuCode; }
    public void setSkuCode(String skuCode) { this.skuCode = skuCode; }

    public String getSkuName() { return skuName; }
    public void setSkuName(String skuName) { this.skuName = skuName; }

    public String getSpecJson() { return specJson; }
    public void setSpecJson(String specJson) { this.specJson = specJson; }

    public String getPic() { return pic; }
    public void setPic(String pic) { this.pic = pic; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public BigDecimal getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(BigDecimal originalPrice) { this.originalPrice = originalPrice; }

    public BigDecimal getCostPrice() { return costPrice; }
    public void setCostPrice(BigDecimal costPrice) { this.costPrice = costPrice; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Integer getWarnStock() { return warnStock; }
    public void setWarnStock(Integer warnStock) { this.warnStock = warnStock; }

    public Integer getSaleCount() { return saleCount; }
    public void setSaleCount(Integer saleCount) { this.saleCount = saleCount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("skuId", getSkuId())
            .append("productId", getProductId())
            .append("skuName", getSkuName())
            .append("price", getPrice())
            .append("stock", getStock())
            .toString();
    }
}
