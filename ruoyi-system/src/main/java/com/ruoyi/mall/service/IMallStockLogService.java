package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallStockLog;

/**
 * 库存流水Service接口
 */
public interface IMallStockLogService
{
    MallStockLog selectMallStockLogByLogId(Long logId);

    List<MallStockLog> selectMallStockLogList(MallStockLog mallStockLog);

    int insertMallStockLog(MallStockLog mallStockLog);

    int updateMallStockLog(MallStockLog mallStockLog);

    int deleteMallStockLogByLogIds(Long[] logIds);

    int deleteMallStockLogByLogId(Long logId);
}
