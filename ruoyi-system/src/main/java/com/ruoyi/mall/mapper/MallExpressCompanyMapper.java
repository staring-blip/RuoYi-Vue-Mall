package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallExpressCompany;

public interface MallExpressCompanyMapper
{
    MallExpressCompany selectMallExpressCompanyByCompanyId(Long companyId);

    List<MallExpressCompany> selectMallExpressCompanyList(MallExpressCompany mallExpressCompany);

    MallExpressCompany checkCompanyCodeUnique(String companyCode);

    int insertMallExpressCompany(MallExpressCompany mallExpressCompany);

    int updateMallExpressCompany(MallExpressCompany mallExpressCompany);

    int deleteMallExpressCompanyByCompanyId(Long companyId);

    int deleteMallExpressCompanyByCompanyIds(Long[] companyIds);
}
