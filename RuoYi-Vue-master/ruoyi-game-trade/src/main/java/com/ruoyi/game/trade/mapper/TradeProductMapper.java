package com.ruoyi.game.trade.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.game.trade.domain.TradeProduct;

/**
 * 交易商品 Mapper 接口
 */
public interface TradeProductMapper {

    /**
     * 查询商品列表
     * @param tradeProduct 商品信息
     * @return 商品列表
     */
    public List<TradeProduct> selectTradeProductList(TradeProduct tradeProduct);

    /**
     * 查询商品详情
     * @param productId 商品 ID
     * @return 商品信息
     */
    public TradeProduct selectTradeProductById(Long productId);

    /**
     * 新增商品
     * @param tradeProduct 商品信息
     * @return 结果
     */
    public int insertTradeProduct(TradeProduct tradeProduct);

    /**
     * 修改商品
     * @param tradeProduct 商品信息
     * @return 结果
     */
    public int updateTradeProduct(TradeProduct tradeProduct);

    /**
     * 删除商品
     * @param productId 商品 ID
     * @return 结果
     */
    public int deleteTradeProductById(Long productId);

    /**
     * 批量删除商品
     * @param productIds 商品 ID 数组
     * @return 结果
     */
    public int deleteTradeProductByIds(Long[] productIds);

    /**
     * 更新商品销量
     * @param productId 商品 ID
     * @param salesCount 销量数量
     * @return 结果
     */
    public int updateSalesCount(@Param("productId") Long productId, @Param("salesCount") Integer salesCount);

    /**
     * 更新浏览次数
     * @param productId 商品 ID
     * @param viewCount 浏览次数
     * @return 结果
     */
    public int updateViewCount(@Param("productId") Long productId, @Param("viewCount") Integer viewCount);

    /**
     * 更新收藏次数
     * @param productId 商品 ID
     * @param favoriteCount 收藏次数
     * @return 结果
     */
    public int updateFavoriteCount(@Param("productId") Long productId, @Param("favoriteCount") Integer favoriteCount);
}
