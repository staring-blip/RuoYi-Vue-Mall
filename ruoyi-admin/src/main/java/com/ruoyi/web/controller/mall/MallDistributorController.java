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
import com.ruoyi.mall.domain.MallDistributor;
import com.ruoyi.mall.service.IMallDistributorService;

/**
 * 分销员Controller
 */
@RestController
@RequestMapping("/mall/distributor")
public class MallDistributorController extends BaseController
{
    @Autowired
    private IMallDistributorService mallDistributorService;

    @PreAuthorize("@ss.hasPermi('mall:distributor:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallDistributor mallDistributor)
    {
        startPage();
        return getDataTable(mallDistributorService.selectMallDistributorList(mallDistributor));
    }

    @PreAuthorize("@ss.hasPermi('mall:distributor:export')")
    @Log(title = "分销员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallDistributor mallDistributor)
    {
        List<MallDistributor> list = mallDistributorService.selectMallDistributorList(mallDistributor);
        new ExcelUtil<MallDistributor>(MallDistributor.class).exportExcel(response, list, "分销员数据");
    }

    @PreAuthorize("@ss.hasPermi('mall:distributor:query')")
    @GetMapping("/{distributorId}")
    public AjaxResult getInfo(@PathVariable Long distributorId)
    {
        return success(mallDistributorService.selectMallDistributorByDistributorId(distributorId));
    }

    @PreAuthorize("@ss.hasPermi('mall:distributor:add')")
    @Log(title = "分销员", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallDistributor mallDistributor)
    {
        if (!mallDistributorService.checkMemberIdUnique(mallDistributor))
        {
            return error("新增分销员失败，该会员已是分销员");
        }
        mallDistributor.setCreateBy(getUsername());
        return toAjax(mallDistributorService.insertMallDistributor(mallDistributor));
    }

    @PreAuthorize("@ss.hasPermi('mall:distributor:edit')")
    @Log(title = "分销员", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallDistributor mallDistributor)
    {
        if (!mallDistributorService.checkMemberIdUnique(mallDistributor))
        {
            return error("修改分销员失败，该会员已是分销员");
        }
        mallDistributor.setUpdateBy(getUsername());
        return toAjax(mallDistributorService.updateMallDistributor(mallDistributor));
    }

    @PreAuthorize("@ss.hasPermi('mall:distributor:remove')")
    @Log(title = "分销员", businessType = BusinessType.DELETE)
    @DeleteMapping("/{distributorIds}")
    public AjaxResult remove(@PathVariable Long[] distributorIds)
    {
        return toAjax(mallDistributorService.deleteMallDistributorByDistributorIds(distributorIds));
    }
}
