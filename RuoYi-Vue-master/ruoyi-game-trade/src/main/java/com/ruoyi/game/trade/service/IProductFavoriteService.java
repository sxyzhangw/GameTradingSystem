package com.ruoyi.game.trade.service;

import java.util.List;
import com.ruoyi.game.trade.domain.ProductFavorite;

/**
 * 商品收藏 Service 接口
 */
public interface IProductFavoriteService {

    /**
     * 查询收藏列表
     * @param productFavorite 收藏信息
     * @return 收藏列表
     */
    public List<ProductFavorite> selectProductFavoriteList(ProductFavorite productFavorite);

    /**
     * 查询收藏详情
     * @param favoriteId 收藏 ID
     * @return 收藏信息
     */
    public ProductFavorite selectProductFavoriteById(Long favoriteId);

    /**
     * 检查是否已收藏
     * @param userId 用户 ID
     * @param productId 商品 ID
     * @return true-已收藏 false-未收藏
     */
    public boolean checkProductFavorite(Long userId, Long productId);

    /**
     * 新增收藏
     * @param productFavorite 收藏信息
     * @return 结果
     */
    public int insertProductFavorite(ProductFavorite productFavorite);

    /**
     * 删除收藏
     * @param favoriteId 收藏 ID
     * @return 结果
     */
    public int deleteProductFavoriteById(Long favoriteId);

    /**
     * 批量删除收藏
     * @param favoriteIds 收藏 ID 数组
     * @return 结果
     */
    public int deleteProductFavoriteByIds(Long[] favoriteIds);

    /**
     * 统计商品收藏数量
     * @param productId 商品 ID
     * @return 收藏数量
     */
    public int countProductFavorite(Long productId);

    /**
     * 取消收藏
     * @param userId 用户 ID
     * @param productId 商品 ID
     * @return 结果
     */
    public int cancelFavorite(Long userId, Long productId);
}
