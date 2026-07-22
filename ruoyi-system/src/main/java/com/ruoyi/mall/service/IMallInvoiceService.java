package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallInvoice;

public interface IMallInvoiceService
{
    MallInvoice selectMallInvoiceByInvoiceId(Long invoiceId);

    List<MallInvoice> selectMallInvoiceList(MallInvoice mallInvoice);

    int insertMallInvoice(MallInvoice mallInvoice);

    int updateMallInvoice(MallInvoice mallInvoice);

    int deleteMallInvoiceByInvoiceIds(Long[] invoiceIds);

    int deleteMallInvoiceByInvoiceId(Long invoiceId);
}
