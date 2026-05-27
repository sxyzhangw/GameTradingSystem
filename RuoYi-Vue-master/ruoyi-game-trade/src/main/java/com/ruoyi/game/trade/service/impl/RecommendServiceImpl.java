package com.ruoyi.game.trade.service.impl;

import com.ruoyi.game.trade.domain.TradeProduct;
import com.ruoyi.game.trade.mapper.RecommendMapper;
import com.ruoyi.game.trade.service.IRecommendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 商品推荐服务实现类
 */
@Service
public class RecommendServiceImpl implements IRecommendService {

    @Autowired
    private RecommendMapper recommendMapper;

    /**
     * 猜你喜欢（首页推荐）
     */
    @Override
    public List<TradeProduct> recommendForYou(Long userId, int limit) {
        // 匿名用户：只返回热门商品
        if (userId == null) {
            return recommendMapper.selectHotProducts(limit);
        }

        // 已登录用户：混合推荐
        List<RecommendScore> scoredProducts = new ArrayList<>();

        // 1. 获取用户行为数据（浏览、收藏、购买历史）
        List<Long> userBehaviorProductIds = recommendMapper.selectUserBehaviorProducts(userId);
        Set<Long> behaviorProductSet = new HashSet<>(userBehaviorProductIds);

        // 2. 基于用户行为推荐（40%权重）
        if (!behaviorProductSet.isEmpty()) {
            // 获取用户喜欢的游戏和分类
            List<Map<String, Object>> userPreferences = recommendMapper.selectUserPreferences(userId);

            for (Map<String, Object> pref : userPreferences) {
                Long gameId = convertToLong(pref.get("gameId"));
                Long categoryId = pref.get("categoryId") != null ? convertToLong(pref.get("categoryId")) : null;
                Integer score = convertToInteger(pref.get("score"));

                // 查询同类商品
                List<TradeProduct> similarProducts = recommendMapper.selectProductsByGameAndCategory(
                        gameId, categoryId, 20);

                for (TradeProduct product : similarProducts) {
                    if (!behaviorProductSet.contains(product.getProductId())) {
                        scoredProducts.add(new RecommendScore(product, score * 0.4));
                    }
                }
            }
        }

        // 3. 基于销量推荐（30%权重）
        List<TradeProduct> hotProducts = recommendMapper.selectHotProducts(20);
        for (TradeProduct product : hotProducts) {
            if (!behaviorProductSet.contains(product.getProductId())) {
                // 销量分数：log(销量+1) * 权重
                double salesScore = Math.log(product.getSalesCount() + 1) * 10 * 0.3;
                scoredProducts.add(new RecommendScore(product, salesScore));
            }
        }

        // 4. 基于同游戏推荐（30%权重）
        if (!behaviorProductSet.isEmpty()) {
            // 获取用户最近浏览的商品游戏
            List<Map<String, Object>> recentGames = recommendMapper.selectUserRecentGames(userId, 3);

            for (Map<String, Object> game : recentGames) {
                Long gameId = convertToLong(game.get("gameId"));
                List<TradeProduct> gameProducts = recommendMapper.selectProductsByGame(gameId, 15);

                for (TradeProduct product : gameProducts) {
                    if (!behaviorProductSet.contains(product.getProductId())) {
                        // 同游戏推荐分数：基础分 * 权重
                        double gameScore = 5 * 0.3;
                        scoredProducts.add(new RecommendScore(product, gameScore));
                    }
                }
            }
        }

        // 按分数排序并返回指定数量
        return scoredProducts.stream()
                .sorted((a, b) -> Double.compare(b.getScore(), a.getScore()))
                .limit(limit)
                .map(RecommendScore::getProduct)
                .collect(Collectors.toList());
    }

    /**
     * 安全地将Object转换为Long
     */
    private Long convertToLong(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).longValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        // 如果是字符串，尝试解析
        if (obj instanceof String) {
            return Long.parseLong((String) obj);
        }
        throw new IllegalArgumentException("无法将对象转换为Long类型: " + obj.getClass());
    }

    /**
     * 安全地将Object转换为Integer
     */
    private Integer convertToInteger(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Long) {
            return ((Long) obj).intValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        // 如果是字符串，尝试解析
        if (obj instanceof String) {
            return Integer.parseInt((String) obj);
        }
        throw new IllegalArgumentException("无法将对象转换为Integer类型: " + obj.getClass());
    }

    @Override
    public List<TradeProduct> recommendSimilarProducts(Long productId, int limit) {
        TradeProduct currentProduct = recommendMapper.selectProductById(productId);
        if (currentProduct == null) {
            return Collections.emptyList();
        }

        List<TradeProduct> similarProducts = new ArrayList<>();

        // 1. 同游戏同分类（最高优先级）
        List<TradeProduct> sameGameSameCategory = recommendMapper.selectProductsByGameAndCategory(
                currentProduct.getGameId(), currentProduct.getCategoryId(), 10);
        for (TradeProduct product : sameGameSameCategory) {
            if (!product.getProductId().equals(productId)) {
                similarProducts.add(product);
            }
        }

        // 2. 同游戏同品质
        if (similarProducts.size() < limit) {
            List<TradeProduct> sameGameSameRarity = recommendMapper.selectProductsByGameAndRarity(
                    currentProduct.getGameId(), currentProduct.getRarityId(), 10);
            for (TradeProduct product : sameGameSameRarity) {
                if (!product.getProductId().equals(productId) && !similarProducts.contains(product)) {
                    similarProducts.add(product);
                }
            }
        }

        // 3. 同游戏其他
        if (similarProducts.size() < limit) {
            List<TradeProduct> sameGameOthers = recommendMapper.selectProductsByGame(
                    currentProduct.getGameId(), 20);
            for (TradeProduct product : sameGameOthers) {
                if (!product.getProductId().equals(productId) && !similarProducts.contains(product)) {
                    similarProducts.add(product);
                }
            }
        }

        // 限制返回数量
        return similarProducts.stream()
                .limit(limit)
                .collect(Collectors.toList());
    }

    @Override
    public List<TradeProduct> recommendBoughtTogether(Long gameId, Long excludeProductId, int limit) {
        return recommendMapper.selectHotProductsByGame(gameId, excludeProductId, limit);
    }

    /**
     * 推荐评分内部类
     */
    private static class RecommendScore {
        private TradeProduct product;
        private double score;

        public RecommendScore(TradeProduct product, double score) {
            this.product = product;
            this.score = score;
        }

        public TradeProduct getProduct() {
            return product;
        }

        public double getScore() {
            return score;
        }
    }
}
