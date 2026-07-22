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
import com.ruoyi.mall.domain.MallMemberLevel;
import com.ruoyi.mall.service.IMallMemberLevelService;

@RestController
@RequestMapping("/mall/memberLevel")
public class MallMemberLevelController extends BaseController
{
    @Autowired
    private IMallMemberLevelService mallMemberLevelService;

    @PreAuthorize("@ss.hasPermi('mall:memberLevel:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallMemberLevel mallMemberLevel)
    {
        startPage();
        return getDataTable(mallMemberLevelService.selectMallMemberLevelList(mallMemberLevel));
    }

    @PreAuthorize("@ss.hasPermi('mall:memberLevel:export')")
    @Log(title = "Member Level", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallMemberLevel mallMemberLevel)
    {
        List<MallMemberLevel> list = mallMemberLevelService.selectMallMemberLevelList(mallMemberLevel);
        new ExcelUtil<MallMemberLevel>(MallMemberLevel.class).exportExcel(response, list, "member_level");
    }

    @PreAuthorize("@ss.hasPermi('mall:memberLevel:query')")
    @GetMapping("/{levelId}")
    public AjaxResult getInfo(@PathVariable Long levelId)
    {
        return success(mallMemberLevelService.selectMallMemberLevelByLevelId(levelId));
    }

    @PreAuthorize("@ss.hasPermi('mall:memberLevel:add')")
    @Log(title = "Member Level", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallMemberLevel mallMemberLevel)
    {
        if (!mallMemberLevelService.checkLevelNameUnique(mallMemberLevel))
        {
            return error("add level failed, name already exists: " + mallMemberLevel.getLevelName());
        }
        mallMemberLevel.setCreateBy(getUsername());
        return toAjax(mallMemberLevelService.insertMallMemberLevel(mallMemberLevel));
    }

    @PreAuthorize("@ss.hasPermi('mall:memberLevel:edit')")
    @Log(title = "Member Level", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallMemberLevel mallMemberLevel)
    {
        if (!mallMemberLevelService.checkLevelNameUnique(mallMemberLevel))
        {
            return error("update level failed, name already exists: " + mallMemberLevel.getLevelName());
        }
        mallMemberLevel.setUpdateBy(getUsername());
        return toAjax(mallMemberLevelService.updateMallMemberLevel(mallMemberLevel));
    }

    @PreAuthorize("@ss.hasPermi('mall:memberLevel:remove')")
    @Log(title = "Member Level", businessType = BusinessType.DELETE)
    @DeleteMapping("/{levelIds}")
    public AjaxResult remove(@PathVariable Long[] levelIds)
    {
        return toAjax(mallMemberLevelService.deleteMallMemberLevelByLevelIds(levelIds));
    }
}
