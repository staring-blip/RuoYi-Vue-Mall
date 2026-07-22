package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallAttrValue;

public interface MallAttrValueMapper
{
    MallAttrValue selectMallAttrValueByValueId(Long valueId);

    List<MallAttrValue> selectMallAttrValueList(MallAttrValue mallAttrValue);

    int insertMallAttrValue(MallAttrValue mallAttrValue);

    int updateMallAttrValue(MallAttrValue mallAttrValue);

    int deleteMallAttrValueByValueId(Long valueId);

    int deleteMallAttrValueByValueIds(Long[] valueIds);

    int deleteMallAttrValueByAttrId(Long attrId);
}
