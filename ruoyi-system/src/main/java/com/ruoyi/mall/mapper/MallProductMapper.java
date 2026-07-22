package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallProduct;

public interface MallProductMapper
{
    MallProduct selectMallProductByProductId(Long productId);

    List<MallProduct> selectMallProductList(MallProduct mallProduct);

    int insertMallProduct(MallProduct mallProduct);

    int updateMallProduct(MallProduct mallProduct);

    int deleteMallProductByProductId(Long productId);

    int deleteMallProductByProductIds(Long[] productIds);
}
