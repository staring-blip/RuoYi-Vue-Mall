package com.ruoyi.mall.domain;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 商品评价对象 mall_review
 */
public class MallReview extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long reviewId;

    @NotNull(message = "商品不能为空")
    private Long productId;

    @Excel(name = "商品名称")
    private String productName;

    @Excel(name = "会员ID")
    private Long memberId;

    @Excel(name = "订单ID")
    private Long orderId;

    @Excel(name = "评分")
    @NotNull(message = "评分不能为空")
    @Min(value = 1, message = "评分最低为1")
    @Max(value = 5, message = "评分最高为5")
    private Integer star;

    @Excel(name = "评价内容")
    private String content;

    private String pics;

    @Excel(name = "商家回复")
    private String replyContent;

    @Excel(name = "状态", readConverterExp = "0=显示,1=隐藏")
    private String status;

    public Long getReviewId() { return reviewId; }
    public void setReviewId(Long reviewId) { this.reviewId = reviewId; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public Integer getStar() { return star; }
    public void setStar(Integer star) { this.star = star; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getPics() { return pics; }
    public void setPics(String pics) { this.pics = pics; }

    public String getReplyContent() { return replyContent; }
    public void setReplyContent(String replyContent) { this.replyContent = replyContent; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("reviewId", getReviewId())
            .append("productId", getProductId())
            .append("memberId", getMemberId())
            .append("star", getStar())
            .append("content", getContent())
            .toString();
    }
}
