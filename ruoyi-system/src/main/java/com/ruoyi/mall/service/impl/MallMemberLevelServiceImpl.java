package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallMemberLevel;
import com.ruoyi.mall.mapper.MallMemberLevelMapper;
import com.ruoyi.mall.service.IMallMemberLevelService;

@Service
public class MallMemberLevelServiceImpl implements IMallMemberLevelService
{
    @Autowired
    private MallMemberLevelMapper mallMemberLevelMapper;

    @Override
    public MallMemberLevel selectMallMemberLevelByLevelId(Long levelId)
    {
        return mallMemberLevelMapper.selectMallMemberLevelByLevelId(levelId);
    }

    @Override
    public List<MallMemberLevel> selectMallMemberLevelList(MallMemberLevel mallMemberLevel)
    {
        return mallMemberLevelMapper.selectMallMemberLevelList(mallMemberLevel);
    }

    @Override
    public boolean checkLevelNameUnique(MallMemberLevel mallMemberLevel)
    {
        Long levelId = StringUtils.isNull(mallMemberLevel.getLevelId()) ? -1L : mallMemberLevel.getLevelId();
        MallMemberLevel info = mallMemberLevelMapper.checkLevelNameUnique(mallMemberLevel.getLevelName());
        if (StringUtils.isNotNull(info) && info.getLevelId().longValue() != levelId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallMemberLevel(MallMemberLevel mallMemberLevel)
    {
        if (StringUtils.isEmpty(mallMemberLevel.getStatus()))
        {
            mallMemberLevel.setStatus("0");
        }
        return mallMemberLevelMapper.insertMallMemberLevel(mallMemberLevel);
    }

    @Override
    public int updateMallMemberLevel(MallMemberLevel mallMemberLevel)
    {
        return mallMemberLevelMapper.updateMallMemberLevel(mallMemberLevel);
    }

    @Override
    public int deleteMallMemberLevelByLevelIds(Long[] levelIds)
    {
        return mallMemberLevelMapper.deleteMallMemberLevelByLevelIds(levelIds);
    }

    @Override
    public int deleteMallMemberLevelByLevelId(Long levelId)
    {
        return mallMemberLevelMapper.deleteMallMemberLevelByLevelId(levelId);
    }
}
