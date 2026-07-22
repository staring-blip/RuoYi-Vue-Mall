package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallMember;

public interface IMallMemberService
{
    MallMember selectMallMemberByMemberId(Long memberId);

    List<MallMember> selectMallMemberList(MallMember mallMember);

    boolean checkPhoneUnique(MallMember mallMember);

    int insertMallMember(MallMember mallMember);

    int updateMallMember(MallMember mallMember);

    int deleteMallMemberByMemberIds(Long[] memberIds);

    int deleteMallMemberByMemberId(Long memberId);
}
