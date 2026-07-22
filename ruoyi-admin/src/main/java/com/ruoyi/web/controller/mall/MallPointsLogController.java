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
import com.ruoyi.mall.domain.MallPointsLog;
import com.ruoyi.mall.service.IMallPointsLogService;

/**
 * 积分流水Controller
 */
@RestController
@RequestMapping("/mall/pointsLog")
public class MallPointsLogController extends BaseController
{
    @Autowired
    private IMallPointsLogService mallPointsLogService;

    @PreAuthorize("@ss.hasPermi('mall:pointsLog:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallPointsLog mallPointsLog)
    {
        startPage();
        return getDataTable(mallPointsLogService.selectMallPointsLogList(mallPointsLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:pointsLog:export')")
    @Log(title = "积分流水", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallPointsLog mallPointsLog)
    {
        List<MallPointsLog> list = mallPointsLogService.selectMallPointsLogList(mallPointsLog);
        new ExcelUtil<MallPointsLog>(MallPointsLog.class).exportExcel(response, list, "积分流水数据");
    }

    @PreAuthorize("@ss.hasPermi('mall:pointsLog:query')")
    @GetMapping("/{logId}")
    public AjaxResult getInfo(@PathVariable Long logId)
    {
        return success(mallPointsLogService.selectMallPointsLogByLogId(logId));
    }

    @PreAuthorize("@ss.hasPermi('mall:pointsLog:add')")
    @Log(title = "积分流水", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallPointsLog mallPointsLog)
    {
        mallPointsLog.setCreateBy(getUsername());
        return toAjax(mallPointsLogService.insertMallPointsLog(mallPointsLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:pointsLog:edit')")
    @Log(title = "积分流水", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallPointsLog mallPointsLog)
    {
        mallPointsLog.setUpdateBy(getUsername());
        return toAjax(mallPointsLogService.updateMallPointsLog(mallPointsLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:pointsLog:remove')")
    @Log(title = "积分流水", businessType = BusinessType.DELETE)
    @DeleteMapping("/{logIds}")
    public AjaxResult remove(@PathVariable Long[] logIds)
    {
        return toAjax(mallPointsLogService.deleteMallPointsLogByLogIds(logIds));
    }
}
