package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallProductSku;

public interface MallProductSkuMapper
{
    MallProductSku selectMallProductSkuBySkuId(Long skuId);

    List<MallProductSku> selectMallProductSkuList(MallProductSku mallProductSku);

    int insertMallProductSku(MallProductSku mallProductSku);

    int updateMallProductSku(MallProductSku mallProductSku);

    int deleteMallProductSkuBySkuId(Long skuId);

    int deleteMallProductSkuBySkuIds(Long[] skuIds);
}
