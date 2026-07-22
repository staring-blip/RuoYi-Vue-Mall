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

import com.ruoyi.mall.domain.MallReview;

import com.ruoyi.mall.service.IMallReviewService;

import com.ruoyi.mall.service.support.MallMerchantScopeService;



@RestController

@RequestMapping("/mall/review")

public class MallReviewController extends BaseController

{

    @Autowired

    private IMallReviewService mallReviewService;



    @Autowired

    private MallMerchantScopeService merchantScopeService;



    @PreAuthorize("@ss.hasPermi('mall:review:list')")

    @GetMapping("/list")

    public TableDataInfo list(MallReview mallReview)

    {

        merchantScopeService.applyJoinQueryScope(mallReview);

        startPage();

        return getDataTable(mallReviewService.selectMallReviewList(mallReview));

    }



    @PreAuthorize("@ss.hasPermi('mall:review:export')")

    @Log(title = "商品评价", businessType = BusinessType.EXPORT)

    @PostMapping("/export")

    public void export(HttpServletResponse response, MallReview mallReview)

    {

        merchantScopeService.applyJoinQueryScope(mallReview);

        List<MallReview> list = mallReviewService.selectMallReviewList(mallReview);

        new ExcelUtil<MallReview>(MallReview.class).exportExcel(response, list, "商品评价数据");

    }



    @PreAuthorize("@ss.hasPermi('mall:review:query')")

    @GetMapping("/{reviewId}")

    public AjaxResult getInfo(@PathVariable Long reviewId)

    {

        MallReview review = mallReviewService.selectMallReviewByReviewId(reviewId);

        if (review != null)

        {

            merchantScopeService.assertProductId(review.getProductId());

        }

        return success(review);

    }



    @PreAuthorize("@ss.hasPermi('mall:review:add')")

    @Log(title = "商品评价", businessType = BusinessType.INSERT)

    @PostMapping

    public AjaxResult add(@Validated @RequestBody MallReview mallReview)

    {

        merchantScopeService.assertProductId(mallReview.getProductId());

        mallReview.setCreateBy(getUsername());

        return toAjax(mallReviewService.insertMallReview(mallReview));

    }



    @PreAuthorize("@ss.hasPermi('mall:review:edit')")

    @Log(title = "商品评价", businessType = BusinessType.UPDATE)

    @PutMapping

    public AjaxResult edit(@Validated @RequestBody MallReview mallReview)

    {

        MallReview existing = mallReviewService.selectMallReviewByReviewId(mallReview.getReviewId());

        if (existing != null)

        {

            merchantScopeService.assertProductId(existing.getProductId());

        }

        merchantScopeService.assertProductId(mallReview.getProductId());

        mallReview.setUpdateBy(getUsername());

        return toAjax(mallReviewService.updateMallReview(mallReview));

    }



    @PreAuthorize("@ss.hasPermi('mall:review:remove')")

    @Log(title = "商品评价", businessType = BusinessType.DELETE)

    @DeleteMapping("/{reviewIds}")

    public AjaxResult remove(@PathVariable Long[] reviewIds)

    {

        for (Long reviewId : reviewIds)

        {

            MallReview review = mallReviewService.selectMallReviewByReviewId(reviewId);

            if (review != null)

            {

                merchantScopeService.assertProductId(review.getProductId());

            }

        }

        return toAjax(mallReviewService.deleteMallReviewByReviewIds(reviewIds));

    }

}


