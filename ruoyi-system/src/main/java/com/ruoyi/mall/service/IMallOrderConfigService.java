package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallOrderConfig;

public interface IMallOrderConfigService
{
    MallOrderConfig selectMallOrderConfigByConfigId(Long configId);

    List<MallOrderConfig> selectMallOrderConfigList(MallOrderConfig mallOrderConfig);

    boolean checkConfigKeyUnique(MallOrderConfig mallOrderConfig);

    int insertMallOrderConfig(MallOrderConfig mallOrderConfig);

    int updateMallOrderConfig(MallOrderConfig mallOrderConfig);

    int deleteMallOrderConfigByConfigIds(Long[] configIds);

    int deleteMallOrderConfigByConfigId(Long configId);
}
