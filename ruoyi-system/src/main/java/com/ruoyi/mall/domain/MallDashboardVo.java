package com.ruoyi.mall.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class MallDashboardVo
{
    private BigDecimal totalSalesAmount = BigDecimal.ZERO;
    private Long paidOrderCount = 0L;
    private Long totalOrderCount = 0L;
    private Long memberCount = 0L;
    private Long productCount = 0L;
    private Long pendingMessageCount = 0L;
    private List<String> trendDates = new ArrayList<>();
    private List<BigDecimal> trendAmounts = new ArrayList<>();
    private List<Long> trendCounts = new ArrayList<>();
    private List<MallDashboardItem> orderStatusStats = new ArrayList<>();
    private List<MallDashboardItem> productTopStats = new ArrayList<>();

    public BigDecimal getTotalSalesAmount() { return totalSalesAmount; }
    public void setTotalSalesAmount(BigDecimal totalSalesAmount) { this.totalSalesAmount = totalSalesAmount; }

    public Long getPaidOrderCount() { return paidOrderCount; }
    public void setPaidOrderCount(Long paidOrderCount) { this.paidOrderCount = paidOrderCount; }

    public Long getTotalOrderCount() { return totalOrderCount; }
    public void setTotalOrderCount(Long totalOrderCount) { this.totalOrderCount = totalOrderCount; }

    public Long getMemberCount() { return memberCount; }
    public void setMemberCount(Long memberCount) { this.memberCount = memberCount; }

    public Long getProductCount() { return productCount; }
    public void setProductCount(Long productCount) { this.productCount = productCount; }

    public Long getPendingMessageCount() { return pendingMessageCount; }
    public void setPendingMessageCount(Long pendingMessageCount) { this.pendingMessageCount = pendingMessageCount; }

    public List<String> getTrendDates() { return trendDates; }
    public void setTrendDates(List<String> trendDates) { this.trendDates = trendDates; }

    public List<BigDecimal> getTrendAmounts() { return trendAmounts; }
    public void setTrendAmounts(List<BigDecimal> trendAmounts) { this.trendAmounts = trendAmounts; }

    public List<Long> getTrendCounts() { return trendCounts; }
    public void setTrendCounts(List<Long> trendCounts) { this.trendCounts = trendCounts; }

    public List<MallDashboardItem> getOrderStatusStats() { return orderStatusStats; }
    public void setOrderStatusStats(List<MallDashboardItem> orderStatusStats) { this.orderStatusStats = orderStatusStats; }

    public List<MallDashboardItem> getProductTopStats() { return productTopStats; }
    public void setProductTopStats(List<MallDashboardItem> productTopStats) { this.productTopStats = productTopStats; }

    public static class MallDashboardItem
    {
        private String name;
        private BigDecimal value;
        private Long count;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public BigDecimal getValue() { return value; }
        public void setValue(BigDecimal value) { this.value = value; }

        public Long getCount() { return count; }
        public void setCount(Long count) { this.count = count; }
    }
}
