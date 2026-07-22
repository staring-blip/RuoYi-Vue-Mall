package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallMember;

public interface MallMemberMapper
{
    MallMember selectMallMemberByMemberId(Long memberId);

    MallMember checkPhoneUnique(String phone);

    List<MallMember> selectMallMemberList(MallMember mallMember);

    int insertMallMember(MallMember mallMember);

    int updateMallMember(MallMember mallMember);

    int deleteMallMemberByMemberId(Long memberId);

    int deleteMallMemberByMemberIds(Long[] memberIds);
}
