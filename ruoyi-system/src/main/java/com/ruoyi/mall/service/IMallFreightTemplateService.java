package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallFreightTemplate;

public interface IMallFreightTemplateService
{
    MallFreightTemplate selectMallFreightTemplateByTemplateId(Long templateId);

    List<MallFreightTemplate> selectMallFreightTemplateList(MallFreightTemplate mallFreightTemplate);

    boolean checkTemplateNameUnique(MallFreightTemplate mallFreightTemplate);

    int insertMallFreightTemplate(MallFreightTemplate mallFreightTemplate);

    int updateMallFreightTemplate(MallFreightTemplate mallFreightTemplate);

    int deleteMallFreightTemplateByTemplateIds(Long[] templateIds);

    int deleteMallFreightTemplateByTemplateId(Long templateId);
}
