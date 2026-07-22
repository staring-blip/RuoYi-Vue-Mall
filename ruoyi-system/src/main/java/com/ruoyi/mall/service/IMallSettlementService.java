package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallSettlement;

public interface IMallSettlementService
{
    MallSettlement selectMallSettlementBySettlementId(Long settlementId);

    List<MallSettlement> selectMallSettlementList(MallSettlement mallSettlement);

    boolean checkMerchantPeriodUnique(MallSettlement mallSettlement);

    int insertMallSettlement(MallSettlement mallSettlement);

    int updateMallSettlement(MallSettlement mallSettlement);

    int deleteMallSettlementBySettlementIds(Long[] settlementIds);

    int deleteMallSettlementBySettlementId(Long settlementId);
}
