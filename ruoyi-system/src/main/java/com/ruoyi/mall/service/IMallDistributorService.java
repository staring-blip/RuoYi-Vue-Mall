package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallDistributor;

public interface IMallDistributorService
{
    MallDistributor selectMallDistributorByDistributorId(Long distributorId);

    List<MallDistributor> selectMallDistributorList(MallDistributor mallDistributor);

    boolean checkMemberIdUnique(MallDistributor mallDistributor);

    int insertMallDistributor(MallDistributor mallDistributor);

    int updateMallDistributor(MallDistributor mallDistributor);

    int deleteMallDistributorByDistributorIds(Long[] distributorIds);

    int deleteMallDistributorByDistributorId(Long distributorId);
}
