package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallBrand;
import com.ruoyi.mall.mapper.MallBrandMapper;
import com.ruoyi.mall.service.IMallBrandService;

/**
 * 商品品牌Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class MallBrandServiceImpl implements IMallBrandService
{
    @Autowired
    private MallBrandMapper mallBrandMapper;

    @Override
    public MallBrand selectMallBrandByBrandId(Long brandId)
    {
        return mallBrandMapper.selectMallBrandByBrandId(brandId);
    }

    @Override
    public List<MallBrand> selectMallBrandList(MallBrand mallBrand)
    {
        return mallBrandMapper.selectMallBrandList(mallBrand);
    }

    @Override
    public boolean checkBrandNameUnique(MallBrand mallBrand)
    {
        Long brandId = StringUtils.isNull(mallBrand.getBrandId()) ? -1L : mallBrand.getBrandId();
        MallBrand info = mallBrandMapper.checkBrandNameUnique(mallBrand.getBrandName());
        if (StringUtils.isNotNull(info) && info.getBrandId().longValue() != brandId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallBrand(MallBrand mallBrand)
    {
        return mallBrandMapper.insertMallBrand(mallBrand);
    }

    @Override
    public int updateMallBrand(MallBrand mallBrand)
    {
        return mallBrandMapper.updateMallBrand(mallBrand);
    }

    @Override
    public int deleteMallBrandByBrandIds(Long[] brandIds)
    {
        return mallBrandMapper.deleteMallBrandByBrandIds(brandIds);
    }

    @Override
    public int deleteMallBrandByBrandId(Long brandId)
    {
        return mallBrandMapper.deleteMallBrandByBrandId(brandId);
    }
}
