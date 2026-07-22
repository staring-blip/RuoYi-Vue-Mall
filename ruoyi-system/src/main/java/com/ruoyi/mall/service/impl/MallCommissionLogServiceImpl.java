package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallCommissionLog;
import com.ruoyi.mall.mapper.MallCommissionLogMapper;
import com.ruoyi.mall.service.IMallCommissionLogService;

@Service
public class MallCommissionLogServiceImpl implements IMallCommissionLogService
{
    @Autowired
    private MallCommissionLogMapper mallCommissionLogMapper;

    @Override
    public MallCommissionLog selectMallCommissionLogByLogId(Long logId)
    {
        return mallCommissionLogMapper.selectMallCommissionLogByLogId(logId);
    }

    @Override
    public List<MallCommissionLog> selectMallCommissionLogList(MallCommissionLog mallCommissionLog)
    {
        return mallCommissionLogMapper.selectMallCommissionLogList(mallCommissionLog);
    }

    @Override
    public int insertMallCommissionLog(MallCommissionLog mallCommissionLog)
    {
        if (StringUtils.isEmpty(mallCommissionLog.getStatus()))
        {
            mallCommissionLog.setStatus("0");
        }
        return mallCommissionLogMapper.insertMallCommissionLog(mallCommissionLog);
    }

    @Override
    public int updateMallCommissionLog(MallCommissionLog mallCommissionLog)
    {
        return mallCommissionLogMapper.updateMallCommissionLog(mallCommissionLog);
    }

    @Override
    public int deleteMallCommissionLogByLogIds(Long[] logIds)
    {
        return mallCommissionLogMapper.deleteMallCommissionLogByLogIds(logIds);
    }

    @Override
    public int deleteMallCommissionLogByLogId(Long logId)
    {
        return mallCommissionLogMapper.deleteMallCommissionLogByLogId(logId);
    }
}
