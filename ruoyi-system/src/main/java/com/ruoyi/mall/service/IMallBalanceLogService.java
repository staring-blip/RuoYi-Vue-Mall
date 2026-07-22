package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallBalanceLog;

/**
 * 余额流水Service接口
 */
public interface IMallBalanceLogService
{
    MallBalanceLog selectMallBalanceLogByLogId(Long logId);

    List<MallBalanceLog> selectMallBalanceLogList(MallBalanceLog mallBalanceLog);

    int insertMallBalanceLog(MallBalanceLog mallBalanceLog);

    int updateMallBalanceLog(MallBalanceLog mallBalanceLog);

    int deleteMallBalanceLogByLogIds(Long[] logIds);

    int deleteMallBalanceLogByLogId(Long logId);
}
