package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallFreightRule;

public interface MallFreightRuleMapper
{
    MallFreightRule selectMallFreightRuleByRuleId(Long ruleId);

    List<MallFreightRule> selectMallFreightRuleList(MallFreightRule mallFreightRule);

    int insertMallFreightRule(MallFreightRule mallFreightRule);

    int updateMallFreightRule(MallFreightRule mallFreightRule);

    int deleteMallFreightRuleByRuleId(Long ruleId);

    int deleteMallFreightRuleByRuleIds(Long[] ruleIds);
}
