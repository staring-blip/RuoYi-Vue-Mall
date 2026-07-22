package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallProductType;
import com.ruoyi.mall.mapper.MallProductTypeMapper;
import com.ruoyi.mall.service.IMallProductTypeService;

@Service
public class MallProductTypeServiceImpl implements IMallProductTypeService
{
    @Autowired
    private MallProductTypeMapper mallProductTypeMapper;

    @Override
    public MallProductType selectMallProductTypeByTypeId(Long typeId)
    {
        return mallProductTypeMapper.selectMallProductTypeByTypeId(typeId);
    }

    @Override
    public List<MallProductType> selectMallProductTypeList(MallProductType mallProductType)
    {
        return mallProductTypeMapper.selectMallProductTypeList(mallProductType);
    }

    @Override
    public boolean checkTypeNameUnique(MallProductType mallProductType)
    {
        Long typeId = StringUtils.isNull(mallProductType.getTypeId()) ? -1L : mallProductType.getTypeId();
        MallProductType info = mallProductTypeMapper.checkTypeNameUnique(mallProductType.getTypeName());
        if (StringUtils.isNotNull(info) && info.getTypeId().longValue() != typeId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallProductType(MallProductType mallProductType)
    {
        return mallProductTypeMapper.insertMallProductType(mallProductType);
    }

    @Override
    public int updateMallProductType(MallProductType mallProductType)
    {
        return mallProductTypeMapper.updateMallProductType(mallProductType);
    }

    @Override
    public int deleteMallProductTypeByTypeIds(Long[] typeIds)
    {
        return mallProductTypeMapper.deleteMallProductTypeByTypeIds(typeIds);
    }
}
