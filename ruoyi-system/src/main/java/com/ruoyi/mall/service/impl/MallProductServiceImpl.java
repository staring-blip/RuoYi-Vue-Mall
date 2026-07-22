package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mall.domain.MallProduct;
import com.ruoyi.mall.mapper.MallProductMapper;
import com.ruoyi.mall.service.IMallProductService;
import com.ruoyi.mall.support.MallMerchantScopeSupport;

@Service
public class MallProductServiceImpl implements IMallProductService
{
    @Autowired
    private MallProductMapper mallProductMapper;

    @Autowired
    private MallMerchantScopeSupport merchantScopeSupport;

    @Override
    public MallProduct selectMallProductByProductId(Long productId)
    {
        MallProduct product = mallProductMapper.selectMallProductByProductId(productId);
        if (product != null)
        {
            merchantScopeSupport.checkProductAccess(product);
        }
        return product;
    }

    @Override
    public List<MallProduct> selectMallProductList(MallProduct mallProduct)
    {
        merchantScopeSupport.applyProductQuery(mallProduct);
        return mallProductMapper.selectMallProductList(mallProduct);
    }

    @Override
    public int insertMallProduct(MallProduct mallProduct)
    {
        merchantScopeSupport.applyProductWrite(mallProduct);
        if (mallProduct.getDelFlag() == null) {
            mallProduct.setDelFlag("0");
        }
        if (mallProduct.getPublishStatus() == null) {
            mallProduct.setPublishStatus("0");
        }
        if (mallProduct.getVerifyStatus() == null) {
            mallProduct.setVerifyStatus("0");
        }
        if (mallProduct.getProductType() == null) {
            mallProduct.setProductType("0");
        }
        return mallProductMapper.insertMallProduct(mallProduct);
    }

    @Override
    public int updateMallProduct(MallProduct mallProduct)
    {
        merchantScopeSupport.checkProductId(mallProduct.getProductId());
        return mallProductMapper.updateMallProduct(mallProduct);
    }

    @Override
    public int deleteMallProductByProductIds(Long[] productIds)
    {
        merchantScopeSupport.checkProductIds(productIds);
        return mallProductMapper.deleteMallProductByProductIds(productIds);
    }
}
