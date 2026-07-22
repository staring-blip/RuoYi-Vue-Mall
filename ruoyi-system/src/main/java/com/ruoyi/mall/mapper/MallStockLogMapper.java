package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallStockLog;

public interface MallStockLogMapper
{
    MallStockLog selectMallStockLogByLogId(Long logId);

    List<MallStockLog> selectMallStockLogList(MallStockLog mallStockLog);

    int insertMallStockLog(MallStockLog mallStockLog);

    int updateMallStockLog(MallStockLog mallStockLog);

    int deleteMallStockLogByLogId(Long logId);

    int deleteMallStockLogByLogIds(Long[] logIds);
}
