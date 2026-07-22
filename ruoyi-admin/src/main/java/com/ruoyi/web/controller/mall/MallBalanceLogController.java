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
import com.ruoyi.mall.domain.MallBalanceLog;
import com.ruoyi.mall.service.IMallBalanceLogService;

/**
 * 余额流水Controller
 */
@RestController
@RequestMapping("/mall/balanceLog")
public class MallBalanceLogController extends BaseController
{
    @Autowired
    private IMallBalanceLogService mallBalanceLogService;

    @PreAuthorize("@ss.hasPermi('mall:balanceLog:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallBalanceLog mallBalanceLog)
    {
        startPage();
        return getDataTable(mallBalanceLogService.selectMallBalanceLogList(mallBalanceLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:balanceLog:export')")
    @Log(title = "余额流水", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallBalanceLog mallBalanceLog)
    {
        List<MallBalanceLog> list = mallBalanceLogService.selectMallBalanceLogList(mallBalanceLog);
        new ExcelUtil<MallBalanceLog>(MallBalanceLog.class).exportExcel(response, list, "余额流水数据");
    }

    @PreAuthorize("@ss.hasPermi('mall:balanceLog:query')")
    @GetMapping("/{logId}")
    public AjaxResult getInfo(@PathVariable Long logId)
    {
        return success(mallBalanceLogService.selectMallBalanceLogByLogId(logId));
    }

    @PreAuthorize("@ss.hasPermi('mall:balanceLog:add')")
    @Log(title = "余额流水", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallBalanceLog mallBalanceLog)
    {
        mallBalanceLog.setCreateBy(getUsername());
        return toAjax(mallBalanceLogService.insertMallBalanceLog(mallBalanceLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:balanceLog:edit')")
    @Log(title = "余额流水", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallBalanceLog mallBalanceLog)
    {
        mallBalanceLog.setUpdateBy(getUsername());
        return toAjax(mallBalanceLogService.updateMallBalanceLog(mallBalanceLog));
    }

    @PreAuthorize("@ss.hasPermi('mall:balanceLog:remove')")
    @Log(title = "余额流水", businessType = BusinessType.DELETE)
    @DeleteMapping("/{logIds}")
    public AjaxResult remove(@PathVariable Long[] logIds)
    {
        return toAjax(mallBalanceLogService.deleteMallBalanceLogByLogIds(logIds));
    }
}
