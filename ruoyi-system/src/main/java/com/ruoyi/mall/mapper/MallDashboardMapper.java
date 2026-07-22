package com.ruoyi.mall.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.mall.domain.MallDashboardVo.MallDashboardItem;

public interface MallDashboardMapper
{
    BigDecimal selectTotalSalesAmount();

    Long selectPaidOrderCount();

    Long selectTotalOrderCount();

    Long selectMemberCount();

    Long selectProductCount();

    Long selectPendingMessageCount();

    List<Map<String, Object>> selectOrderTrend(@Param("days") int days);

    List<MallDashboardItem> selectOrderStatusStats();

    List<MallDashboardItem> selectProductTopStats(@Param("limit") int limit);
}
