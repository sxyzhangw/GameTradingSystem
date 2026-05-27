package com.ruoyi.game.trade.service;

import java.util.List;
import com.ruoyi.game.trade.domain.TradeProduct;

/**
 * 交易商品 Service 接口
 */
public interface ITradeProductService {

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
     * 发布商品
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
     * 上架/下架商品
     * @param tradeProduct 商品信息
     * @return 结果
     */
    public int updateProductStatus(TradeProduct tradeProduct);

    /**
     * 删除商品
     * @param productIds 商品 ID 数组
     * @return 结果
     */
    public int deleteTradeProductByIds(Long[] productIds);

    /**
     * 批量删除商品
     * @param productId 商品 ID
     * @return 结果
     */
    public int deleteTradeProductById(Long productId);

    /**
     * 更新浏览次数
     * @param productId 商品 ID
     * @return 结果
     */
    public int updateViewCount(Long productId);

    /**
     * 收藏商品
     * @param productId 商品 ID
     * @return 结果
     */
    public int updateFavoriteCount(Long productId);

    /**
     * 审核商品
     * @param productId 商品 ID
     * @param auditStatus 审核状态（1 已通过 2 已拒绝）
     * @return 结果
     */
    public int auditProduct(Long productId, String auditStatus);
}
