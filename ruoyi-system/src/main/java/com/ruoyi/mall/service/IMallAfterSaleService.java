package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallAfterSale;

public interface IMallAfterSaleService
{
    MallAfterSale selectMallAfterSaleByAfterSaleId(Long afterSaleId);

    List<MallAfterSale> selectMallAfterSaleList(MallAfterSale mallAfterSale);

    int insertMallAfterSale(MallAfterSale mallAfterSale);

    int updateMallAfterSale(MallAfterSale mallAfterSale);

    int deleteMallAfterSaleByAfterSaleIds(Long[] afterSaleIds);

    int deleteMallAfterSaleByAfterSaleId(Long afterSaleId);
}
