package com.ruoyi.game.trade.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 商品收藏对象 product_favorite
 */
public class ProductFavorite extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 收藏 ID */
    private Long favoriteId;

    /** 用户 ID */
    private Long userId;

    /** 商品 ID */
    private Long productId;

    /** 用户昵称（关联查询） */
    private String userName;

    /** 商品名称（关联查询） */
    private String productName;

    /** 商品图片（关联查询） */
    private String productImage;

    /** 商品价格（关联查询） */
    private java.math.BigDecimal price;

    public void setFavoriteId(Long favoriteId) {
        this.favoriteId = favoriteId;
    }

    public Long getFavoriteId() {
        return favoriteId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductImage() {
        return productImage;
    }

    public void setProductImage(String productImage) {
        this.productImage = productImage;
    }

    public java.math.BigDecimal getPrice() {
        return price;
    }

    public void setPrice(java.math.BigDecimal price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("favoriteId", getFavoriteId())
                .append("userId", getUserId())
                .append("productId", getProductId())
                .append("createTime", getCreateTime())
                .toString();
    }
}
