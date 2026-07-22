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
import com.ruoyi.mall.domain.MallOrderConfig;
import com.ruoyi.mall.service.IMallOrderConfigService;

@RestController
@RequestMapping("/mall/orderConfig")
public class MallOrderConfigController extends BaseController
{
    @Autowired
    private IMallOrderConfigService mallOrderConfigService;

    @PreAuthorize("@ss.hasPermi('mall:orderConfig:list')")
    @GetMapping("/list")
    public TableDataInfo list(MallOrderConfig mallOrderConfig)
    {
        startPage();
        return getDataTable(mallOrderConfigService.selectMallOrderConfigList(mallOrderConfig));
    }

    @PreAuthorize("@ss.hasPermi('mall:orderConfig:export')")
    @Log(title = "Order Config", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MallOrderConfig mallOrderConfig)
    {
        List<MallOrderConfig> list = mallOrderConfigService.selectMallOrderConfigList(mallOrderConfig);
        new ExcelUtil<MallOrderConfig>(MallOrderConfig.class).exportExcel(response, list, "order_config");
    }

    @PreAuthorize("@ss.hasPermi('mall:orderConfig:query')")
    @GetMapping("/{configId}")
    public AjaxResult getInfo(@PathVariable Long configId)
    {
        return success(mallOrderConfigService.selectMallOrderConfigByConfigId(configId));
    }

    @PreAuthorize("@ss.hasPermi('mall:orderConfig:add')")
    @Log(title = "Order Config", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MallOrderConfig mallOrderConfig)
    {
        if (!mallOrderConfigService.checkConfigKeyUnique(mallOrderConfig))
        {
            return error("add config failed, key already exists: " + mallOrderConfig.getConfigKey());
        }
        mallOrderConfig.setCreateBy(getUsername());
        return toAjax(mallOrderConfigService.insertMallOrderConfig(mallOrderConfig));
    }

    @PreAuthorize("@ss.hasPermi('mall:orderConfig:edit')")
    @Log(title = "Order Config", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MallOrderConfig mallOrderConfig)
    {
        if (!mallOrderConfigService.checkConfigKeyUnique(mallOrderConfig))
        {
            return error("update config failed, key already exists: " + mallOrderConfig.getConfigKey());
        }
        mallOrderConfig.setUpdateBy(getUsername());
        return toAjax(mallOrderConfigService.updateMallOrderConfig(mallOrderConfig));
    }

    @PreAuthorize("@ss.hasPermi('mall:orderConfig:remove')")
    @Log(title = "Order Config", businessType = BusinessType.DELETE)
    @DeleteMapping("/{configIds}")
    public AjaxResult remove(@PathVariable Long[] configIds)
    {
        return toAjax(mallOrderConfigService.deleteMallOrderConfigByConfigIds(configIds));
    }
}
