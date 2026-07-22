package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallCommissionLog;

public interface IMallCommissionLogService
{
    MallCommissionLog selectMallCommissionLogByLogId(Long logId);

    List<MallCommissionLog> selectMallCommissionLogList(MallCommissionLog mallCommissionLog);

    int insertMallCommissionLog(MallCommissionLog mallCommissionLog);

    int updateMallCommissionLog(MallCommissionLog mallCommissionLog);

    int deleteMallCommissionLogByLogIds(Long[] logIds);

    int deleteMallCommissionLogByLogId(Long logId);
}
