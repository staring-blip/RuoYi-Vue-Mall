package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallProductSku;

public interface IMallProductSkuService
{
    MallProductSku selectMallProductSkuBySkuId(Long skuId);

    List<MallProductSku> selectMallProductSkuList(MallProductSku mallProductSku);

    int insertMallProductSku(MallProductSku mallProductSku);

    int updateMallProductSku(MallProductSku mallProductSku);

    int deleteMallProductSkuBySkuIds(Long[] skuIds);
}
