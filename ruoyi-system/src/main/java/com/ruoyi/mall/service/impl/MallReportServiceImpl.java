package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mall.domain.MallReportMemberVo;
import com.ruoyi.mall.domain.MallReportOrderVo;
import com.ruoyi.mall.domain.MallReportProductVo;
import com.ruoyi.mall.domain.MallReportQuery;
import com.ruoyi.mall.mapper.MallReportMapper;
import com.ruoyi.mall.service.IMallReportService;

@Service
public class MallReportServiceImpl implements IMallReportService
{
    @Autowired
    private MallReportMapper mallReportMapper;

    @Override
    public List<MallReportOrderVo> selectOrderReportList(MallReportQuery query)
    {
        return mallReportMapper.selectOrderReportList(query);
    }

    @Override
    public List<MallReportProductVo> selectProductReportList(MallReportQuery query)
    {
        return mallReportMapper.selectProductReportList(query);
    }

    @Override
    public List<MallReportMemberVo> selectMemberReportList(MallReportQuery query)
    {
        return mallReportMapper.selectMemberReportList(query);
    }
}
