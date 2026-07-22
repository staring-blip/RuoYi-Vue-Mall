package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallBalanceLog;

public interface MallBalanceLogMapper
{
    MallBalanceLog selectMallBalanceLogByLogId(Long logId);

    List<MallBalanceLog> selectMallBalanceLogList(MallBalanceLog mallBalanceLog);

    int insertMallBalanceLog(MallBalanceLog mallBalanceLog);

    int updateMallBalanceLog(MallBalanceLog mallBalanceLog);

    int deleteMallBalanceLogByLogId(Long logId);

    int deleteMallBalanceLogByLogIds(Long[] logIds);
}
