package com.ruoyi.mall.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mall.domain.MallDashboardVo;
import com.ruoyi.mall.mapper.MallDashboardMapper;
import com.ruoyi.mall.service.IMallDashboardService;

@Service
public class MallDashboardServiceImpl implements IMallDashboardService
{
    private static final int TREND_DAYS = 7;
    private static final int PRODUCT_TOP_LIMIT = 5;

    @Autowired
    private MallDashboardMapper mallDashboardMapper;

    @Override
    public MallDashboardVo getDashboardStats()
    {
        MallDashboardVo vo = new MallDashboardVo();
        vo.setTotalSalesAmount(defaultAmount(mallDashboardMapper.selectTotalSalesAmount()));
        vo.setPaidOrderCount(defaultLong(mallDashboardMapper.selectPaidOrderCount()));
        vo.setTotalOrderCount(defaultLong(mallDashboardMapper.selectTotalOrderCount()));
        vo.setMemberCount(defaultLong(mallDashboardMapper.selectMemberCount()));
        vo.setProductCount(defaultLong(mallDashboardMapper.selectProductCount()));
        vo.setPendingMessageCount(defaultLong(mallDashboardMapper.selectPendingMessageCount()));
        fillOrderTrend(vo);
        vo.setOrderStatusStats(mallDashboardMapper.selectOrderStatusStats());
        vo.setProductTopStats(mallDashboardMapper.selectProductTopStats(PRODUCT_TOP_LIMIT));
        return vo;
    }

    private void fillOrderTrend(MallDashboardVo vo)
    {
        List<Map<String, Object>> rows = mallDashboardMapper.selectOrderTrend(TREND_DAYS);
        Map<String, Map<String, Object>> rowMap = new HashMap<>();
        for (Map<String, Object> row : rows)
        {
            rowMap.put(String.valueOf(row.get("statDate")), row);
        }

        DateTimeFormatter keyFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter labelFmt = DateTimeFormatter.ofPattern("MM-dd");
        LocalDate today = LocalDate.now();
        List<String> dates = new ArrayList<>();
        List<BigDecimal> amounts = new ArrayList<>();
        List<Long> counts = new ArrayList<>();

        for (int i = TREND_DAYS - 1; i >= 0; i--)
        {
            LocalDate day = today.minusDays(i);
            String key = day.format(keyFmt);
            Map<String, Object> row = rowMap.get(key);
            dates.add(day.format(labelFmt));
            if (row == null)
            {
                amounts.add(BigDecimal.ZERO);
                counts.add(0L);
            }
            else
            {
                amounts.add(toBigDecimal(row.get("orderAmount")));
                counts.add(toLong(row.get("orderCount")));
            }
        }

        vo.setTrendDates(dates);
        vo.setTrendAmounts(amounts);
        vo.setTrendCounts(counts);
    }

    private BigDecimal defaultAmount(BigDecimal value)
    {
        return value == null ? BigDecimal.ZERO : value;
    }

    private Long defaultLong(Long value)
    {
        return value == null ? 0L : value;
    }

    private BigDecimal toBigDecimal(Object value)
    {
        if (value == null)
        {
            return BigDecimal.ZERO;
        }
        if (value instanceof BigDecimal)
        {
            return (BigDecimal) value;
        }
        return new BigDecimal(String.valueOf(value));
    }

    private Long toLong(Object value)
    {
        if (value == null)
        {
            return 0L;
        }
        if (value instanceof Long)
        {
            return (Long) value;
        }
        if (value instanceof Integer)
        {
            return ((Integer) value).longValue();
        }
        return Long.parseLong(String.valueOf(value));
    }
}
