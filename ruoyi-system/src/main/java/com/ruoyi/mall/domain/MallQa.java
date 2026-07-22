package com.ruoyi.mall.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class MallQa extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long qaId;

    @NotNull(message = "product required")
    private Long productId;

    @Excel(name = "product name")
    private String productName;

    @Excel(name = "member id")
    private Long memberId;

    @Excel(name = "question")
    @NotBlank(message = "question required")
    private String question;

    @Excel(name = "answer")
    private String answer;

    @Excel(name = "status", readConverterExp = "0=show,1=hide")
    private String status;

    public Long getQaId() { return qaId; }
    public void setQaId(Long qaId) { this.qaId = qaId; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }

    public String getAnswer() { return answer; }
    public void setAnswer(String answer) { this.answer = answer; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("qaId", getQaId())
            .append("productId", getProductId())
            .append("memberId", getMemberId())
            .append("question", getQuestion())
            .toString();
    }
}
