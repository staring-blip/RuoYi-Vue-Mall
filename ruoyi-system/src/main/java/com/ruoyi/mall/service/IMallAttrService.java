package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallAttr;

public interface IMallAttrService
{
    MallAttr selectMallAttrByAttrId(Long attrId);

    List<MallAttr> selectMallAttrList(MallAttr mallAttr);

    int insertMallAttr(MallAttr mallAttr);

    int updateMallAttr(MallAttr mallAttr);

    int deleteMallAttrByAttrIds(Long[] attrIds);
}
