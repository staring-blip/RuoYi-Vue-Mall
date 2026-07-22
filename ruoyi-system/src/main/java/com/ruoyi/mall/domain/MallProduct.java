package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.mall.MerchantScoped;

public class MallProduct extends BaseEntity implements MerchantScoped
{
    private static final long serialVersionUID = 1L;

    private Long productId;

    @NotNull(message = "商品分类不能为空")
    private Long categoryId;

    @Excel(name = "分类")
    private String categoryName;

    private Long brandId;

    @Excel(name = "品牌")
    private String brandName;

    private Long typeId;

    @Excel(name = "类型")
    private String typeName;

    private Long merchantId;
    private Long shopId;

    @Excel(name = "商品名称")
    @NotBlank(message = "商品名称不能为空")
    private String productName;

    @Excel(name = "货号")
    private String productSn;

    private String pic;
    private String albumPics;
    private String detail;

    @Excel(name = "销售价")
    @NotNull(message = "销售价不能为空")
    private BigDecimal price;

    @Excel(name = "划线价")
    private BigDecimal originalPrice;

    @Excel(name = "成本价")
    private BigDecimal costPrice;

    @Excel(name = "库存")
    private Integer stock;

    @Excel(name = "销量")
    private Integer saleCount;

    @Excel(name = "单位")
    private String unit;

    private BigDecimal weight;

    /** 0实物 1虚拟 */
    private String productType;

    /** 0下架 1上架 */
    @Excel(name = "上架状态", readConverterExp = "0=下架,1=上架")
    private String publishStatus;

    /** 0未审 1通过 2拒绝 */
    @Excel(name = "审核状态", readConverterExp = "0=未审核,1=已通过,2=未通过")
    private String verifyStatus;

    private Long freightTemplateId;

    @Excel(name = "关键词")
    private String keywords;

    @Excel(name = "排序")
    private Integer sort;

    private String delFlag;

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public Long getBrandId() { return brandId; }
    public void setBrandId(Long brandId) { this.brandId = brandId; }

    public String getBrandName() { return brandName; }
    public void setBrandName(String brandName) { this.brandName = brandName; }

    public Long getTypeId() { return typeId; }
    public void setTypeId(Long typeId) { this.typeId = typeId; }

    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getShopId() { return shopId; }
    public void setShopId(Long shopId) { this.shopId = shopId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getProductSn() { return productSn; }
    public void setProductSn(String productSn) { this.productSn = productSn; }

    public String getPic() { return pic; }
    public void setPic(String pic) { this.pic = pic; }

    public String getAlbumPics() { return albumPics; }
    public void setAlbumPics(String albumPics) { this.albumPics = albumPics; }

    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public BigDecimal getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(BigDecimal originalPrice) { this.originalPrice = originalPrice; }

    public BigDecimal getCostPrice() { return costPrice; }
    public void setCostPrice(BigDecimal costPrice) { this.costPrice = costPrice; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Integer getSaleCount() { return saleCount; }
    public void setSaleCount(Integer saleCount) { this.saleCount = saleCount; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public BigDecimal getWeight() { return weight; }
    public void setWeight(BigDecimal weight) { this.weight = weight; }

    public String getProductType() { return productType; }
    public void setProductType(String productType) { this.productType = productType; }

    public String getPublishStatus() { return publishStatus; }
    public void setPublishStatus(String publishStatus) { this.publishStatus = publishStatus; }

    public String getVerifyStatus() { return verifyStatus; }
    public void setVerifyStatus(String verifyStatus) { this.verifyStatus = verifyStatus; }

    public Long getFreightTemplateId() { return freightTemplateId; }
    public void setFreightTemplateId(Long freightTemplateId) { this.freightTemplateId = freightTemplateId; }

    public String getKeywords() { return keywords; }
    public void setKeywords(String keywords) { this.keywords = keywords; }

    public Integer getSort() { return sort; }
    public void setSort(Integer sort) { this.sort = sort; }

    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("productId", getProductId())
            .append("categoryId", getCategoryId())
            .append("productName", getProductName())
            .append("price", getPrice())
            .append("publishStatus", getPublishStatus())
            .toString();
    }
}
