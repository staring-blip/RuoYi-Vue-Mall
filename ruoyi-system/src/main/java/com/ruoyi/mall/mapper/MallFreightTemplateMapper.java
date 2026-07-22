package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallFreightTemplate;

public interface MallFreightTemplateMapper
{
    MallFreightTemplate selectMallFreightTemplateByTemplateId(Long templateId);

    List<MallFreightTemplate> selectMallFreightTemplateList(MallFreightTemplate mallFreightTemplate);

    MallFreightTemplate checkTemplateNameUnique(String templateName);

    int insertMallFreightTemplate(MallFreightTemplate mallFreightTemplate);

    int updateMallFreightTemplate(MallFreightTemplate mallFreightTemplate);

    int deleteMallFreightTemplateByTemplateId(Long templateId);

    int deleteMallFreightTemplateByTemplateIds(Long[] templateIds);
}
