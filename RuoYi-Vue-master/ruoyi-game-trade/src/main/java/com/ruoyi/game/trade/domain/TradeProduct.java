package com.ruoyi.game.trade.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 交易商品对象 trade_product
 */
public class TradeProduct extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 商品 ID */
    private Long productId;

    /** 卖家 ID */
    private Long sellerId;

    /** 游戏 ID */
    private Long gameId;

    /** 分类 ID */
    private Long categoryId;

    /** 品质 ID */
    private Long rarityId;

    /** 商品名称 */
    private String productName;

    /** 商品描述 */
    private String productDescription;

    /** 商品图片（JSON 数组） */
    private String productImages;

    /** 价格（三角券） */
    private BigDecimal price;

    /** 市场价 */
    private BigDecimal marketPrice;

    /** 库存数量 */
    private Integer stockQuantity;

    /** 销量 */
    private Integer salesCount;

    /** 浏览次数 */
    private Integer viewCount;

    /** 收藏次数 */
    private Integer favoriteCount;

    /** 发货方式（1 自动发货 2 手动发货） */
    private String deliveryType;

    /** 自动发货数据（加密） */
    private String autoDeliveryData;

    /** 商品状态（0 出售中 1 已售罄 2 已下架） */
    private String productStatus;

    /** 审核状态（0 待审核 1 已通过 2 已拒绝） */
    private String auditStatus;

    /** 是否推荐（0 否 1 是） */
    private String isRecommend;

    /** 是否热门（0 否 1 是） */
    private String isHot;

    /** 卖家昵称（关联查询字段） */
    private String sellerNickname;

    /** 游戏名称（关联查询字段） */
    private String gameName;

    /** 分类名称（关联查询字段） */
    private String categoryName;

    /** 品质名称（关联查询字段） */
    private String rarityName;

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setSellerId(Long sellerId) {
        this.sellerId = sellerId;
    }

    public Long getSellerId() {
        return sellerId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setRarityId(Long rarityId) {
        this.rarityId = rarityId;
    }

    public Long getRarityId() {
        return rarityId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductImages(String productImages) {
        this.productImages = productImages;
    }

    public String getProductImages() {
        return productImages;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setMarketPrice(BigDecimal marketPrice) {
        this.marketPrice = marketPrice;
    }

    public BigDecimal getMarketPrice() {
        return marketPrice;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setSalesCount(Integer salesCount) {
        this.salesCount = salesCount;
    }

    public Integer getSalesCount() {
        return salesCount;
    }

    public void setViewCount(Integer viewCount) {
        this.viewCount = viewCount;
    }

    public Integer getViewCount() {
        return viewCount;
    }

    public void setFavoriteCount(Integer favoriteCount) {
        this.favoriteCount = favoriteCount;
    }

    public Integer getFavoriteCount() {
        return favoriteCount;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setAutoDeliveryData(String autoDeliveryData) {
        this.autoDeliveryData = autoDeliveryData;
    }

    public String getAutoDeliveryData() {
        return autoDeliveryData;
    }

    public void setProductStatus(String productStatus) {
        this.productStatus = productStatus;
    }

    public String getProductStatus() {
        return productStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setIsRecommend(String isRecommend) {
        this.isRecommend = isRecommend;
    }

    public String getIsRecommend() {
        return isRecommend;
    }

    public void setIsHot(String isHot) {
        this.isHot = isHot;
    }

    public String getIsHot() {
        return isHot;
    }

    public String getSellerNickname() {
        return sellerNickname;
    }

    public void setSellerNickname(String sellerNickname) {
        this.sellerNickname = sellerNickname;
    }

    public String getGameName() {
        return gameName;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getRarityName() {
        return rarityName;
    }

    public void setRarityName(String rarityName) {
        this.rarityName = rarityName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("productId", getProductId())
                .append("sellerId", getSellerId())
                .append("gameId", getGameId())
                .append("categoryId", getCategoryId())
                .append("rarityId", getRarityId())
                .append("productName", getProductName())
                .append("productDescription", getProductDescription())
                .append("productImages", getProductImages())
                .append("price", getPrice())
                .append("marketPrice", getMarketPrice())
                .append("stockQuantity", getStockQuantity())
                .append("salesCount", getSalesCount())
                .append("viewCount", getViewCount())
                .append("favoriteCount", getFavoriteCount())
                .append("deliveryType", getDeliveryType())
                .append("autoDeliveryData", getAutoDeliveryData())
                .append("productStatus", getProductStatus())
                .append("auditStatus", getAuditStatus())
                .append("isRecommend", getIsRecommend())
                .append("isHot", getIsHot())
                .append("createTime", getCreateTime())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
