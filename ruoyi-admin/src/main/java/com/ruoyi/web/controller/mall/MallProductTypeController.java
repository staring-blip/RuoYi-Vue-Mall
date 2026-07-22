package com.ruoyi.web.controller.mall;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mall.domain.MallProductType;
import com.ruoyi.mall.service.IMallProductTypeService;

@RestController
@RequestMapping("/mall/productType")
public class MallProductTypeController extends BaseController
{
    @Autowired
    private IMallProductTypeService mallProductTypeService;

    @PreAuthorize("@ss.hasPermi('mall:productType:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallProductType mallProductType)
    {
        startPage();
        List<MallProductType> list = mallProductTypeService.selectMallProductTypeList(mallProductType);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('mall:productType:export')")
    @Log(title = "商品类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallProductType mallProductType)
    {
        List<MallProductType> list = mallProductTypeService.selectMallProductTypeList(mallProductType);
        ExcelUtil<MallProductType> util = new ExcelUtil<MallProductType>(MallProductType.class);
        util.exportExcel(response, list, "商品类型数据");
    }

    @PreAuthorize("@ss.hasPermi('mall:productType:query')")
    @GetMapping(value = "/{typeId}")
    public AjaxResult getInfo(@PathVariable Long typeId)
    {
        return success(mallProductTypeService.selectMallProductTypeByTypeId(typeId));
    }

    @PreAuthorize("@ss.hasPermi('mall:productType:add')")
    @Log(title = "商品类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallProductType mallProductType)
    {
        if (!mallProductTypeService.checkTypeNameUnique(mallProductType))
        {
            return error("新增类型'" + mallProductType.getTypeName() + "'失败，类型名称已存在");
        }
        mallProductType.setCreateBy(getUsername());
        return toAjax(mallProductTypeService.insertMallProductType(mallProductType));
    }

    @PreAuthorize("@ss.hasPermi('mall:productType:edit')")
    @Log(title = "商品类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallProductType mallProductType)
    {
        if (!mallProductTypeService.checkTypeNameUnique(mallProductType))
        {
            return error("修改类型'" + mallProductType.getTypeName() + "'失败，类型名称已存在");
        }
        mallProductType.setUpdateBy(getUsername());
        return toAjax(mallProductTypeService.updateMallProductType(mallProductType));
    }

    @PreAuthorize("@ss.hasPermi('mall:productType:remove')")
    @Log(title = "商品类型", businessType = BusinessType.DELETE)
    @DeleteMapping("/{typeIds}")
    public AjaxResult remove(@PathVariable Long[] typeIds)
    {
        return toAjax(mallProductTypeService.deleteMallProductTypeByTypeIds(typeIds));
    }
}
