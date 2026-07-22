package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallMemberLevel;

public interface MallMemberLevelMapper
{
    MallMemberLevel selectMallMemberLevelByLevelId(Long levelId);

    MallMemberLevel checkLevelNameUnique(String levelName);

    List<MallMemberLevel> selectMallMemberLevelList(MallMemberLevel mallMemberLevel);

    int insertMallMemberLevel(MallMemberLevel mallMemberLevel);

    int updateMallMemberLevel(MallMemberLevel mallMemberLevel);

    int deleteMallMemberLevelByLevelId(Long levelId);

    int deleteMallMemberLevelByLevelIds(Long[] levelIds);
}
