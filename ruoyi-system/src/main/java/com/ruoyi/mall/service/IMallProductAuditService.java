package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallProductAudit;

public interface IMallProductAuditService
{
    MallProductAudit selectMallProductAuditByAuditId(Long auditId);

    List<MallProductAudit> selectMallProductAuditList(MallProductAudit mallProductAudit);

    int insertMallProductAudit(MallProductAudit mallProductAudit);

    int updateMallProductAudit(MallProductAudit mallProductAudit);

    int deleteMallProductAuditByAuditIds(Long[] auditIds);

    int deleteMallProductAuditByAuditId(Long auditId);
}
