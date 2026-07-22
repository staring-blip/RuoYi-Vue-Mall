package com.ruoyi.mall.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mall.domain.MallReview;
import com.ruoyi.mall.mapper.MallReviewMapper;
import com.ruoyi.mall.service.IMallReviewService;
import com.ruoyi.mall.support.MallMerchantScopeSupport;

@Service
public class MallReviewServiceImpl implements IMallReviewService
{
    @Autowired
    private MallReviewMapper mallReviewMapper;

    @Autowired
    private MallMerchantScopeSupport merchantScopeSupport;

    @Override
    public MallReview selectMallReviewByReviewId(Long reviewId)
    {
        MallReview review = mallReviewMapper.selectMallReviewByReviewId(reviewId);
        if (review != null)
        {
            merchantScopeSupport.checkProductId(review.getProductId());
        }
        return review;
    }

    @Override
    public List<MallReview> selectMallReviewList(MallReview mallReview)
    {
        merchantScopeSupport.applyJoinQuery(mallReview);
        return mallReviewMapper.selectMallReviewList(mallReview);
    }

    @Override
    public int insertMallReview(MallReview mallReview)
    {
        merchantScopeSupport.checkProductId(mallReview.getProductId());
        return mallReviewMapper.insertMallReview(mallReview);
    }

    @Override
    public int updateMallReview(MallReview mallReview)
    {
        MallReview existing = mallReviewMapper.selectMallReviewByReviewId(mallReview.getReviewId());
        if (existing != null)
        {
            merchantScopeSupport.checkProductId(existing.getProductId());
        }
        if (mallReview.getProductId() != null)
        {
            merchantScopeSupport.checkProductId(mallReview.getProductId());
        }
        return mallReviewMapper.updateMallReview(mallReview);
    }

    @Override
    public int deleteMallReviewByReviewIds(Long[] reviewIds)
    {
        if (reviewIds != null)
        {
            for (Long reviewId : reviewIds)
            {
                MallReview review = mallReviewMapper.selectMallReviewByReviewId(reviewId);
                if (review != null)
                {
                    merchantScopeSupport.checkProductId(review.getProductId());
                }
            }
        }
        return mallReviewMapper.deleteMallReviewByReviewIds(reviewIds);
    }

    @Override
    public int deleteMallReviewByReviewId(Long reviewId)
    {
        MallReview review = mallReviewMapper.selectMallReviewByReviewId(reviewId);
        if (review != null)
        {
            merchantScopeSupport.checkProductId(review.getProductId());
        }
        return mallReviewMapper.deleteMallReviewByReviewId(reviewId);
    }
}
