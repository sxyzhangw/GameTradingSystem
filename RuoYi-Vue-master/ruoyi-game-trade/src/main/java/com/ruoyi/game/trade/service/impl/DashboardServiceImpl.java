package com.ruoyi.game.trade.service.impl;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.game.trade.domain.vo.DashboardVO;
import com.ruoyi.game.trade.mapper.DashboardMapper;
import com.ruoyi.game.trade.service.IDashboardService;

@Service
public class DashboardServiceImpl implements IDashboardService {

    @Autowired
    private DashboardMapper dashboardMapper;

    @Override
    public DashboardVO getDashboardData() {
        DashboardVO vo = new DashboardVO();

        vo.setTodayOrderCount(dashboardMapper.countTodayOrders());
        vo.setTodaySalesAmount(dashboardMapper.sumTodaySalesAmount());
        vo.setTotalUserCount(dashboardMapper.countTotalUsers());
        vo.setTotalProductCount(dashboardMapper.countTotalProducts());
        vo.setOrderTrend(dashboardMapper.selectOrderTrendLast7Days());
        vo.setOrderStatusDistribution(dashboardMapper.selectOrderStatusDistribution());
        vo.setCategoryDistribution(dashboardMapper.selectCategoryDistribution());
        vo.setTopProducts(dashboardMapper.selectTopProducts());

        return vo;
    }
}
