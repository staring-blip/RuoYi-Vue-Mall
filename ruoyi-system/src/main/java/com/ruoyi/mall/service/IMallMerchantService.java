package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallMerchant;

public interface IMallMerchantService
{
    MallMerchant selectMallMerchantByMerchantId(Long merchantId);

    List<MallMerchant> selectMallMerchantList(MallMerchant mallMerchant);

    boolean checkLicenseNoUnique(MallMerchant mallMerchant);

    int insertMallMerchant(MallMerchant mallMerchant);

    int updateMallMerchant(MallMerchant mallMerchant);

    int deleteMallMerchantByMerchantIds(Long[] merchantIds);

    int deleteMallMerchantByMerchantId(Long merchantId);
}
