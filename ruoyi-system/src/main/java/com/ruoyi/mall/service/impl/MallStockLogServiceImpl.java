package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mall.domain.MallStockLog;
import com.ruoyi.mall.mapper.MallStockLogMapper;
import com.ruoyi.mall.service.IMallStockLogService;
import com.ruoyi.mall.support.MallMerchantScopeSupport;

/**
 * Stock log service.
 */
@Service
public class MallStockLogServiceImpl implements IMallStockLogService
{
    @Autowired
    private MallStockLogMapper mallStockLogMapper;

    @Autowired
    private MallMerchantScopeSupport merchantScopeSupport;

    @Override
    public MallStockLog selectMallStockLogByLogId(Long logId)
    {
        MallStockLog log = mallStockLogMapper.selectMallStockLogByLogId(logId);
        if (log != null)
        {
            merchantScopeSupport.checkProductId(log.getProductId());
        }
        return log;
    }

    @Override
    public List<MallStockLog> selectMallStockLogList(MallStockLog mallStockLog)
    {
        merchantScopeSupport.applyJoinQuery(mallStockLog);
        return mallStockLogMapper.selectMallStockLogList(mallStockLog);
    }

    @Override
    public int insertMallStockLog(MallStockLog mallStockLog)
    {
        merchantScopeSupport.checkProductId(mallStockLog.getProductId());
        return mallStockLogMapper.insertMallStockLog(mallStockLog);
    }

    @Override
    public int updateMallStockLog(MallStockLog mallStockLog)
    {
        MallStockLog existing = mallStockLogMapper.selectMallStockLogByLogId(mallStockLog.getLogId());
        if (existing != null)
        {
            merchantScopeSupport.checkProductId(existing.getProductId());
        }
        if (mallStockLog.getProductId() != null)
        {
            merchantScopeSupport.checkProductId(mallStockLog.getProductId());
        }
        return mallStockLogMapper.updateMallStockLog(mallStockLog);
    }

    @Override
    public int deleteMallStockLogByLogIds(Long[] logIds)
    {
        if (logIds != null)
        {
            for (Long logId : logIds)
            {
                MallStockLog log = mallStockLogMapper.selectMallStockLogByLogId(logId);
                if (log != null)
                {
                    merchantScopeSupport.checkProductId(log.getProductId());
                }
            }
        }
        return mallStockLogMapper.deleteMallStockLogByLogIds(logIds);
    }

    @Override
    public int deleteMallStockLogByLogId(Long logId)
    {
        MallStockLog log = mallStockLogMapper.selectMallStockLogByLogId(logId);
        if (log != null)
        {
            merchantScopeSupport.checkProductId(log.getProductId());
        }
        return mallStockLogMapper.deleteMallStockLogByLogId(logId);
    }
}
