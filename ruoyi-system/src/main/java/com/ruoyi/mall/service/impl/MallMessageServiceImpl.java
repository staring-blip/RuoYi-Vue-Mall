package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallMessage;
import com.ruoyi.mall.mapper.MallMessageMapper;
import com.ruoyi.mall.service.IMallMessageService;

@Service
public class MallMessageServiceImpl implements IMallMessageService
{
    @Autowired
    private MallMessageMapper mallMessageMapper;

    @Override
    public MallMessage selectMallMessageByMessageId(Long messageId)
    {
        return mallMessageMapper.selectMallMessageByMessageId(messageId);
    }

    @Override
    public List<MallMessage> selectMallMessageList(MallMessage mallMessage)
    {
        return mallMessageMapper.selectMallMessageList(mallMessage);
    }

    @Override
    public int insertMallMessage(MallMessage mallMessage)
    {
        if (StringUtils.isEmpty(mallMessage.getStatus()))
        {
            mallMessage.setStatus("0");
        }
        if (StringUtils.isEmpty(mallMessage.getReplyContent()))
        {
            mallMessage.setReplyContent("");
        }
        if (StringUtils.isNotEmpty(mallMessage.getReplyContent()))
        {
            mallMessage.setStatus("1");
        }
        return mallMessageMapper.insertMallMessage(mallMessage);
    }

    @Override
    public int updateMallMessage(MallMessage mallMessage)
    {
        if (StringUtils.isNotEmpty(mallMessage.getReplyContent()) && "0".equals(mallMessage.getStatus()))
        {
            mallMessage.setStatus("1");
        }
        return mallMessageMapper.updateMallMessage(mallMessage);
    }

    @Override
    public int deleteMallMessageByMessageIds(Long[] messageIds)
    {
        return mallMessageMapper.deleteMallMessageByMessageIds(messageIds);
    }

    @Override
    public int deleteMallMessageByMessageId(Long messageId)
    {
        return mallMessageMapper.deleteMallMessageByMessageId(messageId);
    }
}
