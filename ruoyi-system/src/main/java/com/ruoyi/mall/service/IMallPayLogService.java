package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallPayLog;

/**
 * Payment log service
 */
public interface IMallPayLogService
{
    MallPayLog selectMallPayLogByLogId(Long logId);

    List<MallPayLog> selectMallPayLogList(MallPayLog mallPayLog);

    boolean checkPayNoUnique(MallPayLog mallPayLog);

    int insertMallPayLog(MallPayLog mallPayLog);

    int updateMallPayLog(MallPayLog mallPayLog);

    int deleteMallPayLogByLogIds(Long[] logIds);

    int deleteMallPayLogByLogId(Long logId);
}
