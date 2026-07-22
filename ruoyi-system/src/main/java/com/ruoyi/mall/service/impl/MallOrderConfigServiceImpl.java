package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallOrderConfig;
import com.ruoyi.mall.mapper.MallOrderConfigMapper;
import com.ruoyi.mall.service.IMallOrderConfigService;

@Service
public class MallOrderConfigServiceImpl implements IMallOrderConfigService
{
    @Autowired
    private MallOrderConfigMapper mallOrderConfigMapper;

    @Override
    public MallOrderConfig selectMallOrderConfigByConfigId(Long configId)
    {
        return mallOrderConfigMapper.selectMallOrderConfigByConfigId(configId);
    }

    @Override
    public List<MallOrderConfig> selectMallOrderConfigList(MallOrderConfig mallOrderConfig)
    {
        return mallOrderConfigMapper.selectMallOrderConfigList(mallOrderConfig);
    }

    @Override
    public boolean checkConfigKeyUnique(MallOrderConfig mallOrderConfig)
    {
        Long configId = StringUtils.isNull(mallOrderConfig.getConfigId()) ? -1L : mallOrderConfig.getConfigId();
        MallOrderConfig info = mallOrderConfigMapper.checkConfigKeyUnique(mallOrderConfig.getConfigKey());
        if (StringUtils.isNotNull(info) && info.getConfigId().longValue() != configId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallOrderConfig(MallOrderConfig mallOrderConfig)
    {
        return mallOrderConfigMapper.insertMallOrderConfig(mallOrderConfig);
    }

    @Override
    public int updateMallOrderConfig(MallOrderConfig mallOrderConfig)
    {
        return mallOrderConfigMapper.updateMallOrderConfig(mallOrderConfig);
    }

    @Override
    public int deleteMallOrderConfigByConfigIds(Long[] configIds)
    {
        return mallOrderConfigMapper.deleteMallOrderConfigByConfigIds(configIds);
    }

    @Override
    public int deleteMallOrderConfigByConfigId(Long configId)
    {
        return mallOrderConfigMapper.deleteMallOrderConfigByConfigId(configId);
    }
}
