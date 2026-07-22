package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallReportMemberVo;
import com.ruoyi.mall.domain.MallReportOrderVo;
import com.ruoyi.mall.domain.MallReportProductVo;
import com.ruoyi.mall.domain.MallReportQuery;

public interface MallReportMapper
{
    List<MallReportOrderVo> selectOrderReportList(MallReportQuery query);

    List<MallReportProductVo> selectProductReportList(MallReportQuery query);

    List<MallReportMemberVo> selectMemberReportList(MallReportQuery query);
}
