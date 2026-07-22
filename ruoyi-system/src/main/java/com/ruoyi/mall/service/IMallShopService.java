package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallShop;

public interface IMallShopService
{
    MallShop selectMallShopByShopId(Long shopId);

    List<MallShop> selectMallShopList(MallShop mallShop);

    int insertMallShop(MallShop mallShop);

    int updateMallShop(MallShop mallShop);

    int deleteMallShopByShopIds(Long[] shopIds);

    int deleteMallShopByShopId(Long shopId);
}
