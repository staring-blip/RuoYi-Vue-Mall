package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mall.domain.MallAttrValue;
import com.ruoyi.mall.mapper.MallAttrValueMapper;
import com.ruoyi.mall.service.IMallAttrValueService;

@Service
public class MallAttrValueServiceImpl implements IMallAttrValueService
{
    @Autowired
    private MallAttrValueMapper mallAttrValueMapper;

    @Override
    public MallAttrValue selectMallAttrValueByValueId(Long valueId)
    {
        return mallAttrValueMapper.selectMallAttrValueByValueId(valueId);
    }

    @Override
    public List<MallAttrValue> selectMallAttrValueList(MallAttrValue mallAttrValue)
    {
        return mallAttrValueMapper.selectMallAttrValueList(mallAttrValue);
    }

    @Override
    public int insertMallAttrValue(MallAttrValue mallAttrValue)
    {
        return mallAttrValueMapper.insertMallAttrValue(mallAttrValue);
    }

    @Override
    public int updateMallAttrValue(MallAttrValue mallAttrValue)
    {
        return mallAttrValueMapper.updateMallAttrValue(mallAttrValue);
    }

    @Override
    public int deleteMallAttrValueByValueIds(Long[] valueIds)
    {
        return mallAttrValueMapper.deleteMallAttrValueByValueIds(valueIds);
    }
}
