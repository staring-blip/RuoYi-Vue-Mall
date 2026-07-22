package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallShop;
import com.ruoyi.mall.mapper.MallShopMapper;
import com.ruoyi.mall.service.IMallShopService;

@Service
public class MallShopServiceImpl implements IMallShopService
{
    @Autowired
    private MallShopMapper mallShopMapper;

    @Override
    public MallShop selectMallShopByShopId(Long shopId)
    {
        return mallShopMapper.selectMallShopByShopId(shopId);
    }

    @Override
    public List<MallShop> selectMallShopList(MallShop mallShop)
    {
        return mallShopMapper.selectMallShopList(mallShop);
    }

    @Override
    public int insertMallShop(MallShop mallShop)
    {
        if (StringUtils.isEmpty(mallShop.getStatus()))
        {
            mallShop.setStatus("0");
        }
        if (mallShop.getLogo() == null)
        {
            mallShop.setLogo("");
        }
        if (mallShop.getDescription() == null)
        {
            mallShop.setDescription("");
        }
        return mallShopMapper.insertMallShop(mallShop);
    }

    @Override
    public int updateMallShop(MallShop mallShop)
    {
        return mallShopMapper.updateMallShop(mallShop);
    }

    @Override
    public int deleteMallShopByShopIds(Long[] shopIds)
    {
        return mallShopMapper.deleteMallShopByShopIds(shopIds);
    }

    @Override
    public int deleteMallShopByShopId(Long shopId)
    {
        return mallShopMapper.deleteMallShopByShopId(shopId);
    }
}
