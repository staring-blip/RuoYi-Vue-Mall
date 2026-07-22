package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallMessage;

public interface IMallMessageService
{
    MallMessage selectMallMessageByMessageId(Long messageId);

    List<MallMessage> selectMallMessageList(MallMessage mallMessage);

    int insertMallMessage(MallMessage mallMessage);

    int updateMallMessage(MallMessage mallMessage);

    int deleteMallMessageByMessageIds(Long[] messageIds);

    int deleteMallMessageByMessageId(Long messageId);
}
