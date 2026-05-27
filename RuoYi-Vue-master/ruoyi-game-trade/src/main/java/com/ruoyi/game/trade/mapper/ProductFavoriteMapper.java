package com.ruoyi.game.trade.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.game.trade.domain.ProductFavorite;

/**
 * 商品收藏 Mapper 接口
 */
public interface ProductFavoriteMapper {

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
     * @return 收藏信息
     */
    public ProductFavorite checkProductFavorite(@Param("userId") Long userId, @Param("productId") Long productId);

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
     * 统计收藏数量
     * @param productId 商品 ID
     * @return 收藏数量
     */
    public int countProductFavorite(@Param("productId") Long productId);
}
