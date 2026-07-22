package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.mall.domain.MallAttr;
import com.ruoyi.mall.mapper.MallAttrMapper;
import com.ruoyi.mall.mapper.MallAttrValueMapper;
import com.ruoyi.mall.service.IMallAttrService;

@Service
public class MallAttrServiceImpl implements IMallAttrService
{
    @Autowired
    private MallAttrMapper mallAttrMapper;

    @Autowired
    private MallAttrValueMapper mallAttrValueMapper;

    @Override
    public MallAttr selectMallAttrByAttrId(Long attrId)
    {
        return mallAttrMapper.selectMallAttrByAttrId(attrId);
    }

    @Override
    public List<MallAttr> selectMallAttrList(MallAttr mallAttr)
    {
        return mallAttrMapper.selectMallAttrList(mallAttr);
    }

    @Override
    public int insertMallAttr(MallAttr mallAttr)
    {
        return mallAttrMapper.insertMallAttr(mallAttr);
    }

    @Override
    public int updateMallAttr(MallAttr mallAttr)
    {
        return mallAttrMapper.updateMallAttr(mallAttr);
    }

    @Override
    @Transactional
    public int deleteMallAttrByAttrIds(Long[] attrIds)
    {
        for (Long attrId : attrIds)
        {
            mallAttrValueMapper.deleteMallAttrValueByAttrId(attrId);
        }
        return mallAttrMapper.deleteMallAttrByAttrIds(attrIds);
    }
}
