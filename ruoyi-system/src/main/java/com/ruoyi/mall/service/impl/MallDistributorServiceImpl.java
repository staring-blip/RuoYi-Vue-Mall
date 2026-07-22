package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallDistributor;
import com.ruoyi.mall.mapper.MallDistributorMapper;
import com.ruoyi.mall.service.IMallDistributorService;

@Service
public class MallDistributorServiceImpl implements IMallDistributorService
{
    @Autowired
    private MallDistributorMapper mallDistributorMapper;

    @Override
    public MallDistributor selectMallDistributorByDistributorId(Long distributorId)
    {
        return mallDistributorMapper.selectMallDistributorByDistributorId(distributorId);
    }

    @Override
    public List<MallDistributor> selectMallDistributorList(MallDistributor mallDistributor)
    {
        return mallDistributorMapper.selectMallDistributorList(mallDistributor);
    }

    @Override
    public boolean checkMemberIdUnique(MallDistributor mallDistributor)
    {
        Long distributorId = StringUtils.isNull(mallDistributor.getDistributorId()) ? -1L : mallDistributor.getDistributorId();
        MallDistributor info = mallDistributorMapper.checkMemberIdUnique(mallDistributor.getMemberId());
        if (StringUtils.isNotNull(info) && info.getDistributorId().longValue() != distributorId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallDistributor(MallDistributor mallDistributor)
    {
        if (StringUtils.isEmpty(mallDistributor.getStatus()))
        {
            mallDistributor.setStatus("0");
        }
        if (mallDistributor.getTotalCommission() == null)
        {
            mallDistributor.setTotalCommission(java.math.BigDecimal.ZERO);
        }
        return mallDistributorMapper.insertMallDistributor(mallDistributor);
    }

    @Override
    public int updateMallDistributor(MallDistributor mallDistributor)
    {
        return mallDistributorMapper.updateMallDistributor(mallDistributor);
    }

    @Override
    public int deleteMallDistributorByDistributorIds(Long[] distributorIds)
    {
        return mallDistributorMapper.deleteMallDistributorByDistributorIds(distributorIds);
    }

    @Override
    public int deleteMallDistributorByDistributorId(Long distributorId)
    {
        return mallDistributorMapper.deleteMallDistributorByDistributorId(distributorId);
    }
}
