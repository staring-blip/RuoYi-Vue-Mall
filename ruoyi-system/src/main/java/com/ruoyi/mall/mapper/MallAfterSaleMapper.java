package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallAfterSale;

public interface MallAfterSaleMapper
{
    MallAfterSale selectMallAfterSaleByAfterSaleId(Long afterSaleId);

    List<MallAfterSale> selectMallAfterSaleList(MallAfterSale mallAfterSale);

    int insertMallAfterSale(MallAfterSale mallAfterSale);

    int updateMallAfterSale(MallAfterSale mallAfterSale);

    int deleteMallAfterSaleByAfterSaleId(Long afterSaleId);

    int deleteMallAfterSaleByAfterSaleIds(Long[] afterSaleIds);
}
