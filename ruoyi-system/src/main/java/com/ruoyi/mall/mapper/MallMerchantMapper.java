package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallMerchant;

public interface MallMerchantMapper
{
    MallMerchant selectMallMerchantByMerchantId(Long merchantId);

    List<MallMerchant> selectMallMerchantList(MallMerchant mallMerchant);

    MallMerchant checkLicenseNoUnique(String licenseNo);

    int insertMallMerchant(MallMerchant mallMerchant);

    int updateMallMerchant(MallMerchant mallMerchant);

    int deleteMallMerchantByMerchantId(Long merchantId);

    int deleteMallMerchantByMerchantIds(Long[] merchantIds);
}
