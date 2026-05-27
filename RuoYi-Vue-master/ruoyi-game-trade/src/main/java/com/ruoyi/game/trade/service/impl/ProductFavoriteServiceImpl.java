package com.ruoyi.game.trade.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.game.trade.domain.ProductFavorite;
import com.ruoyi.game.trade.mapper.ProductFavoriteMapper;
import com.ruoyi.game.trade.service.IProductFavoriteService;

/**
 * 商品收藏 Service 业务层处理
 */
@Service
public class ProductFavoriteServiceImpl implements IProductFavoriteService {

    @Autowired
    private ProductFavoriteMapper productFavoriteMapper;

    /**
     * 查询收藏列表
     *
     * @param productFavorite 收藏信息
     * @return 收藏列表
     */
    @Override
    public List<ProductFavorite> selectProductFavoriteList(ProductFavorite productFavorite) {
        return productFavoriteMapper.selectProductFavoriteList(productFavorite);
    }

    /**
     * 查询收藏详情
     *
     * @param favoriteId 收藏 ID
     * @return 收藏信息
     */
    @Override
    public ProductFavorite selectProductFavoriteById(Long favoriteId) {
        return productFavoriteMapper.selectProductFavoriteById(favoriteId);
    }

    /**
     * 检查是否已收藏
     *
     * @param userId 用户 ID
     * @param productId 商品 ID
     * @return true-已收藏 false-未收藏
     */
    @Override
    public boolean checkProductFavorite(Long userId, Long productId) {
        ProductFavorite favorite = productFavoriteMapper.checkProductFavorite(userId, productId);
        return favorite != null;
    }

    /**
     * 新增收藏
     *
     * @param productFavorite 收藏信息
     * @return 结果
     */
    @Override
    public int insertProductFavorite(ProductFavorite productFavorite) {
        return productFavoriteMapper.insertProductFavorite(productFavorite);
    }

    /**
     * 删除收藏
     *
     * @param favoriteId 收藏 ID
     * @return 结果
     */
    @Override
    public int deleteProductFavoriteById(Long favoriteId) {
        return productFavoriteMapper.deleteProductFavoriteById(favoriteId);
    }

    /**
     * 批量删除收藏
     *
     * @param favoriteIds 收藏 ID 数组
     * @return 结果
     */
    @Override
    public int deleteProductFavoriteByIds(Long[] favoriteIds) {
        return productFavoriteMapper.deleteProductFavoriteByIds(favoriteIds);
    }

    /**
     * 统计商品收藏数量
     *
     * @param productId 商品 ID
     * @return 收藏数量
     */
    @Override
    public int countProductFavorite(Long productId) {
        return productFavoriteMapper.countProductFavorite(productId);
    }

    /**
     * 取消收藏
     *
     * @param userId 用户 ID
     * @param productId 商品 ID
     * @return 结果
     */
    @Override
    public int cancelFavorite(Long userId, Long productId) {
        ProductFavorite favorite = productFavoriteMapper.checkProductFavorite(userId, productId);
        if (favorite != null) {
            return productFavoriteMapper.deleteProductFavoriteById(favorite.getFavoriteId());
        }
        return 0;
    }
}
