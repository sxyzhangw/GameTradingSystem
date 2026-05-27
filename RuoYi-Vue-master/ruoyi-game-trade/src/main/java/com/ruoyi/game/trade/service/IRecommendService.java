package com.ruoyi.game.trade.service;

import com.ruoyi.game.trade.domain.TradeProduct;
import java.util.List;

/**
 * 商品推荐服务接口
 * 混合推荐算法：基于销量 + 用户行为 + 同游戏
 */
public interface IRecommendService {

    /**
     * 猜你喜欢（首页推荐）
     * 混合推荐算法：
     * - 30% 基于销量（热门商品）
     * - 40% 基于用户行为（浏览/收藏/购买历史）
     * - 30% 基于同游戏推荐
     *
     * @param userId 用户ID（null 表示匿名用户，只返回热门商品）
     * @param limit 推荐数量
     * @return 推荐商品列表
     */
    List<TradeProduct> recommendForYou(Long userId, int limit);

    /**
     * 看了又看（商品详情页推荐）
     * 基于同游戏、同分类、同品质的商品推荐
     *
     * @param productId 当前商品ID
     * @param limit 推荐数量
     * @return 推荐商品列表
     */
    List<TradeProduct> recommendSimilarProducts(Long productId, int limit);

    /**
     * 买了又买（购物车/订单确认页推荐）
     * 基于同游戏的其他热销商品
     *
     * @param gameId 游戏ID
     * @param excludeProductId 排除的商品ID（当前商品）
     * @param limit 推荐数量
     * @return 推荐商品列表
     */
    List<TradeProduct> recommendBoughtTogether(Long gameId, Long excludeProductId, int limit);
}
