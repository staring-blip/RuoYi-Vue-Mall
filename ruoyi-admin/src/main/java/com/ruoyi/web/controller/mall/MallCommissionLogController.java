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
import com.ruoyi.mall.domain.MallCommissionLog;
import com.ruoyi.mall.service.IMallCommissionLogService;

/**
 * 佣金流水Controller
 */
@RestController
@RequestMapping("/mall/commissionLog")
public class MallCommissionLogController extends BaseController
{
    @Autowired
    private IMallCommissionLogService mallCommissionLogService;

    @PreAuthorize("@ss.hasPermi('mall:commissionLog:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallCommissionLog mallCommissionLog)
    {
        startPage();
        return getDataTable(mallCommissionLogService.selectMallCommissionLogList(mallCommissionLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:commissionLog:export')")
    @Log(title = "佣金流水", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallCommissionLog mallCommissionLog)
    {
        List<MallCommissionLog> list = mallCommissionLogService.selectMallCommissionLogList(mallCommissionLog);
        new ExcelUtil<MallCommissionLog>(MallCommissionLog.class).exportExcel(response, list, "佣金流水数据");
    }

    @PreAuthorize("@ss.hasPermi('mall:commissionLog:query')")
    @GetMapping("/{logId}")
    public AjaxResult getInfo(@PathVariable Long logId)
    {
        return success(mallCommissionLogService.selectMallCommissionLogByLogId(logId));
    }

    @PreAuthorize("@ss.hasPermi('mall:commissionLog:add')")
    @Log(title = "佣金流水", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallCommissionLog mallCommissionLog)
    {
        mallCommissionLog.setCreateBy(getUsername());
        return toAjax(mallCommissionLogService.insertMallCommissionLog(mallCommissionLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:commissionLog:edit')")
    @Log(title = "佣金流水", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallCommissionLog mallCommissionLog)
    {
        mallCommissionLog.setUpdateBy(getUsername());
        return toAjax(mallCommissionLogService.updateMallCommissionLog(mallCommissionLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:commissionLog:remove')")
    @Log(title = "佣金流水", businessType = BusinessType.DELETE)
    @DeleteMapping("/{logIds}")
    public AjaxResult remove(@PathVariable Long[] logIds)
    {
        return toAjax(mallCommissionLogService.deleteMallCommissionLogByLogIds(logIds));
    }
}
