package com.ruoyi.mall.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.mall.domain.MallCategory;

/**
 * 商品分类Mapper接口
 *
 * @author ruoyi
 */
public interface MallCategoryMapper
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
    public int hasChildByCategoryId(Long categoryId);

    /**
     * 校验分类名称是否唯一
     */
    public MallCategory checkCategoryNameUnique(String categoryName, Long parentId);

    /**
     * 查询所有子分类
     */
    public List<MallCategory> selectChildrenCategoryById(Long categoryId);

    /**
     * 查询正常状态子分类数量
     */
    public int selectNormalChildrenCategoryById(Long categoryId);

    /**
     * 新增商品分类
     */
    public int insertMallCategory(MallCategory mallCategory);

    /**
     * 修改商品分类
     */
    public int updateMallCategory(MallCategory mallCategory);

    /**
     * 修改子元素关系
     */
    public int updateCategoryChildren(List<MallCategory> categories);

    /**
     * 修改分类排序
     */
    public int updateCategorySort(MallCategory mallCategory);

    /**
     * 启用父级分类
     */
    public void updateCategoryStatusNormal(Long[] categoryIds);

    /**
     * 删除商品分类
     */
    public int deleteMallCategoryByCategoryId(Long categoryId);
}
