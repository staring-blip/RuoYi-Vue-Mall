package com.ruoyi.mall.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallPayLog;
import com.ruoyi.mall.mapper.MallPayLogMapper;
import com.ruoyi.mall.service.IMallPayLogService;

/**
 * Payment log service impl
 */
@Service
public class MallPayLogServiceImpl implements IMallPayLogService
{
    @Autowired
    private MallPayLogMapper mallPayLogMapper;

    @Override
    public MallPayLog selectMallPayLogByLogId(Long logId)
    {
        return mallPayLogMapper.selectMallPayLogByLogId(logId);
    }

    @Override
    public List<MallPayLog> selectMallPayLogList(MallPayLog mallPayLog)
    {
        return mallPayLogMapper.selectMallPayLogList(mallPayLog);
    }

    @Override
    public boolean checkPayNoUnique(MallPayLog mallPayLog)
    {
        Long logId = StringUtils.isNull(mallPayLog.getLogId()) ? -1L : mallPayLog.getLogId();
        MallPayLog info = mallPayLogMapper.checkPayNoUnique(mallPayLog.getPayNo());
        if (StringUtils.isNotNull(info) && info.getLogId().longValue() != logId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallPayLog(MallPayLog mallPayLog)
    {
        if (StringUtils.isEmpty(mallPayLog.getPayStatus()))
        {
            mallPayLog.setPayStatus("0");
        }
        if (mallPayLog.getRefundAmount() == null)
        {
            mallPayLog.setRefundAmount(BigDecimal.ZERO);
        }
        return mallPayLogMapper.insertMallPayLog(mallPayLog);
    }

    @Override
    public int updateMallPayLog(MallPayLog mallPayLog)
    {
        return mallPayLogMapper.updateMallPayLog(mallPayLog);
    }

    @Override
    public int deleteMallPayLogByLogIds(Long[] logIds)
    {
        return mallPayLogMapper.deleteMallPayLogByLogIds(logIds);
    }

    @Override
    public int deleteMallPayLogByLogId(Long logId)
    {
        return mallPayLogMapper.deleteMallPayLogByLogId(logId);
    }
}
