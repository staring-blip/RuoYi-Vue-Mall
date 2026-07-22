package com.ruoyi.common.utils.mall;

import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * Mall merchant context helpers.
 * Platform admins see all data; merchant users are scoped by merchant_id.
 */
public final class MallMerchantUtils
{
    private MallMerchantUtils()
    {
    }

    /** Current merchant id, null for platform accounts. */
    public static Long getMerchantId()
    {
        try
        {
            return SecurityUtils.getLoginUser().getMerchantId();
        }
        catch (Exception e)
        {
            return null;
        }
    }

    /** True when the login user is bound to a merchant. */
    public static boolean isMerchantUser()
    {
        Long merchantId = getMerchantId();
        return merchantId != null && merchantId > 0;
    }

    /** True for super admin or accounts without merchant_id. */
    public static boolean isPlatformAdmin()
    {
        return SecurityUtils.isAdmin() || !isMerchantUser();
    }

    /** Require a bound merchant id or throw 403. */
    public static Long requireMerchantId()
    {
        Long merchantId = getMerchantId();
        if (merchantId == null || merchantId <= 0)
        {
            throw new ServiceException("\u5f53\u524d\u8d26\u53f7\u672a\u7ed1\u5b9a\u5546\u6237\uff0c\u65e0\u6cd5\u6267\u884c\u8be5\u64cd\u4f5c", HttpStatus.FORBIDDEN);
        }
        return merchantId;
    }

    /** Resolve list-query merchant filter. */
    public static Long resolveQueryMerchantId(Long requestedMerchantId)
    {
        if (isPlatformAdmin())
        {
            return requestedMerchantId;
        }
        return requireMerchantId();
    }

    /** Resolve merchant id on create/update. */
    public static Long resolveWriteMerchantId(Long requestedMerchantId)
    {
        if (isPlatformAdmin())
        {
            return requestedMerchantId;
        }
        return requireMerchantId();
    }

    /** Ensure row belongs to current merchant (skip for platform admin). */
    public static void assertMerchantAccess(Long dataMerchantId)
    {
        if (isPlatformAdmin())
        {
            return;
        }
        Long merchantId = requireMerchantId();
        if (dataMerchantId == null || !merchantId.equals(dataMerchantId))
        {
            throw new ServiceException("\u65e0\u6743\u8bbf\u95ee\u8be5\u5546\u6237\u6570\u636e", HttpStatus.FORBIDDEN);
        }
    }

    public static void applyQueryMerchantId(MerchantScoped query)
    {
        if (query == null)
        {
            return;
        }
        query.setMerchantId(resolveQueryMerchantId(query.getMerchantId()));
    }

    public static void applyWriteMerchantId(MerchantScoped entity)
    {
        if (entity == null)
        {
            return;
        }
        entity.setMerchantId(resolveWriteMerchantId(entity.getMerchantId()));
    }

    /** Apply merchant filter for queries joined through mall_product. */
    public static void applyJoinQueryScope(BaseEntity query)
    {
        if (query == null || isPlatformAdmin())
        {
            return;
        }
        query.getParams().put("merchantId", requireMerchantId());
    }
}
