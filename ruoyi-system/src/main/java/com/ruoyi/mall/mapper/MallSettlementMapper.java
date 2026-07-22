package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallSettlement;

public interface MallSettlementMapper
{
    MallSettlement selectMallSettlementBySettlementId(Long settlementId);

    List<MallSettlement> selectMallSettlementList(MallSettlement mallSettlement);

    MallSettlement checkMerchantPeriodUnique(MallSettlement mallSettlement);

    int insertMallSettlement(MallSettlement mallSettlement);

    int updateMallSettlement(MallSettlement mallSettlement);

    int deleteMallSettlementBySettlementId(Long settlementId);

    int deleteMallSettlementBySettlementIds(Long[] settlementIds);
}
