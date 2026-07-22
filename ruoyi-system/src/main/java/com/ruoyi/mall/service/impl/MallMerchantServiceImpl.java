package com.ruoyi.mall.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallMerchant;
import com.ruoyi.mall.mapper.MallMerchantMapper;
import com.ruoyi.mall.service.IMallMerchantService;

@Service
public class MallMerchantServiceImpl implements IMallMerchantService
{
    @Autowired
    private MallMerchantMapper mallMerchantMapper;

    @Override
    public MallMerchant selectMallMerchantByMerchantId(Long merchantId)
    {
        return mallMerchantMapper.selectMallMerchantByMerchantId(merchantId);
    }

    @Override
    public List<MallMerchant> selectMallMerchantList(MallMerchant mallMerchant)
    {
        return mallMerchantMapper.selectMallMerchantList(mallMerchant);
    }

    @Override
    public boolean checkLicenseNoUnique(MallMerchant mallMerchant)
    {
        Long merchantId = StringUtils.isNull(mallMerchant.getMerchantId()) ? -1L : mallMerchant.getMerchantId();
        MallMerchant info = mallMerchantMapper.checkLicenseNoUnique(mallMerchant.getLicenseNo());
        if (StringUtils.isNotNull(info) && info.getMerchantId().longValue() != merchantId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallMerchant(MallMerchant mallMerchant)
    {
        if (StringUtils.isEmpty(mallMerchant.getStatus()))
        {
            mallMerchant.setStatus("0");
        }
        if (mallMerchant.getDeposit() == null)
        {
            mallMerchant.setDeposit(BigDecimal.ZERO);
        }
        if (StringUtils.isEmpty(mallMerchant.getLicensePic()))
        {
            mallMerchant.setLicensePic("");
        }
        return mallMerchantMapper.insertMallMerchant(mallMerchant);
    }

    @Override
    public int updateMallMerchant(MallMerchant mallMerchant)
    {
        return mallMerchantMapper.updateMallMerchant(mallMerchant);
    }

    @Override
    public int deleteMallMerchantByMerchantIds(Long[] merchantIds)
    {
        return mallMerchantMapper.deleteMallMerchantByMerchantIds(merchantIds);
    }

    @Override
    public int deleteMallMerchantByMerchantId(Long merchantId)
    {
        return mallMerchantMapper.deleteMallMerchantByMerchantId(merchantId);
    }
}
