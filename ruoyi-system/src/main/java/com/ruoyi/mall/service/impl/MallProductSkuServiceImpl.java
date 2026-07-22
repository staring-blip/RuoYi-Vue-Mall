package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mall.domain.MallProductSku;
import com.ruoyi.mall.mapper.MallProductSkuMapper;
import com.ruoyi.mall.service.IMallProductSkuService;
import com.ruoyi.mall.support.MallMerchantScopeSupport;

@Service
public class MallProductSkuServiceImpl implements IMallProductSkuService
{
    @Autowired
    private MallProductSkuMapper mallProductSkuMapper;

    @Autowired
    private MallMerchantScopeSupport merchantScopeSupport;

    @Override
    public MallProductSku selectMallProductSkuBySkuId(Long skuId)
    {
        MallProductSku sku = mallProductSkuMapper.selectMallProductSkuBySkuId(skuId);
        if (sku != null)
        {
            merchantScopeSupport.checkProductId(sku.getProductId());
        }
        return sku;
    }

    @Override
    public List<MallProductSku> selectMallProductSkuList(MallProductSku mallProductSku)
    {
        merchantScopeSupport.applyJoinQuery(mallProductSku);
        return mallProductSkuMapper.selectMallProductSkuList(mallProductSku);
    }

    @Override
    public int insertMallProductSku(MallProductSku mallProductSku)
    {
        merchantScopeSupport.checkProductId(mallProductSku.getProductId());
        if (mallProductSku.getStatus() == null) {
            mallProductSku.setStatus("0");
        }
        if (mallProductSku.getStock() == null) {
            mallProductSku.setStock(0);
        }
        if (mallProductSku.getWarnStock() == null) {
            mallProductSku.setWarnStock(0);
        }
        if (mallProductSku.getSaleCount() == null) {
            mallProductSku.setSaleCount(0);
        }
        return mallProductSkuMapper.insertMallProductSku(mallProductSku);
    }

    @Override
    public int updateMallProductSku(MallProductSku mallProductSku)
    {
        MallProductSku existing = mallProductSkuMapper.selectMallProductSkuBySkuId(mallProductSku.getSkuId());
        if (existing != null)
        {
            merchantScopeSupport.checkProductId(existing.getProductId());
        }
        if (mallProductSku.getProductId() != null)
        {
            merchantScopeSupport.checkProductId(mallProductSku.getProductId());
        }
        return mallProductSkuMapper.updateMallProductSku(mallProductSku);
    }

    @Override
    public int deleteMallProductSkuBySkuIds(Long[] skuIds)
    {
        if (skuIds != null)
        {
            for (Long skuId : skuIds)
            {
                MallProductSku sku = mallProductSkuMapper.selectMallProductSkuBySkuId(skuId);
                if (sku != null)
                {
                    merchantScopeSupport.checkProductId(sku.getProductId());
                }
            }
        }
        return mallProductSkuMapper.deleteMallProductSkuBySkuIds(skuIds);
    }
}
