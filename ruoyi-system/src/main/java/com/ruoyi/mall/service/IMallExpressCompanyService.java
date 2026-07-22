package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallExpressCompany;

/**
 * 快递公司Service接口
 */
public interface IMallExpressCompanyService
{
    MallExpressCompany selectMallExpressCompanyByCompanyId(Long companyId);

    List<MallExpressCompany> selectMallExpressCompanyList(MallExpressCompany mallExpressCompany);

    boolean checkCompanyCodeUnique(MallExpressCompany mallExpressCompany);

    int insertMallExpressCompany(MallExpressCompany mallExpressCompany);

    int updateMallExpressCompany(MallExpressCompany mallExpressCompany);

    int deleteMallExpressCompanyByCompanyIds(Long[] companyIds);

    int deleteMallExpressCompanyByCompanyId(Long companyId);
}
