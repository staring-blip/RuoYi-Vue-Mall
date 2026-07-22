package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallBrand;

/**
 * 商品品牌 数据层
 *
 * @author ruoyi
 */
public interface MallBrandMapper
{
    public MallBrand selectMallBrandByBrandId(Long brandId);

    public List<MallBrand> selectMallBrandList(MallBrand mallBrand);

    public MallBrand checkBrandNameUnique(String brandName);

    public int insertMallBrand(MallBrand mallBrand);

    public int updateMallBrand(MallBrand mallBrand);

    public int deleteMallBrandByBrandId(Long brandId);

    public int deleteMallBrandByBrandIds(Long[] brandIds);
}
