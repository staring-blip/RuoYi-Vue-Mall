package com.ruoyi.web.controller.mall;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mall.domain.MallFreightTemplate;
import com.ruoyi.mall.service.IMallFreightTemplateService;

@RestController
@RequestMapping("/mall/freightTemplate")
public class MallFreightTemplateController extends BaseController
{
    @Autowired
    private IMallFreightTemplateService mallFreightTemplateService;

    @PreAuthorize("@ss.hasPermi('mall:freightTemplate:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallFreightTemplate mallFreightTemplate)
    {
        startPage();
        return getDataTable(mallFreightTemplateService.selectMallFreightTemplateList(mallFreightTemplate));
    }

    @PreAuthorize("@ss.hasPermi('mall:freightTemplate:export')")
    @Log(title = "FreightTemplate", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallFreightTemplate mallFreightTemplate)
    {
        List<MallFreightTemplate> list = mallFreightTemplateService.selectMallFreightTemplateList(mallFreightTemplate);
        new ExcelUtil<MallFreightTemplate>(MallFreightTemplate.class).exportExcel(response, list, "freight_template");
    }

    @PreAuthorize("@ss.hasPermi('mall:freightTemplate:query')")
    @GetMapping("/{templateId}")
    public AjaxResult getInfo(@PathVariable Long templateId)
    {
        return success(mallFreightTemplateService.selectMallFreightTemplateByTemplateId(templateId));
    }

    @PreAuthorize("@ss.hasPermi('mall:freightTemplate:add')")
    @Log(title = "FreightTemplate", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallFreightTemplate mallFreightTemplate)
    {
        if (!mallFreightTemplateService.checkTemplateNameUnique(mallFreightTemplate))
        {
            return error("add failed, template name already exists");
        }
        mallFreightTemplate.setCreateBy(getUsername());
        return toAjax(mallFreightTemplateService.insertMallFreightTemplate(mallFreightTemplate));
    }

    @PreAuthorize("@ss.hasPermi('mall:freightTemplate:edit')")
    @Log(title = "FreightTemplate", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallFreightTemplate mallFreightTemplate)
    {
        if (!mallFreightTemplateService.checkTemplateNameUnique(mallFreightTemplate))
        {
            return error("update failed, template name already exists");
        }
        mallFreightTemplate.setUpdateBy(getUsername());
        return toAjax(mallFreightTemplateService.updateMallFreightTemplate(mallFreightTemplate));
    }

    @PreAuthorize("@ss.hasPermi('mall:freightTemplate:remove')")
    @Log(title = "FreightTemplate", businessType = BusinessType.DELETE)
    @DeleteMapping("/{templateIds}")
    public AjaxResult remove(@PathVariable Long[] templateIds)
    {
        return toAjax(mallFreightTemplateService.deleteMallFreightTemplateByTemplateIds(templateIds));
    }
}
