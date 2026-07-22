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

import com.ruoyi.mall.domain.MallStockLog;

import com.ruoyi.mall.service.IMallStockLogService;

import com.ruoyi.mall.service.support.MallMerchantScopeService;



/**

 * 库存流水Controller

 */

@RestController

@RequestMapping("/mall/stockLog")

public class MallStockLogController extends BaseController

{

    @Autowired

    private IMallStockLogService mallStockLogService;



    @Autowired

    private MallMerchantScopeService merchantScopeService;



    @PreAuthorize("@ss.hasPermi('mall:stockLog:list')")

    @GetMapping("/list")

    public TableDataInfo list(MallStockLog mallStockLog)

    {

        merchantScopeService.applyJoinQueryScope(mallStockLog);

        startPage();

        return getDataTable(mallStockLogService.selectMallStockLogList(mallStockLog));

    }



    @PreAuthorize("@ss.hasPermi('mall:stockLog:export')")

    @Log(title = "库存日志", businessType = BusinessType.EXPORT)

    @PostMapping("/export")

    public void export(HttpServletResponse response, MallStockLog mallStockLog)

    {

        merchantScopeService.applyJoinQueryScope(mallStockLog);

        List<MallStockLog> list = mallStockLogService.selectMallStockLogList(mallStockLog);

        new ExcelUtil<MallStockLog>(MallStockLog.class).exportExcel(response, list, "库存流水数据");

    }



    @PreAuthorize("@ss.hasPermi('mall:stockLog:query')")

    @GetMapping("/{logId}")

    public AjaxResult getInfo(@PathVariable Long logId)

    {

        MallStockLog log = mallStockLogService.selectMallStockLogByLogId(logId);

        if (log != null)

        {

            merchantScopeService.assertProductId(log.getProductId());

        }

        return success(log);

    }



    @PreAuthorize("@ss.hasPermi('mall:stockLog:add')")

    @Log(title = "库存日志", businessType = BusinessType.INSERT)

    @PostMapping

    public AjaxResult add(@Validated @RequestBody MallStockLog mallStockLog)

    {

        merchantScopeService.assertProductId(mallStockLog.getProductId());

        mallStockLog.setCreateBy(getUsername());

        if (mallStockLog.getOperator() == null || mallStockLog.getOperator().isEmpty())

        {

            mallStockLog.setOperator(getUsername());

        }

        return toAjax(mallStockLogService.insertMallStockLog(mallStockLog));

    }



    @PreAuthorize("@ss.hasPermi('mall:stockLog:edit')")

    @Log(title = "库存日志", businessType = BusinessType.UPDATE)

    @PutMapping

    public AjaxResult edit(@Validated @RequestBody MallStockLog mallStockLog)

    {

        MallStockLog existing = mallStockLogService.selectMallStockLogByLogId(mallStockLog.getLogId());

        if (existing != null)

        {

            merchantScopeService.assertProductId(existing.getProductId());

        }

        merchantScopeService.assertProductId(mallStockLog.getProductId());

        mallStockLog.setUpdateBy(getUsername());

        return toAjax(mallStockLogService.updateMallStockLog(mallStockLog));

    }



    @PreAuthorize("@ss.hasPermi('mall:stockLog:remove')")

    @Log(title = "库存日志", businessType = BusinessType.DELETE)

    @DeleteMapping("/{logIds}")

    public AjaxResult remove(@PathVariable Long[] logIds)

    {

        for (Long logId : logIds)

        {

            MallStockLog log = mallStockLogService.selectMallStockLogByLogId(logId);

            if (log != null)

            {

                merchantScopeService.assertProductId(log.getProductId());

            }

        }

        return toAjax(mallStockLogService.deleteMallStockLogByLogIds(logIds));

    }

}


