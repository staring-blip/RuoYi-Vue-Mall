package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallInvoice;
import com.ruoyi.mall.mapper.MallInvoiceMapper;
import com.ruoyi.mall.service.IMallInvoiceService;

@Service
public class MallInvoiceServiceImpl implements IMallInvoiceService
{
    @Autowired
    private MallInvoiceMapper mallInvoiceMapper;

    @Override
    public MallInvoice selectMallInvoiceByInvoiceId(Long invoiceId)
    {
        return mallInvoiceMapper.selectMallInvoiceByInvoiceId(invoiceId);
    }

    @Override
    public List<MallInvoice> selectMallInvoiceList(MallInvoice mallInvoice)
    {
        return mallInvoiceMapper.selectMallInvoiceList(mallInvoice);
    }

    @Override
    public int insertMallInvoice(MallInvoice mallInvoice)
    {
        if (StringUtils.isEmpty(mallInvoice.getStatus()))
        {
            mallInvoice.setStatus("0");
        }
        if (StringUtils.isEmpty(mallInvoice.getTaxNo()))
        {
            mallInvoice.setTaxNo("");
        }
        return mallInvoiceMapper.insertMallInvoice(mallInvoice);
    }

    @Override
    public int updateMallInvoice(MallInvoice mallInvoice)
    {
        return mallInvoiceMapper.updateMallInvoice(mallInvoice);
    }

    @Override
    public int deleteMallInvoiceByInvoiceIds(Long[] invoiceIds)
    {
        return mallInvoiceMapper.deleteMallInvoiceByInvoiceIds(invoiceIds);
    }

    @Override
    public int deleteMallInvoiceByInvoiceId(Long invoiceId)
    {
        return mallInvoiceMapper.deleteMallInvoiceByInvoiceId(invoiceId);
    }
}
