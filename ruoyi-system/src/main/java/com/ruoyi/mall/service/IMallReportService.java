package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallReportMemberVo;
import com.ruoyi.mall.domain.MallReportOrderVo;
import com.ruoyi.mall.domain.MallReportProductVo;
import com.ruoyi.mall.domain.MallReportQuery;

public interface IMallReportService
{
    List<MallReportOrderVo> selectOrderReportList(MallReportQuery query);

    List<MallReportProductVo> selectProductReportList(MallReportQuery query);

    List<MallReportMemberVo> selectMemberReportList(MallReportQuery query);
}
