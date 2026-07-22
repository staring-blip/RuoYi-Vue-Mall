package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallMember;
import com.ruoyi.mall.mapper.MallMemberMapper;
import com.ruoyi.mall.service.IMallMemberService;

@Service
public class MallMemberServiceImpl implements IMallMemberService
{
    @Autowired
    private MallMemberMapper mallMemberMapper;

    @Override
    public MallMember selectMallMemberByMemberId(Long memberId)
    {
        return mallMemberMapper.selectMallMemberByMemberId(memberId);
    }

    @Override
    public List<MallMember> selectMallMemberList(MallMember mallMember)
    {
        return mallMemberMapper.selectMallMemberList(mallMember);
    }

    @Override
    public boolean checkPhoneUnique(MallMember mallMember)
    {
        Long memberId = StringUtils.isNull(mallMember.getMemberId()) ? -1L : mallMember.getMemberId();
        MallMember info = mallMemberMapper.checkPhoneUnique(mallMember.getPhone());
        if (StringUtils.isNotNull(info) && info.getMemberId().longValue() != memberId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallMember(MallMember mallMember)
    {
        if (StringUtils.isEmpty(mallMember.getStatus()))
        {
            mallMember.setStatus("0");
        }
        if (mallMember.getLevelId() == null)
        {
            mallMember.setLevelId(1L);
        }
        return mallMemberMapper.insertMallMember(mallMember);
    }

    @Override
    public int updateMallMember(MallMember mallMember)
    {
        return mallMemberMapper.updateMallMember(mallMember);
    }

    @Override
    public int deleteMallMemberByMemberIds(Long[] memberIds)
    {
        return mallMemberMapper.deleteMallMemberByMemberIds(memberIds);
    }

    @Override
    public int deleteMallMemberByMemberId(Long memberId)
    {
        return mallMemberMapper.deleteMallMemberByMemberId(memberId);
    }
}
