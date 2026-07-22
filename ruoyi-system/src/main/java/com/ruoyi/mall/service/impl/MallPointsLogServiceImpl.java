package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mall.domain.MallPointsLog;
import com.ruoyi.mall.mapper.MallPointsLogMapper;
import com.ruoyi.mall.service.IMallPointsLogService;

/**
 * 积分流水Service业务层处理
 */
@Service
public class MallPointsLogServiceImpl implements IMallPointsLogService
{
    @Autowired
    private MallPointsLogMapper mallPointsLogMapper;

    @Override
    public MallPointsLog selectMallPointsLogByLogId(Long logId)
    {
        return mallPointsLogMapper.selectMallPointsLogByLogId(logId);
    }

    @Override
    public List<MallPointsLog> selectMallPointsLogList(MallPointsLog mallPointsLog)
    {
        return mallPointsLogMapper.selectMallPointsLogList(mallPointsLog);
    }

    @Override
    public int insertMallPointsLog(MallPointsLog mallPointsLog)
    {
        return mallPointsLogMapper.insertMallPointsLog(mallPointsLog);
    }

    @Override
    public int updateMallPointsLog(MallPointsLog mallPointsLog)
    {
        return mallPointsLogMapper.updateMallPointsLog(mallPointsLog);
    }

    @Override
    public int deleteMallPointsLogByLogIds(Long[] logIds)
    {
        return mallPointsLogMapper.deleteMallPointsLogByLogIds(logIds);
    }

    @Override
    public int deleteMallPointsLogByLogId(Long logId)
    {
        return mallPointsLogMapper.deleteMallPointsLogByLogId(logId);
    }
}
