package com.ruoyi.game.trade.domain.vo;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class DashboardVO {

    private Long todayOrderCount;
    private BigDecimal todaySalesAmount;
    private Long totalUserCount;
    private Long totalProductCount;
    private List<Map<String, Object>> orderTrend;
    private List<Map<String, Object>> orderStatusDistribution;
    private List<Map<String, Object>> categoryDistribution;
    private List<Map<String, Object>> topProducts;

    public Long getTodayOrderCount() {
        return todayOrderCount;
    }

    public void setTodayOrderCount(Long todayOrderCount) {
        this.todayOrderCount = todayOrderCount;
    }

    public BigDecimal getTodaySalesAmount() {
        return todaySalesAmount;
    }

    public void setTodaySalesAmount(BigDecimal todaySalesAmount) {
        this.todaySalesAmount = todaySalesAmount;
    }

    public Long getTotalUserCount() {
        return totalUserCount;
    }

    public void setTotalUserCount(Long totalUserCount) {
        this.totalUserCount = totalUserCount;
    }

    public Long getTotalProductCount() {
        return totalProductCount;
    }

    public void setTotalProductCount(Long totalProductCount) {
        this.totalProductCount = totalProductCount;
    }

    public List<Map<String, Object>> getOrderTrend() {
        return orderTrend;
    }

    public void setOrderTrend(List<Map<String, Object>> orderTrend) {
        this.orderTrend = orderTrend;
    }

    public List<Map<String, Object>> getOrderStatusDistribution() {
        return orderStatusDistribution;
    }

    public void setOrderStatusDistribution(List<Map<String, Object>> orderStatusDistribution) {
        this.orderStatusDistribution = orderStatusDistribution;
    }

    public List<Map<String, Object>> getCategoryDistribution() {
        return categoryDistribution;
    }

    public void setCategoryDistribution(List<Map<String, Object>> categoryDistribution) {
        this.categoryDistribution = categoryDistribution;
    }

    public List<Map<String, Object>> getTopProducts() {
        return topProducts;
    }

    public void setTopProducts(List<Map<String, Object>> topProducts) {
        this.topProducts = topProducts;
    }
}
