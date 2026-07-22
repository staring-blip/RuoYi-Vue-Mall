package com.ruoyi.mall.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallProductAudit;
import com.ruoyi.mall.mapper.MallProductAuditMapper;
import com.ruoyi.mall.service.IMallProductAuditService;

@Service
public class MallProductAuditServiceImpl implements IMallProductAuditService
{
    @Autowired
    private MallProductAuditMapper mallProductAuditMapper;

    @Override
    public MallProductAudit selectMallProductAuditByAuditId(Long auditId)
    {
        return mallProductAuditMapper.selectMallProductAuditByAuditId(auditId);
    }

    @Override
    public List<MallProductAudit> selectMallProductAuditList(MallProductAudit mallProductAudit)
    {
        return mallProductAuditMapper.selectMallProductAuditList(mallProductAudit);
    }

    @Override
    public int insertMallProductAudit(MallProductAudit mallProductAudit)
    {
        if (StringUtils.isEmpty(mallProductAudit.getAuditStatus()))
        {
            mallProductAudit.setAuditStatus("0");
        }
        if (StringUtils.isEmpty(mallProductAudit.getAuditRemark()))
        {
            mallProductAudit.setAuditRemark("");
        }
        return mallProductAuditMapper.insertMallProductAudit(mallProductAudit);
    }

    @Override
    public int updateMallProductAudit(MallProductAudit mallProductAudit)
    {
        if (mallProductAudit.getAuditStatus() != null
            && !"0".equals(mallProductAudit.getAuditStatus())
            && mallProductAudit.getAuditTime() == null)
        {
            mallProductAudit.setAuditTime(new Date());
        }
        return mallProductAuditMapper.updateMallProductAudit(mallProductAudit);
    }

    @Override
    public int deleteMallProductAuditByAuditIds(Long[] auditIds)
    {
        return mallProductAuditMapper.deleteMallProductAuditByAuditIds(auditIds);
    }

    @Override
    public int deleteMallProductAuditByAuditId(Long auditId)
    {
        return mallProductAuditMapper.deleteMallProductAuditByAuditId(auditId);
    }
}
