package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallOrderConfig;

public interface MallOrderConfigMapper
{
    MallOrderConfig selectMallOrderConfigByConfigId(Long configId);

    MallOrderConfig checkConfigKeyUnique(String configKey);

    List<MallOrderConfig> selectMallOrderConfigList(MallOrderConfig mallOrderConfig);

    int insertMallOrderConfig(MallOrderConfig mallOrderConfig);

    int updateMallOrderConfig(MallOrderConfig mallOrderConfig);

    int deleteMallOrderConfigByConfigId(Long configId);

    int deleteMallOrderConfigByConfigIds(Long[] configIds);
}
