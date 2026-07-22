package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallProductType;

public interface IMallProductTypeService
{
    MallProductType selectMallProductTypeByTypeId(Long typeId);

    List<MallProductType> selectMallProductTypeList(MallProductType mallProductType);

    boolean checkTypeNameUnique(MallProductType mallProductType);

    int insertMallProductType(MallProductType mallProductType);

    int updateMallProductType(MallProductType mallProductType);

    int deleteMallProductTypeByTypeIds(Long[] typeIds);
}
