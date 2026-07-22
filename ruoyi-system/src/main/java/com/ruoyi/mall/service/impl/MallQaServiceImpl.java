package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mall.domain.MallQa;
import com.ruoyi.mall.mapper.MallQaMapper;
import com.ruoyi.mall.service.IMallQaService;
import com.ruoyi.mall.support.MallMerchantScopeSupport;

@Service
public class MallQaServiceImpl implements IMallQaService
{
    @Autowired
    private MallQaMapper mallQaMapper;

    @Autowired
    private MallMerchantScopeSupport merchantScopeSupport;

    @Override
    public MallQa selectMallQaByQaId(Long qaId)
    {
        MallQa qa = mallQaMapper.selectMallQaByQaId(qaId);
        if (qa != null)
        {
            merchantScopeSupport.checkProductId(qa.getProductId());
        }
        return qa;
    }

    @Override
    public List<MallQa> selectMallQaList(MallQa mallQa)
    {
        merchantScopeSupport.applyJoinQuery(mallQa);
        return mallQaMapper.selectMallQaList(mallQa);
    }

    @Override
    public int insertMallQa(MallQa mallQa)
    {
        merchantScopeSupport.checkProductId(mallQa.getProductId());
        return mallQaMapper.insertMallQa(mallQa);
    }

    @Override
    public int updateMallQa(MallQa mallQa)
    {
        MallQa existing = mallQaMapper.selectMallQaByQaId(mallQa.getQaId());
        if (existing != null)
        {
            merchantScopeSupport.checkProductId(existing.getProductId());
        }
        if (mallQa.getProductId() != null)
        {
            merchantScopeSupport.checkProductId(mallQa.getProductId());
        }
        return mallQaMapper.updateMallQa(mallQa);
    }

    @Override
    public int deleteMallQaByQaIds(Long[] qaIds)
    {
        if (qaIds != null)
        {
            for (Long qaId : qaIds)
            {
                MallQa qa = mallQaMapper.selectMallQaByQaId(qaId);
                if (qa != null)
                {
                    merchantScopeSupport.checkProductId(qa.getProductId());
                }
            }
        }
        return mallQaMapper.deleteMallQaByQaIds(qaIds);
    }

    @Override
    public int deleteMallQaByQaId(Long qaId)
    {
        MallQa qa = mallQaMapper.selectMallQaByQaId(qaId);
        if (qa != null)
        {
            merchantScopeSupport.checkProductId(qa.getProductId());
        }
        return mallQaMapper.deleteMallQaByQaId(qaId);
    }
}
