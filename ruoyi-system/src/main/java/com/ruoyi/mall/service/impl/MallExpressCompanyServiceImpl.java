package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallExpressCompany;
import com.ruoyi.mall.mapper.MallExpressCompanyMapper;
import com.ruoyi.mall.service.IMallExpressCompanyService;

/**
 * 快递公司Service业务层处理
 */
@Service
public class MallExpressCompanyServiceImpl implements IMallExpressCompanyService
{
    @Autowired
    private MallExpressCompanyMapper mallExpressCompanyMapper;

    @Override
    public MallExpressCompany selectMallExpressCompanyByCompanyId(Long companyId)
    {
        return mallExpressCompanyMapper.selectMallExpressCompanyByCompanyId(companyId);
    }

    @Override
    public List<MallExpressCompany> selectMallExpressCompanyList(MallExpressCompany mallExpressCompany)
    {
        return mallExpressCompanyMapper.selectMallExpressCompanyList(mallExpressCompany);
    }

    @Override
    public boolean checkCompanyCodeUnique(MallExpressCompany mallExpressCompany)
    {
        Long companyId = StringUtils.isNull(mallExpressCompany.getCompanyId()) ? -1L : mallExpressCompany.getCompanyId();
        MallExpressCompany info = mallExpressCompanyMapper.checkCompanyCodeUnique(mallExpressCompany.getCompanyCode());
        if (StringUtils.isNotNull(info) && info.getCompanyId().longValue() != companyId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallExpressCompany(MallExpressCompany mallExpressCompany)
    {
        if (StringUtils.isEmpty(mallExpressCompany.getStatus()))
        {
            mallExpressCompany.setStatus("0");
        }
        if (mallExpressCompany.getSort() == null)
        {
            mallExpressCompany.setSort(0);
        }
        return mallExpressCompanyMapper.insertMallExpressCompany(mallExpressCompany);
    }

    @Override
    public int updateMallExpressCompany(MallExpressCompany mallExpressCompany)
    {
        return mallExpressCompanyMapper.updateMallExpressCompany(mallExpressCompany);
    }

    @Override
    public int deleteMallExpressCompanyByCompanyIds(Long[] companyIds)
    {
        return mallExpressCompanyMapper.deleteMallExpressCompanyByCompanyIds(companyIds);
    }

    @Override
    public int deleteMallExpressCompanyByCompanyId(Long companyId)
    {
        return mallExpressCompanyMapper.deleteMallExpressCompanyByCompanyId(companyId);
    }
}
