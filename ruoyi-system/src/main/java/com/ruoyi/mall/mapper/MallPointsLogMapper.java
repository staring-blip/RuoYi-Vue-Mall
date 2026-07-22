package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallPointsLog;

public interface MallPointsLogMapper
{
    MallPointsLog selectMallPointsLogByLogId(Long logId);

    List<MallPointsLog> selectMallPointsLogList(MallPointsLog mallPointsLog);

    int insertMallPointsLog(MallPointsLog mallPointsLog);

    int updateMallPointsLog(MallPointsLog mallPointsLog);

    int deleteMallPointsLogByLogId(Long logId);

    int deleteMallPointsLogByLogIds(Long[] logIds);
}
