package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallShop;

public interface MallShopMapper
{
    MallShop selectMallShopByShopId(Long shopId);

    List<MallShop> selectMallShopList(MallShop mallShop);

    int insertMallShop(MallShop mallShop);

    int updateMallShop(MallShop mallShop);

    int deleteMallShopByShopId(Long shopId);

    int deleteMallShopByShopIds(Long[] shopIds);
}
