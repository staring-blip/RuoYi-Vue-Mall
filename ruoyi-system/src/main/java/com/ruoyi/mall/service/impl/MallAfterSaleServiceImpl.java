package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallAfterSale;
import com.ruoyi.mall.mapper.MallAfterSaleMapper;
import com.ruoyi.mall.service.IMallAfterSaleService;

@Service
public class MallAfterSaleServiceImpl implements IMallAfterSaleService
{
    @Autowired
    private MallAfterSaleMapper mallAfterSaleMapper;

    @Override
    public MallAfterSale selectMallAfterSaleByAfterSaleId(Long afterSaleId)
    {
        return mallAfterSaleMapper.selectMallAfterSaleByAfterSaleId(afterSaleId);
    }

    @Override
    public List<MallAfterSale> selectMallAfterSaleList(MallAfterSale mallAfterSale)
    {
        return mallAfterSaleMapper.selectMallAfterSaleList(mallAfterSale);
    }

    @Override
    public int insertMallAfterSale(MallAfterSale mallAfterSale)
    {
        if (StringUtils.isEmpty(mallAfterSale.getStatus()))
        {
            mallAfterSale.setStatus("0");
        }
        return mallAfterSaleMapper.insertMallAfterSale(mallAfterSale);
    }

    @Override
    public int updateMallAfterSale(MallAfterSale mallAfterSale)
    {
        return mallAfterSaleMapper.updateMallAfterSale(mallAfterSale);
    }

    @Override
    public int deleteMallAfterSaleByAfterSaleIds(Long[] afterSaleIds)
    {
        return mallAfterSaleMapper.deleteMallAfterSaleByAfterSaleIds(afterSaleIds);
    }

    @Override
    public int deleteMallAfterSaleByAfterSaleId(Long afterSaleId)
    {
        return mallAfterSaleMapper.deleteMallAfterSaleByAfterSaleId(afterSaleId);
    }
}
