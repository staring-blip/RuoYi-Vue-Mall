package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallProduct;

public interface IMallProductService
{
    MallProduct selectMallProductByProductId(Long productId);

    List<MallProduct> selectMallProductList(MallProduct mallProduct);

    int insertMallProduct(MallProduct mallProduct);

    int updateMallProduct(MallProduct mallProduct);

    int deleteMallProductByProductIds(Long[] productIds);
}
