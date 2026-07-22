package com.ruoyi.common.utils.mall;

/**
 * Marker for entities filtered by merchant_id.
 */
public interface MerchantScoped
{
    Long getMerchantId();

    void setMerchantId(Long merchantId);
}
