package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallProductType;

public interface MallProductTypeMapper
{
    MallProductType selectMallProductTypeByTypeId(Long typeId);

    List<MallProductType> selectMallProductTypeList(MallProductType mallProductType);

    MallProductType checkTypeNameUnique(String typeName);

    int insertMallProductType(MallProductType mallProductType);

    int updateMallProductType(MallProductType mallProductType);

    int deleteMallProductTypeByTypeId(Long typeId);

    int deleteMallProductTypeByTypeIds(Long[] typeIds);
}
