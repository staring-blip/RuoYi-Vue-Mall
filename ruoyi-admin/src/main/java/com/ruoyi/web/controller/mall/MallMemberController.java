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
import com.ruoyi.mall.domain.MallMember;
import com.ruoyi.mall.service.IMallMemberService;

@RestController
@RequestMapping("/mall/member")
public class MallMemberController extends BaseController
{
    @Autowired
    private IMallMemberService mallMemberService;

    @PreAuthorize("@ss.hasPermi('mall:member:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallMember mallMember)
    {
        startPage();
        return getDataTable(mallMemberService.selectMallMemberList(mallMember));
    }

    @PreAuthorize("@ss.hasPermi('mall:member:export')")
    @Log(title = "Member", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallMember mallMember)
    {
        List<MallMember> list = mallMemberService.selectMallMemberList(mallMember);
        new ExcelUtil<MallMember>(MallMember.class).exportExcel(response, list, "member_data");
    }

    @PreAuthorize("@ss.hasPermi('mall:member:query')")
    @GetMapping("/{memberId}")
    public AjaxResult getInfo(@PathVariable Long memberId)
    {
        return success(mallMemberService.selectMallMemberByMemberId(memberId));
    }

    @PreAuthorize("@ss.hasPermi('mall:member:add')")
    @Log(title = "Member", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallMember mallMember)
    {
        if (!mallMemberService.checkPhoneUnique(mallMember))
        {
            return error("add member failed, phone already exists: " + mallMember.getPhone());
        }
        mallMember.setCreateBy(getUsername());
        return toAjax(mallMemberService.insertMallMember(mallMember));
    }

    @PreAuthorize("@ss.hasPermi('mall:member:edit')")
    @Log(title = "Member", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallMember mallMember)
    {
        if (!mallMemberService.checkPhoneUnique(mallMember))
        {
            return error("update member failed, phone already exists: " + mallMember.getPhone());
        }
        mallMember.setUpdateBy(getUsername());
        return toAjax(mallMemberService.updateMallMember(mallMember));
    }

    @PreAuthorize("@ss.hasPermi('mall:member:remove')")
    @Log(title = "Member", businessType = BusinessType.DELETE)
    @DeleteMapping("/{memberIds}")
    public AjaxResult remove(@PathVariable Long[] memberIds)
    {
        return toAjax(mallMemberService.deleteMallMemberByMemberIds(memberIds));
    }
}
