package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallAttrValue;

public interface IMallAttrValueService
{
    MallAttrValue selectMallAttrValueByValueId(Long valueId);

    List<MallAttrValue> selectMallAttrValueList(MallAttrValue mallAttrValue);

    int insertMallAttrValue(MallAttrValue mallAttrValue);

    int updateMallAttrValue(MallAttrValue mallAttrValue);

    int deleteMallAttrValueByValueIds(Long[] valueIds);
}
