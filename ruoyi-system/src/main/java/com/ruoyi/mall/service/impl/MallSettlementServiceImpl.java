package com.ruoyi.mall.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallSettlement;
import com.ruoyi.mall.mapper.MallSettlementMapper;
import com.ruoyi.mall.service.IMallSettlementService;

@Service
public class MallSettlementServiceImpl implements IMallSettlementService
{
    @Autowired
    private MallSettlementMapper mallSettlementMapper;

    @Override
    public MallSettlement selectMallSettlementBySettlementId(Long settlementId)
    {
        return mallSettlementMapper.selectMallSettlementBySettlementId(settlementId);
    }

    @Override
    public List<MallSettlement> selectMallSettlementList(MallSettlement mallSettlement)
    {
        return mallSettlementMapper.selectMallSettlementList(mallSettlement);
    }

    @Override
    public boolean checkMerchantPeriodUnique(MallSettlement mallSettlement)
    {
        Long settlementId = StringUtils.isNull(mallSettlement.getSettlementId()) ? -1L : mallSettlement.getSettlementId();
        MallSettlement info = mallSettlementMapper.checkMerchantPeriodUnique(mallSettlement);
        if (StringUtils.isNotNull(info) && info.getSettlementId().longValue() != settlementId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallSettlement(MallSettlement mallSettlement)
    {
        if (StringUtils.isEmpty(mallSettlement.getStatus()))
        {
            mallSettlement.setStatus("0");
        }
        if (mallSettlement.getCommissionAmount() == null)
        {
            mallSettlement.setCommissionAmount(BigDecimal.ZERO);
        }
        return mallSettlementMapper.insertMallSettlement(mallSettlement);
    }

    @Override
    public int updateMallSettlement(MallSettlement mallSettlement)
    {
        return mallSettlementMapper.updateMallSettlement(mallSettlement);
    }

    @Override
    public int deleteMallSettlementBySettlementIds(Long[] settlementIds)
    {
        return mallSettlementMapper.deleteMallSettlementBySettlementIds(settlementIds);
    }

    @Override
    public int deleteMallSettlementBySettlementId(Long settlementId)
    {
        return mallSettlementMapper.deleteMallSettlementBySettlementId(settlementId);
    }
}
