package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mall.domain.MallBalanceLog;
import com.ruoyi.mall.mapper.MallBalanceLogMapper;
import com.ruoyi.mall.service.IMallBalanceLogService;

/**
 * 余额流水Service业务层处理
 */
@Service
public class MallBalanceLogServiceImpl implements IMallBalanceLogService
{
    @Autowired
    private MallBalanceLogMapper mallBalanceLogMapper;

    @Override
    public MallBalanceLog selectMallBalanceLogByLogId(Long logId)
    {
        return mallBalanceLogMapper.selectMallBalanceLogByLogId(logId);
    }

    @Override
    public List<MallBalanceLog> selectMallBalanceLogList(MallBalanceLog mallBalanceLog)
    {
        return mallBalanceLogMapper.selectMallBalanceLogList(mallBalanceLog);
    }

    @Override
    public int insertMallBalanceLog(MallBalanceLog mallBalanceLog)
    {
        return mallBalanceLogMapper.insertMallBalanceLog(mallBalanceLog);
    }

    @Override
    public int updateMallBalanceLog(MallBalanceLog mallBalanceLog)
    {
        return mallBalanceLogMapper.updateMallBalanceLog(mallBalanceLog);
    }

    @Override
    public int deleteMallBalanceLogByLogIds(Long[] logIds)
    {
        return mallBalanceLogMapper.deleteMallBalanceLogByLogIds(logIds);
    }

    @Override
    public int deleteMallBalanceLogByLogId(Long logId)
    {
        return mallBalanceLogMapper.deleteMallBalanceLogByLogId(logId);
    }
}
