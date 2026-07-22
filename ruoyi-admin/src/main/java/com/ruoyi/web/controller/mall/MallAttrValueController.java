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
import com.ruoyi.mall.domain.MallAttrValue;
import com.ruoyi.mall.service.IMallAttrValueService;

@RestController
@RequestMapping("/mall/attrValue")
public class MallAttrValueController extends BaseController
{
    @Autowired
    private IMallAttrValueService mallAttrValueService;

    @PreAuthorize("@ss.hasPermi('mall:attrValue:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallAttrValue mallAttrValue)
    {
        startPage();
        return getDataTable(mallAttrValueService.selectMallAttrValueList(mallAttrValue));
    }

    @PreAuthorize("@ss.hasPermi('mall:attrValue:export')")
    @Log(title = "属性值", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallAttrValue mallAttrValue)
    {
        List<MallAttrValue> list = mallAttrValueService.selectMallAttrValueList(mallAttrValue);
        new ExcelUtil<MallAttrValue>(MallAttrValue.class).exportExcel(response, list, "属性值数据");
    }

    @PreAuthorize("@ss.hasPermi('mall:attrValue:query')")
    @GetMapping("/{valueId}")
    public AjaxResult getInfo(@PathVariable Long valueId)
    {
        return success(mallAttrValueService.selectMallAttrValueByValueId(valueId));
    }

    @PreAuthorize("@ss.hasPermi('mall:attrValue:add')")
    @Log(title = "属性值", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallAttrValue mallAttrValue)
    {
        mallAttrValue.setCreateBy(getUsername());
        return toAjax(mallAttrValueService.insertMallAttrValue(mallAttrValue));
    }

    @PreAuthorize("@ss.hasPermi('mall:attrValue:edit')")
    @Log(title = "属性值", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallAttrValue mallAttrValue)
    {
        mallAttrValue.setUpdateBy(getUsername());
        return toAjax(mallAttrValueService.updateMallAttrValue(mallAttrValue));
    }

    @PreAuthorize("@ss.hasPermi('mall:attrValue:remove')")
    @Log(title = "属性值", businessType = BusinessType.DELETE)
    @DeleteMapping("/{valueIds}")
    public AjaxResult remove(@PathVariable Long[] valueIds)
    {
        return toAjax(mallAttrValueService.deleteMallAttrValueByValueIds(valueIds));
    }
}
