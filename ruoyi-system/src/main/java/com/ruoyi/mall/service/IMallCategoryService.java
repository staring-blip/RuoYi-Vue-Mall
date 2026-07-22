package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallCategory;

/**
 * 商品分类Service接口
 *
 * @author ruoyi
 */
public interface IMallCategoryService
{
    /**
     * 查询商品分类列表
     */
    public List<MallCategory> selectMallCategoryList(MallCategory mallCategory);

    /**
     * 查询商品分类
     */
    public MallCategory selectMallCategoryByCategoryId(Long categoryId);

    /**
     * 是否存在子分类
     */
    public boolean hasChildByCategoryId(Long categoryId);

    /**
     * 查询正常状态子分类数量
     */
    public int selectNormalChildrenCategoryById(Long categoryId);

    /**
     * 校验分类名称是否唯一
     */
    public boolean checkCategoryNameUnique(MallCategory mallCategory);

    /**
     * 新增商品分类
     */
    public int insertMallCategory(MallCategory mallCategory);

    /**
     * 修改商品分类
     */
    public int updateMallCategory(MallCategory mallCategory);

    /**
     * 保存分类排序
     */
    public void updateCategorySort(String[] categoryIds, String[] sorts);

    /**
     * 删除商品分类
     */
    public int deleteMallCategoryByCategoryId(Long categoryId);
}
