package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallInvoice;

public interface MallInvoiceMapper
{
    MallInvoice selectMallInvoiceByInvoiceId(Long invoiceId);

    List<MallInvoice> selectMallInvoiceList(MallInvoice mallInvoice);

    int insertMallInvoice(MallInvoice mallInvoice);

    int updateMallInvoice(MallInvoice mallInvoice);

    int deleteMallInvoiceByInvoiceId(Long invoiceId);

    int deleteMallInvoiceByInvoiceIds(Long[] invoiceIds);
}
