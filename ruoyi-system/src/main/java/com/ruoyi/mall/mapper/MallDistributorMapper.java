package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallDistributor;

public interface MallDistributorMapper
{
    MallDistributor selectMallDistributorByDistributorId(Long distributorId);

    List<MallDistributor> selectMallDistributorList(MallDistributor mallDistributor);

    MallDistributor checkMemberIdUnique(Long memberId);

    int insertMallDistributor(MallDistributor mallDistributor);

    int updateMallDistributor(MallDistributor mallDistributor);

    int deleteMallDistributorByDistributorId(Long distributorId);

    int deleteMallDistributorByDistributorIds(Long[] distributorIds);
}
