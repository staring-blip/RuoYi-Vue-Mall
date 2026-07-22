package com.ruoyi.web.controller.mall;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.mall.service.IMallDashboardService;

@RestController
@RequestMapping("/mall/dashboard")
public class MallDashboardController extends BaseController
{
    @Autowired
    private IMallDashboardService mallDashboardService;

    @PreAuthorize("@ss.hasPermi('mall:dashboard:view')")
    @GetMapping("/stats")
    public AjaxResult stats()
    {
        return success(mallDashboardService.getDashboardStats());
    }
}
