package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallAttr;

public interface MallAttrMapper
{
    MallAttr selectMallAttrByAttrId(Long attrId);

    List<MallAttr> selectMallAttrList(MallAttr mallAttr);

    int insertMallAttr(MallAttr mallAttr);

    int updateMallAttr(MallAttr mallAttr);

    int deleteMallAttrByAttrId(Long attrId);

    int deleteMallAttrByAttrIds(Long[] attrIds);
}
