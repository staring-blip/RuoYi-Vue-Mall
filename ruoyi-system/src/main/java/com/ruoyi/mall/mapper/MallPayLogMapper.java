package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallPayLog;

public interface MallPayLogMapper
{
    MallPayLog selectMallPayLogByLogId(Long logId);

    List<MallPayLog> selectMallPayLogList(MallPayLog mallPayLog);

    MallPayLog checkPayNoUnique(String payNo);

    int insertMallPayLog(MallPayLog mallPayLog);

    int updateMallPayLog(MallPayLog mallPayLog);

    int deleteMallPayLogByLogId(Long logId);

    int deleteMallPayLogByLogIds(Long[] logIds);
}
