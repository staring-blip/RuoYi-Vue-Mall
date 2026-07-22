package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallMemberLevel;

public interface IMallMemberLevelService
{
    MallMemberLevel selectMallMemberLevelByLevelId(Long levelId);

    List<MallMemberLevel> selectMallMemberLevelList(MallMemberLevel mallMemberLevel);

    boolean checkLevelNameUnique(MallMemberLevel mallMemberLevel);

    int insertMallMemberLevel(MallMemberLevel mallMemberLevel);

    int updateMallMemberLevel(MallMemberLevel mallMemberLevel);

    int deleteMallMemberLevelByLevelIds(Long[] levelIds);

    int deleteMallMemberLevelByLevelId(Long levelId);
}
