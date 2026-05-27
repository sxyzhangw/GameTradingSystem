package com.ruoyi.game.trade.mapper;

import com.ruoyi.game.trade.domain.TradeProduct;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 商品推荐数据访问层
 */
@Mapper
public interface RecommendMapper {

    /**
     * 查询热门商品（按销量排序）
     */
    List<TradeProduct> selectHotProducts(@Param("limit") int limit);

    /**
     * 查询用户行为商品（浏览、收藏、购买）
     */
    List<Long> selectUserBehaviorProducts(@Param("userId") Long userId);

    /**
     * 查询用户偏好（游戏和分类）
     */
    List<Map<String, Object>> selectUserPreferences(@Param("userId") Long userId);

    /**
     * 根据游戏和分类查询商品
     */
    List<TradeProduct> selectProductsByGameAndCategory(
            @Param("gameId") Long gameId,
            @Param("categoryId") Long categoryId,
            @Param("limit") int limit
    );

    /**
     * 查询用户最近浏览的游戏
     */
    List<Map<String, Object>> selectUserRecentGames(
            @Param("userId") Long userId,
            @Param("limit") int limit
    );

    /**
     * 根据游戏查询商品
     */
    List<TradeProduct> selectProductsByGame(
            @Param("gameId") Long gameId,
            @Param("limit") int limit
    );

    /**
     * 根据ID查询商品
     */
    TradeProduct selectProductById(@Param("productId") Long productId);

    /**
     * 根据游戏和品质查询商品
     */
    List<TradeProduct> selectProductsByGameAndRarity(
            @Param("gameId") Long gameId,
            @Param("rarityId") Long rarityId,
            @Param("limit") int limit
    );

    /**
     * 查询同游戏的热销商品
     */
    List<TradeProduct> selectHotProductsByGame(
            @Param("gameId") Long gameId,
            @Param("excludeProductId") Long excludeProductId,
            @Param("limit") int limit
    );
}
