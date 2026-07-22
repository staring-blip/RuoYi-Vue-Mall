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
import com.ruoyi.mall.domain.MallAttr;
import com.ruoyi.mall.service.IMallAttrService;

@RestController
@RequestMapping("/mall/attr")
public class MallAttrController extends BaseController
{
    @Autowired
    private IMallAttrService mallAttrService;

    @PreAuthorize("@ss.hasPermi('mall:attr:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallAttr mallAttr)
    {
        startPage();
        return getDataTable(mallAttrService.selectMallAttrList(mallAttr));
    }

    @PreAuthorize("@ss.hasPermi('mall:attr:export')")
    @Log(title = "商品属性", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallAttr mallAttr)
    {
        List<MallAttr> list = mallAttrService.selectMallAttrList(mallAttr);
        new ExcelUtil<MallAttr>(MallAttr.class).exportExcel(response, list, "商品属性数据");
    }

    @PreAuthorize("@ss.hasPermi('mall:attr:query')")
    @GetMapping("/{attrId}")
    public AjaxResult getInfo(@PathVariable Long attrId)
    {
        return success(mallAttrService.selectMallAttrByAttrId(attrId));
    }

    @PreAuthorize("@ss.hasPermi('mall:attr:add')")
    @Log(title = "商品属性", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallAttr mallAttr)
    {
        mallAttr.setCreateBy(getUsername());
        return toAjax(mallAttrService.insertMallAttr(mallAttr));
    }

    @PreAuthorize("@ss.hasPermi('mall:attr:edit')")
    @Log(title = "商品属性", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallAttr mallAttr)
    {
        mallAttr.setUpdateBy(getUsername());
        return toAjax(mallAttrService.updateMallAttr(mallAttr));
    }

    @PreAuthorize("@ss.hasPermi('mall:attr:remove')")
    @Log(title = "商品属性", businessType = BusinessType.DELETE)
    @DeleteMapping("/{attrIds}")
    public AjaxResult remove(@PathVariable Long[] attrIds)
    {
        return toAjax(mallAttrService.deleteMallAttrByAttrIds(attrIds));
    }
}
