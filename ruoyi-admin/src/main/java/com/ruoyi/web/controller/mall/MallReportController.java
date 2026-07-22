package com.ruoyi.web.controller.mall;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mall.domain.MallReportMemberVo;
import com.ruoyi.mall.domain.MallReportOrderVo;
import com.ruoyi.mall.domain.MallReportProductVo;
import com.ruoyi.mall.domain.MallReportQuery;
import com.ruoyi.mall.service.IMallReportService;

@RestController
@RequestMapping("/mall/report")
public class MallReportController extends BaseController
{
    @Autowired
    private IMallReportService mallReportService;

    @PreAuthorize("@ss.hasPermi('mall:report:view')")
    @GetMapping("/order/list")
    public TableDataInfo orderList(MallReportQuery query)
    {
        startPage();
        List<MallReportOrderVo> list = mallReportService.selectOrderReportList(query);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('mall:report:view')")
    @Log(title = "Order Report", businessType = BusinessType.EXPORT)
    @PostMapping("/order/export")
    public void exportOrder(HttpServletResponse response, MallReportQuery query)
    {
        List<MallReportOrderVo> list = mallReportService.selectOrderReportList(query);
        new ExcelUtil<MallReportOrderVo>(MallReportOrderVo.class).exportExcel(response, list, "order_report");
    }

    @PreAuthorize("@ss.hasPermi('mall:report:view')")
    @GetMapping("/product/list")
    public TableDataInfo productList(MallReportQuery query)
    {
        startPage();
        List<MallReportProductVo> list = mallReportService.selectProductReportList(query);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('mall:report:view')")
    @Log(title = "Product Report", businessType = BusinessType.EXPORT)
    @PostMapping("/product/export")
    public void exportProduct(HttpServletResponse response, MallReportQuery query)
    {
        List<MallReportProductVo> list = mallReportService.selectProductReportList(query);
        new ExcelUtil<MallReportProductVo>(MallReportProductVo.class).exportExcel(response, list, "product_report");
    }

    @PreAuthorize("@ss.hasPermi('mall:report:view')")
    @GetMapping("/member/list")
    public TableDataInfo memberList(MallReportQuery query)
    {
        startPage();
        List<MallReportMemberVo> list = mallReportService.selectMemberReportList(query);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('mall:report:view')")
    @Log(title = "Member Report", businessType = BusinessType.EXPORT)
    @PostMapping("/member/export")
    public void exportMember(HttpServletResponse response, MallReportQuery query)
    {
        List<MallReportMemberVo> list = mallReportService.selectMemberReportList(query);
        new ExcelUtil<MallReportMemberVo>(MallReportMemberVo.class).exportExcel(response, list, "member_report");
    }
}
