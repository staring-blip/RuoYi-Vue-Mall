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
import com.ruoyi.mall.domain.MallExpressCompany;
import com.ruoyi.mall.service.IMallExpressCompanyService;

@RestController
@RequestMapping("/mall/expressCompany")
public class MallExpressCompanyController extends BaseController
{
    @Autowired
    private IMallExpressCompanyService mallExpressCompanyService;

    @PreAuthorize("@ss.hasPermi('mall:expressCompany:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallExpressCompany mallExpressCompany)
    {
        startPage();
        return getDataTable(mallExpressCompanyService.selectMallExpressCompanyList(mallExpressCompany));
    }

    @PreAuthorize("@ss.hasPermi('mall:expressCompany:export')")
    @Log(title = "ExpressCompany", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallExpressCompany mallExpressCompany)
    {
        List<MallExpressCompany> list = mallExpressCompanyService.selectMallExpressCompanyList(mallExpressCompany);
        new ExcelUtil<MallExpressCompany>(MallExpressCompany.class).exportExcel(response, list, "express_company");
    }

    @PreAuthorize("@ss.hasPermi('mall:expressCompany:query')")
    @GetMapping("/{companyId}")
    public AjaxResult getInfo(@PathVariable Long companyId)
    {
        return success(mallExpressCompanyService.selectMallExpressCompanyByCompanyId(companyId));
    }

    @PreAuthorize("@ss.hasPermi('mall:expressCompany:add')")
    @Log(title = "ExpressCompany", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallExpressCompany mallExpressCompany)
    {
        if (!mallExpressCompanyService.checkCompanyCodeUnique(mallExpressCompany))
        {
            return error("add failed, company code already exists");
        }
        mallExpressCompany.setCreateBy(getUsername());
        return toAjax(mallExpressCompanyService.insertMallExpressCompany(mallExpressCompany));
    }

    @PreAuthorize("@ss.hasPermi('mall:expressCompany:edit')")
    @Log(title = "ExpressCompany", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallExpressCompany mallExpressCompany)
    {
        if (!mallExpressCompanyService.checkCompanyCodeUnique(mallExpressCompany))
        {
            return error("update failed, company code already exists");
        }
        mallExpressCompany.setUpdateBy(getUsername());
        return toAjax(mallExpressCompanyService.updateMallExpressCompany(mallExpressCompany));
    }

    @PreAuthorize("@ss.hasPermi('mall:expressCompany:remove')")
    @Log(title = "ExpressCompany", businessType = BusinessType.DELETE)
    @DeleteMapping("/{companyIds}")
    public AjaxResult remove(@PathVariable Long[] companyIds)
    {
        return toAjax(mallExpressCompanyService.deleteMallExpressCompanyByCompanyIds(companyIds));
    }
}
