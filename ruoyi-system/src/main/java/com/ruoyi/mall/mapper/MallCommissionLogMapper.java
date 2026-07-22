package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallCommissionLog;

public interface MallCommissionLogMapper
{
    MallCommissionLog selectMallCommissionLogByLogId(Long logId);

    List<MallCommissionLog> selectMallCommissionLogList(MallCommissionLog mallCommissionLog);

    int insertMallCommissionLog(MallCommissionLog mallCommissionLog);

    int updateMallCommissionLog(MallCommissionLog mallCommissionLog);

    int deleteMallCommissionLogByLogId(Long logId);

    int deleteMallCommissionLogByLogIds(Long[] logIds);
}
