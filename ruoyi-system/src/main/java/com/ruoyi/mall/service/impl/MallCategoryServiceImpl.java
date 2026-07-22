package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mall.domain.MallCategory;
import com.ruoyi.mall.mapper.MallCategoryMapper;
import com.ruoyi.mall.service.IMallCategoryService;

/**
 * 商品分类Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class MallCategoryServiceImpl implements IMallCategoryService
{
    @Autowired
    private MallCategoryMapper mallCategoryMapper;

    @Override
    public List<MallCategory> selectMallCategoryList(MallCategory mallCategory)
    {
        return mallCategoryMapper.selectMallCategoryList(mallCategory);
    }

    @Override
    public MallCategory selectMallCategoryByCategoryId(Long categoryId)
    {
        return mallCategoryMapper.selectMallCategoryByCategoryId(categoryId);
    }

    @Override
    public boolean hasChildByCategoryId(Long categoryId)
    {
        return mallCategoryMapper.hasChildByCategoryId(categoryId) > 0;
    }

    @Override
    public int selectNormalChildrenCategoryById(Long categoryId)
    {
        return mallCategoryMapper.selectNormalChildrenCategoryById(categoryId);
    }

    @Override
    public boolean checkCategoryNameUnique(MallCategory mallCategory)
    {
        Long categoryId = StringUtils.isNull(mallCategory.getCategoryId()) ? -1L : mallCategory.getCategoryId();
        Long parentId = StringUtils.isNull(mallCategory.getParentId()) ? 0L : mallCategory.getParentId();
        MallCategory info = mallCategoryMapper.checkCategoryNameUnique(mallCategory.getCategoryName(), parentId);
        if (StringUtils.isNotNull(info) && info.getCategoryId().longValue() != categoryId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMallCategory(MallCategory mallCategory)
    {
        if (mallCategory.getParentId() == null || mallCategory.getParentId() == 0L)
        {
            mallCategory.setParentId(0L);
            mallCategory.setAncestors("0");
        }
        else
        {
            MallCategory parent = mallCategoryMapper.selectMallCategoryByCategoryId(mallCategory.getParentId());
            if (parent == null)
            {
                throw new ServiceException("上级分类不存在");
            }
            if (!UserConstants.DEPT_NORMAL.equals(parent.getStatus()))
            {
                throw new ServiceException("分类停用，不允许新增");
            }
            mallCategory.setAncestors(parent.getAncestors() + "," + mallCategory.getParentId());
        }
        return mallCategoryMapper.insertMallCategory(mallCategory);
    }

    @Override
    public int updateMallCategory(MallCategory mallCategory)
    {
        Long categoryId = mallCategory.getCategoryId();
        if (mallCategory.getParentId() != null && mallCategory.getParentId().equals(categoryId))
        {
            throw new ServiceException("修改分类失败，上级分类不能是自己");
        }
        if (UserConstants.DEPT_DISABLE.equals(mallCategory.getStatus())
                && mallCategoryMapper.selectNormalChildrenCategoryById(categoryId) > 0)
        {
            throw new ServiceException("该分类包含未停用的子分类");
        }
        MallCategory newParent = null;
        if (mallCategory.getParentId() != null && mallCategory.getParentId() != 0L)
        {
            newParent = mallCategoryMapper.selectMallCategoryByCategoryId(mallCategory.getParentId());
        }
        MallCategory oldCategory = mallCategoryMapper.selectMallCategoryByCategoryId(categoryId);
        if (StringUtils.isNotNull(newParent) && StringUtils.isNotNull(oldCategory))
        {
            String newAncestors = newParent.getAncestors() + "," + newParent.getCategoryId();
            String oldAncestors = oldCategory.getAncestors();
            mallCategory.setAncestors(newAncestors);
            updateCategoryChildren(categoryId, newAncestors, oldAncestors);
        }
        else if (mallCategory.getParentId() != null && mallCategory.getParentId() == 0L)
        {
            String oldAncestors = oldCategory.getAncestors();
            mallCategory.setAncestors("0");
            updateCategoryChildren(categoryId, "0", oldAncestors);
        }
        int result = mallCategoryMapper.updateMallCategory(mallCategory);
        if (UserConstants.DEPT_NORMAL.equals(mallCategory.getStatus()) && StringUtils.isNotEmpty(mallCategory.getAncestors())
                && !StringUtils.equals("0", mallCategory.getAncestors()))
        {
            updateParentCategoryStatusNormal(mallCategory);
        }
        return result;
    }

    private void updateParentCategoryStatusNormal(MallCategory category)
    {
        String ancestors = category.getAncestors();
        Long[] categoryIds = Convert.toLongArray(ancestors);
        if (categoryIds.length > 0)
        {
            mallCategoryMapper.updateCategoryStatusNormal(categoryIds);
        }
    }

    private void updateCategoryChildren(Long categoryId, String newAncestors, String oldAncestors)
    {
        List<MallCategory> children = mallCategoryMapper.selectChildrenCategoryById(categoryId);
        for (MallCategory child : children)
        {
            child.setAncestors(child.getAncestors().replaceFirst(oldAncestors, newAncestors));
        }
        if (!children.isEmpty())
        {
            mallCategoryMapper.updateCategoryChildren(children);
        }
    }

    @Override
    @Transactional
    public void updateCategorySort(String[] categoryIds, String[] sorts)
    {
        try
        {
            for (int i = 0; i < categoryIds.length; i++)
            {
                MallCategory category = new MallCategory();
                category.setCategoryId(Convert.toLong(categoryIds[i]));
                category.setSort(Convert.toInt(sorts[i]));
                mallCategoryMapper.updateCategorySort(category);
            }
        }
        catch (Exception e)
        {
            throw new ServiceException("保存排序异常，请联系管理员");
        }
    }

    @Override
    public int deleteMallCategoryByCategoryId(Long categoryId)
    {
        return mallCategoryMapper.deleteMallCategoryByCategoryId(categoryId);
    }
}
