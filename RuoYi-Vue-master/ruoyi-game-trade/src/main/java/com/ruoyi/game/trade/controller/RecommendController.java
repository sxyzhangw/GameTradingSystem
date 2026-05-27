package com.ruoyi.game.trade.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.game.trade.service.IRecommendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 商品推荐控制器
 */
@RestController
@RequestMapping("/game/recommend")
public class RecommendController extends BaseController {

    @Autowired
    private IRecommendService recommendService;

    /**
     * 猜你喜欢（首页推荐）
     */
    @GetMapping("/forYou")
    public AjaxResult recommendForYou(@RequestParam(defaultValue = "10") int limit) {
        Long userId = null;
        try {
            userId = SecurityUtils.getUserId();
        } catch (Exception e) {
            // 未登录用户
        }
        return success(recommendService.recommendForYou(userId, limit));
    }

    /**
     * 看了又看（商品详情页推荐）
     */
    @GetMapping("/similar")
    public AjaxResult recommendSimilar(@RequestParam Long productId,
                                       @RequestParam(defaultValue = "6") int limit) {
        return success(recommendService.recommendSimilarProducts(productId, limit));
    }

    /**
     * 买了又买（购物车/订单确认页推荐）
     */
    @GetMapping("/boughtTogether")
    public AjaxResult recommendBoughtTogether(@RequestParam Long gameId,
                                              @RequestParam(required = false) Long excludeProductId,
                                              @RequestParam(defaultValue = "4") int limit) {
        return success(recommendService.recommendBoughtTogether(gameId, excludeProductId, limit));
    }
}
