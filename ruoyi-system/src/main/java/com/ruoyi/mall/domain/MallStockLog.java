package com.ruoyi.mall.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 库存流水对象 mall_stock_log
 */
public class MallStockLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long logId;

    @NotNull(message = "SKU不能为空")
    private Long skuId;

    @NotNull(message = "商品不能为空")
    private Long productId;

    @Excel(name = "商品名称")
    private String productName;

    @Excel(name = "SKU名称")
    private String skuName;

    @Excel(name = "变动类型", readConverterExp = "0=入库,1=出库")
    @NotBlank(message = "变动类型不能为空")
    private String changeType;

    @Excel(name = "变动数量")
    @NotNull(message = "变动数量不能为空")
    private Integer changeNum;

    @Excel(name = "变动前库存")
    private Integer beforeStock;

    @Excel(name = "变动后库存")
    private Integer afterStock;

    @Excel(name = "操作人")
    private String operator;

    public Long getLogId() { return logId; }
    public void setLogId(Long logId) { this.logId = logId; }

    public Long getSkuId() { return skuId; }
    public void setSkuId(Long skuId) { this.skuId = skuId; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getSkuName() { return skuName; }
    public void setSkuName(String skuName) { this.skuName = skuName; }

    public String getChangeType() { return changeType; }
    public void setChangeType(String changeType) { this.changeType = changeType; }

    public Integer getChangeNum() { return changeNum; }
    public void setChangeNum(Integer changeNum) { this.changeNum = changeNum; }

    public Integer getBeforeStock() { return beforeStock; }
    public void setBeforeStock(Integer beforeStock) { this.beforeStock = beforeStock; }

    public Integer getAfterStock() { return afterStock; }
    public void setAfterStock(Integer afterStock) { this.afterStock = afterStock; }

    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("logId", getLogId())
            .append("skuId", getSkuId())
            .append("productId", getProductId())
            .append("changeType", getChangeType())
            .append("changeNum", getChangeNum())
            .append("beforeStock", getBeforeStock())
            .append("afterStock", getAfterStock())
            .append("operator", getOperator())
            .toString();
    }
}
