package com.ruoyi.web.controller.mall;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.ArrayUtils;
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
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mall.domain.MallCategory;
import com.ruoyi.mall.service.IMallCategoryService;

/**
 * 商品分类Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/mall/category")
public class MallCategoryController extends BaseController
{
    @Autowired
    private IMallCategoryService mallCategoryService;

    /**
     * 查询商品分类列表
     */
    @PreAuthorize("@ss.hasPermi('mall:category:list')")
    @GetMapping("/list")
    public AjaxResult list(MallCategory mallCategory)
    {
        List<MallCategory> list = mallCategoryService.selectMallCategoryList(mallCategory);
        return success(list);
    }

    /**
     * 查询商品分类列表（排除节点）
     */
    @PreAuthorize("@ss.hasPermi('mall:category:list')")
    @GetMapping("/list/exclude/{categoryId}")
    public AjaxResult excludeChild(@PathVariable(value = "categoryId", required = false) Long categoryId)
    {
        List<MallCategory> categories = mallCategoryService.selectMallCategoryList(new MallCategory());
        categories.removeIf(c -> c.getCategoryId().intValue() == categoryId
                || ArrayUtils.contains(StringUtils.split(c.getAncestors(), ","), categoryId + ""));
        return success(categories);
    }

    /**
     * 导出商品分类列表
     */
    @PreAuthorize("@ss.hasPermi('mall:category:export')")
    @Log(title = "商品分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallCategory mallCategory)
    {
        List<MallCategory> list = mallCategoryService.selectMallCategoryList(mallCategory);
        ExcelUtil<MallCategory> util = new ExcelUtil<MallCategory>(MallCategory.class);
        util.exportExcel(response, list, "商品分类数据");
    }

    /**
     * 获取商品分类详细信息
     */
    @PreAuthorize("@ss.hasPermi('mall:category:query')")
    @GetMapping(value = "/{categoryId}")
    public AjaxResult getInfo(@PathVariable Long categoryId)
    {
        return success(mallCategoryService.selectMallCategoryByCategoryId(categoryId));
    }

    /**
     * 新增商品分类
     */
    @PreAuthorize("@ss.hasPermi('mall:category:add')")
    @Log(title = "商品分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallCategory mallCategory)
    {
        if (!mallCategoryService.checkCategoryNameUnique(mallCategory))
        {
            return error("新增分类'" + mallCategory.getCategoryName() + "'失败，分类名称已存在");
        }
        mallCategory.setCreateBy(getUsername());
        return toAjax(mallCategoryService.insertMallCategory(mallCategory));
    }

    /**
     * 修改商品分类
     */
    @PreAuthorize("@ss.hasPermi('mall:category:edit')")
    @Log(title = "商品分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallCategory mallCategory)
    {
        if (!mallCategoryService.checkCategoryNameUnique(mallCategory))
        {
            return error("修改分类'" + mallCategory.getCategoryName() + "'失败，分类名称已存在");
        }
        else if (mallCategory.getParentId() != null && mallCategory.getParentId().equals(mallCategory.getCategoryId()))
        {
            return error("修改分类'" + mallCategory.getCategoryName() + "'失败，上级分类不能是自己");
        }
        else if (UserConstants.DEPT_DISABLE.equals(mallCategory.getStatus())
                && mallCategoryService.selectNormalChildrenCategoryById(mallCategory.getCategoryId()) > 0)
        {
            return error("该分类包含未停用的子分类");
        }
        mallCategory.setUpdateBy(getUsername());
        return toAjax(mallCategoryService.updateMallCategory(mallCategory));
    }

    /**
     * 保存分类排序
     */
    @PreAuthorize("@ss.hasPermi('mall:category:edit')")
    @Log(title = "商品分类排序", businessType = BusinessType.UPDATE)
    @PutMapping("/updateSort")
    public AjaxResult updateSort(@RequestBody java.util.Map<String, String> params)
    {
        String[] categoryIds = params.get("categoryIds").split(",");
        String[] sorts = params.get("sorts").split(",");
        mallCategoryService.updateCategorySort(categoryIds, sorts);
        return success();
    }

    /**
     * 删除商品分类
     */
    @PreAuthorize("@ss.hasPermi('mall:category:remove')")
    @Log(title = "商品分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{categoryId}")
    public AjaxResult remove(@PathVariable Long categoryId)
    {
        if (mallCategoryService.hasChildByCategoryId(categoryId))
        {
            return warn("存在下级分类,不允许删除");
        }
        if (categoryId == 1L)
        {
            return warn("根分类不允许删除");
        }
        return toAjax(mallCategoryService.deleteMallCategoryByCategoryId(categoryId));
    }
}
