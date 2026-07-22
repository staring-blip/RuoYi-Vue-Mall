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
import com.ruoyi.mall.domain.MallBrand;
import com.ruoyi.mall.service.IMallBrandService;

/**
 * 商品品牌Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/mall/brand")
public class MallBrandController extends BaseController
{
    @Autowired
    private IMallBrandService mallBrandService;

    @PreAuthorize("@ss.hasPermi('mall:brand:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallBrand mallBrand)
    {
        startPage();
        List<MallBrand> list = mallBrandService.selectMallBrandList(mallBrand);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('mall:brand:export')")
    @Log(title = "商品品牌", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallBrand mallBrand)
    {
        List<MallBrand> list = mallBrandService.selectMallBrandList(mallBrand);
        ExcelUtil<MallBrand> util = new ExcelUtil<MallBrand>(MallBrand.class);
        util.exportExcel(response, list, "商品品牌数据");
    }

    @PreAuthorize("@ss.hasPermi('mall:brand:query')")
    @GetMapping(value = "/{brandId}")
    public AjaxResult getInfo(@PathVariable Long brandId)
    {
        return success(mallBrandService.selectMallBrandByBrandId(brandId));
    }

    @PreAuthorize("@ss.hasPermi('mall:brand:add')")
    @Log(title = "商品品牌", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallBrand mallBrand)
    {
        if (!mallBrandService.checkBrandNameUnique(mallBrand))
        {
            return error("新增品牌'" + mallBrand.getBrandName() + "'失败，品牌名称已存在");
        }
        mallBrand.setCreateBy(getUsername());
        return toAjax(mallBrandService.insertMallBrand(mallBrand));
    }

    @PreAuthorize("@ss.hasPermi('mall:brand:edit')")
    @Log(title = "商品品牌", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallBrand mallBrand)
    {
        if (!mallBrandService.checkBrandNameUnique(mallBrand))
        {
            return error("修改品牌'" + mallBrand.getBrandName() + "'失败，品牌名称已存在");
        }
        mallBrand.setUpdateBy(getUsername());
        return toAjax(mallBrandService.updateMallBrand(mallBrand));
    }

    @PreAuthorize("@ss.hasPermi('mall:brand:remove')")
    @Log(title = "商品品牌", businessType = BusinessType.DELETE)
    @DeleteMapping("/{brandIds}")
    public AjaxResult remove(@PathVariable Long[] brandIds)
    {
        return toAjax(mallBrandService.deleteMallBrandByBrandIds(brandIds));
    }
}
