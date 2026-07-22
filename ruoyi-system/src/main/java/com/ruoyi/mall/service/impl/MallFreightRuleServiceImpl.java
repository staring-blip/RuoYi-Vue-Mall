package com.ruoyi.mall.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallFreightRule;
import com.ruoyi.mall.mapper.MallFreightRuleMapper;
import com.ruoyi.mall.service.IMallFreightRuleService;

@Service
public class MallFreightRuleServiceImpl implements IMallFreightRuleService
{
    @Autowired
    private MallFreightRuleMapper mallFreightRuleMapper;

    @Override
    public MallFreightRule selectMallFreightRuleByRuleId(Long ruleId)
    {
        return mallFreightRuleMapper.selectMallFreightRuleByRuleId(ruleId);
    }

    @Override
    public List<MallFreightRule> selectMallFreightRuleList(MallFreightRule mallFreightRule)
    {
        return mallFreightRuleMapper.selectMallFreightRuleList(mallFreightRule);
    }

    @Override
    public int insertMallFreightRule(MallFreightRule mallFreightRule)
    {
        fillDefaultAmounts(mallFreightRule);
        return mallFreightRuleMapper.insertMallFreightRule(mallFreightRule);
    }

    @Override
    public int updateMallFreightRule(MallFreightRule mallFreightRule)
    {
        fillDefaultAmounts(mallFreightRule);
        return mallFreightRuleMapper.updateMallFreightRule(mallFreightRule);
    }

    @Override
    public int deleteMallFreightRuleByRuleIds(Long[] ruleIds)
    {
        return mallFreightRuleMapper.deleteMallFreightRuleByRuleIds(ruleIds);
    }

    @Override
    public int deleteMallFreightRuleByRuleId(Long ruleId)
    {
        return mallFreightRuleMapper.deleteMallFreightRuleByRuleId(ruleId);
    }

    private void fillDefaultAmounts(MallFreightRule mallFreightRule)
    {
        if (mallFreightRule.getFirstWeight() == null)
        {
            mallFreightRule.setFirstWeight(new BigDecimal("1.00"));
        }
        if (mallFreightRule.getContinueWeight() == null)
        {
            mallFreightRule.setContinueWeight(new BigDecimal("1.00"));
        }
        if (mallFreightRule.getContinueFee() == null)
        {
            mallFreightRule.setContinueFee(BigDecimal.ZERO);
        }
        if (mallFreightRule.getFreeAmount() == null)
        {
            mallFreightRule.setFreeAmount(BigDecimal.ZERO);
        }
        if (mallFreightRule.getFirstFee() == null)
        {
            mallFreightRule.setFirstFee(BigDecimal.ZERO);
        }
    }
}
