package com.ruoyi.mall.support;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.mall.MallMerchantUtils;
import com.ruoyi.mall.domain.MallProduct;
import com.ruoyi.mall.mapper.MallProductMapper;

@Component
public class MallMerchantScopeSupport
{
    @Autowired
    private MallProductMapper mallProductMapper;

    public void applyProductQuery(MallProduct query)
    {
        MallMerchantUtils.applyQueryMerchantId(query);
    }

    public void applyJoinQuery(BaseEntity query)
    {
        MallMerchantUtils.applyJoinQueryScope(query);
    }

    public void applyProductWrite(MallProduct entity)
    {
        MallMerchantUtils.applyWriteMerchantId(entity);
    }

    public void checkProductId(Long productId)
    {
        if (productId == null || MallMerchantUtils.isPlatformAdmin())
        {
            return;
        }
        MallProduct product = mallProductMapper.selectMallProductByProductId(productId);
        if (product == null)
        {
            throw new ServiceException("\u5546\u54c1\u4e0d\u5b58\u5728");
        }
        MallMerchantUtils.assertMerchantAccess(product.getMerchantId());
    }

    public void checkProductAccess(MallProduct product)
    {
        if (product == null)
        {
            throw new ServiceException("\u5546\u54c1\u4e0d\u5b58\u5728");
        }
        MallMerchantUtils.assertMerchantAccess(product.getMerchantId());
    }

    public void checkProductIds(Long[] productIds)
    {
        if (productIds == null || MallMerchantUtils.isPlatformAdmin())
        {
            return;
        }
        for (Long productId : productIds)
        {
            checkProductId(productId);
        }
    }
}
