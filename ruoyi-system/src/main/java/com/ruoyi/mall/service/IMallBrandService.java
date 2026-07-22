package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallBrand;

/**
 * 商品品牌Service接口
 *
 * @author ruoyi
 */
public interface IMallBrandService
{
    public MallBrand selectMallBrandByBrandId(Long brandId);

    public List<MallBrand> selectMallBrandList(MallBrand mallBrand);

    public boolean checkBrandNameUnique(MallBrand mallBrand);

    public int insertMallBrand(MallBrand mallBrand);

    public int updateMallBrand(MallBrand mallBrand);

    public int deleteMallBrandByBrandIds(Long[] brandIds);

    public int deleteMallBrandByBrandId(Long brandId);
}
