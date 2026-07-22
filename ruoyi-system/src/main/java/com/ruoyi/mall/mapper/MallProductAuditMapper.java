package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallProductAudit;

public interface MallProductAuditMapper
{
    MallProductAudit selectMallProductAuditByAuditId(Long auditId);

    List<MallProductAudit> selectMallProductAuditList(MallProductAudit mallProductAudit);

    int insertMallProductAudit(MallProductAudit mallProductAudit);

    int updateMallProductAudit(MallProductAudit mallProductAudit);

    int deleteMallProductAuditByAuditId(Long auditId);

    int deleteMallProductAuditByAuditIds(Long[] auditIds);
}
