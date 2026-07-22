package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallPointsLog;

/**
 * 积分流水Service接口
 */
public interface IMallPointsLogService
{
    MallPointsLog selectMallPointsLogByLogId(Long logId);

    List<MallPointsLog> selectMallPointsLogList(MallPointsLog mallPointsLog);

    int insertMallPointsLog(MallPointsLog mallPointsLog);

    int updateMallPointsLog(MallPointsLog mallPointsLog);

    int deleteMallPointsLogByLogIds(Long[] logIds);

    int deleteMallPointsLogByLogId(Long logId);
}
