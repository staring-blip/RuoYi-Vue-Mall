package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallReview;

public interface IMallReviewService
{
    MallReview selectMallReviewByReviewId(Long reviewId);

    List<MallReview> selectMallReviewList(MallReview mallReview);

    int insertMallReview(MallReview mallReview);

    int updateMallReview(MallReview mallReview);

    int deleteMallReviewByReviewIds(Long[] reviewIds);

    int deleteMallReviewByReviewId(Long reviewId);
}
