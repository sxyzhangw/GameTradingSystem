package com.ruoyi.game.trade.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DashboardMapper {

    Long countTodayOrders();

    BigDecimal sumTodaySalesAmount();

    Long countTotalUsers();

    Long countTotalProducts();

    List<Map<String, Object>> selectOrderTrendLast7Days();

    List<Map<String, Object>> selectOrderStatusDistribution();

    List<Map<String, Object>> selectCategoryDistribution();

    List<Map<String, Object>> selectTopProducts();
}
