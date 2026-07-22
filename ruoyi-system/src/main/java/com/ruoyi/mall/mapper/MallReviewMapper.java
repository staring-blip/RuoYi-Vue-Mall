package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallReview;

public interface MallReviewMapper
{
    MallReview selectMallReviewByReviewId(Long reviewId);

    List<MallReview> selectMallReviewList(MallReview mallReview);

    int insertMallReview(MallReview mallReview);

    int updateMallReview(MallReview mallReview);

    int deleteMallReviewByReviewId(Long reviewId);

    int deleteMallReviewByReviewIds(Long[] reviewIds);
}
