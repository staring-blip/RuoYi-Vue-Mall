package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallFreightTemplate;
import com.ruoyi.mall.mapper.MallFreightTemplateMapper;
import com.ruoyi.mall.service.IMallFreightTemplateService;

@Service
public class MallFreightTemplateServiceImpl implements IMallFreightTemplateService
{
    @Autowired
    private MallFreightTemplateMapper mallFreightTemplateMapper;

    @Override
    public MallFreightTemplate selectMallFreightTemplateByTemplateId(Long templateId)
    {
        return mallFreightTemplateMapper.selectMallFreightTemplateByTemplateId(templateId);
    }

    @Override
    public List<MallFreightTemplate> selectMallFreightTemplateList(MallFreightTemplate mallFreightTemplate)
    {
        return mallFreightTemplateMapper.selectMallFreightTemplateList(mallFreightTemplate);
    }

    @Override
    public boolean checkTemplateNameUnique(MallFreightTemplate mallFreightTemplate)
    {
        Long templateId = StringUtils.isNull(mallFreightTemplate.getTemplateId()) ? -1L : mallFreightTemplate.getTemplateId();
        MallFreightTemplate info = mallFreightTemplateMapper.checkTemplateNameUnique(mallFreightTemplate.getTemplateName());
        if (StringUtils.isNotNull(info) && info.getTemplateId().longValue() != templateId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallFreightTemplate(MallFreightTemplate mallFreightTemplate)
    {
        if (StringUtils.isEmpty(mallFreightTemplate.getStatus()))
        {
            mallFreightTemplate.setStatus("0");
        }
        if (StringUtils.isEmpty(mallFreightTemplate.getChargeType()))
        {
            mallFreightTemplate.setChargeType("1");
        }
        return mallFreightTemplateMapper.insertMallFreightTemplate(mallFreightTemplate);
    }

    @Override
    public int updateMallFreightTemplate(MallFreightTemplate mallFreightTemplate)
    {
        return mallFreightTemplateMapper.updateMallFreightTemplate(mallFreightTemplate);
    }

    @Override
    public int deleteMallFreightTemplateByTemplateIds(Long[] templateIds)
    {
        return mallFreightTemplateMapper.deleteMallFreightTemplateByTemplateIds(templateIds);
    }

    @Override
    public int deleteMallFreightTemplateByTemplateId(Long templateId)
    {
        return mallFreightTemplateMapper.deleteMallFreightTemplateByTemplateId(templateId);
    }
}
