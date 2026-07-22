package com.ruoyi.mall.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * Customer service message mall_message
 */
public class MallMessage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long messageId;

    @NotNull(message = "member required")
    private Long memberId;

    @Excel(name = "nickname")
    private String nickname;

    @Excel(name = "phone")
    private String phone;

    @Excel(name = "msg type", readConverterExp = "1=Complaint,2=Inquiry")
    @NotBlank(message = "msg type required")
    private String msgType;

    @Excel(name = "title")
    @NotBlank(message = "title required")
    private String title;

    @Excel(name = "content")
    @NotBlank(message = "content required")
    private String content;

    @Excel(name = "reply content")
    private String replyContent;

    @Excel(name = "status", readConverterExp = "0=Pending,1=Replied")
    private String status;

    private Long productId;

    @Excel(name = "product name")
    private String productName;

    public Long getMessageId() { return messageId; }
    public void setMessageId(Long messageId) { this.messageId = messageId; }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getMsgType() { return msgType; }
    public void setMsgType(String msgType) { this.msgType = msgType; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getReplyContent() { return replyContent; }
    public void setReplyContent(String replyContent) { this.replyContent = replyContent; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("messageId", getMessageId())
            .append("memberId", getMemberId())
            .append("msgType", getMsgType())
            .append("title", getTitle())
            .append("status", getStatus())
            .toString();
    }
}
