package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallMessage;

public interface MallMessageMapper
{
    MallMessage selectMallMessageByMessageId(Long messageId);

    List<MallMessage> selectMallMessageList(MallMessage mallMessage);

    int insertMallMessage(MallMessage mallMessage);

    int updateMallMessage(MallMessage mallMessage);

    int deleteMallMessageByMessageId(Long messageId);

    int deleteMallMessageByMessageIds(Long[] messageIds);
}
