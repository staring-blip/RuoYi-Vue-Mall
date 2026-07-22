package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallFreightRule;

public interface IMallFreightRuleService
{
    MallFreightRule selectMallFreightRuleByRuleId(Long ruleId);

    List<MallFreightRule> selectMallFreightRuleList(MallFreightRule mallFreightRule);

    int insertMallFreightRule(MallFreightRule mallFreightRule);

    int updateMallFreightRule(MallFreightRule mallFreightRule);

    int deleteMallFreightRuleByRuleIds(Long[] ruleIds);

    int deleteMallFreightRuleByRuleId(Long ruleId);
}
