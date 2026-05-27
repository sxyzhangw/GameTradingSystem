package com.ruoyi.game.trade.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.game.trade.domain.vo.DashboardVO;
import com.ruoyi.game.trade.service.IDashboardService;

@RestController
@RequestMapping("/game/dashboard")
public class DashboardController extends BaseController {

    @Autowired
    private IDashboardService dashboardService;

    @PreAuthorize("@ss.hasPermi('game:dashboard:view')")
    @GetMapping("/data")
    public AjaxResult getDashboardData() {
        DashboardVO data = dashboardService.getDashboardData();
        return success(data);
    }
}
