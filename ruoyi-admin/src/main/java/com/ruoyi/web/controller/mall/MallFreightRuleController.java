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
import com.ruoyi.mall.domain.MallFreightRule;
import com.ruoyi.mall.service.IMallFreightRuleService;

@RestController
@RequestMapping("/mall/freightRule")
public class MallFreightRuleController extends BaseController
{
    @Autowired
    private IMallFreightRuleService mallFreightRuleService;

    @PreAuthorize("@ss.hasPermi('mall:freightRule:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallFreightRule mallFreightRule)
    {
        startPage();
        return getDataTable(mallFreightRuleService.selectMallFreightRuleList(mallFreightRule));
    }

    @PreAuthorize("@ss.hasPermi('mall:freightRule:export')")
    @Log(title = "FreightRule", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallFreightRule mallFreightRule)
    {
        List<MallFreightRule> list = mallFreightRuleService.selectMallFreightRuleList(mallFreightRule);
        new ExcelUtil<MallFreightRule>(MallFreightRule.class).exportExcel(response, list, "freight_rule");
    }

    @PreAuthorize("@ss.hasPermi('mall:freightRule:query')")
    @GetMapping("/{ruleId}")
    public AjaxResult getInfo(@PathVariable Long ruleId)
    {
        return success(mallFreightRuleService.selectMallFreightRuleByRuleId(ruleId));
    }

    @PreAuthorize("@ss.hasPermi('mall:freightRule:add')")
    @Log(title = "FreightRule", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallFreightRule mallFreightRule)
    {
        mallFreightRule.setCreateBy(getUsername());
        return toAjax(mallFreightRuleService.insertMallFreightRule(mallFreightRule));
    }

    @PreAuthorize("@ss.hasPermi('mall:freightRule:edit')")
    @Log(title = "FreightRule", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallFreightRule mallFreightRule)
    {
        mallFreightRule.setUpdateBy(getUsername());
        return toAjax(mallFreightRuleService.updateMallFreightRule(mallFreightRule));
    }

    @PreAuthorize("@ss.hasPermi('mall:freightRule:remove')")
    @Log(title = "FreightRule", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ruleIds}")
    public AjaxResult remove(@PathVariable Long[] ruleIds)
    {
        return toAjax(mallFreightRuleService.deleteMallFreightRuleByRuleIds(ruleIds));
    }
}
