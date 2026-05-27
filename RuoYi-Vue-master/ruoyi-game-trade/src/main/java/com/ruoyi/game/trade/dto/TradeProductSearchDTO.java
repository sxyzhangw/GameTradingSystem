package com.ruoyi.game.trade.dto;

import java.math.BigDecimal;

/**
 * 交易商品搜索 DTO
 */
public class TradeProductSearchDTO {

    /** 商品 ID */
    private Long productId;

    /** 游戏 ID */
    private Long gameId;

    /** 分类 ID */
    private Long categoryId;

    /** 品质 ID */
    private Long rarityId;

    /** 商品名称（模糊查询） */
    private String productName;

    /** 卖家 ID */
    private Long sellerId;

    /** 价格范围 - 最小值 */
    private BigDecimal minPrice;

    /** 价格范围 - 最大值 */
    private BigDecimal maxPrice;

    /** 商品状态（0 出售中 1 已售罄 2 已下架） */
    private String productStatus;

    /** 审核状态（0 待审核 1 已通过 2 已拒绝） */
    private String auditStatus;

    /** 是否推荐（0 否 1 是） */
    private String isRecommend;

    /** 是否热门（0 否 1 是） */
    private String isHot;

    /** 发货方式（1 自动发货 2 手动发货） */
    private String deliveryType;

    /** 排序字段（price/salesCount/viewCount/createTime） */
    private String sortField;

    /** 排序方式（asc/desc） */
    private String sortOrder;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getRarityId() {
        return rarityId;
    }

    public void setRarityId(Long rarityId) {
        this.rarityId = rarityId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getSellerId() {
        return sellerId;
    }

    public void setSellerId(Long sellerId) {
        this.sellerId = sellerId;
    }

    public BigDecimal getMinPrice() {
        return minPrice;
    }

    public void setMinPrice(BigDecimal minPrice) {
        this.minPrice = minPrice;
    }

    public BigDecimal getMaxPrice() {
        return maxPrice;
    }

    public void setMaxPrice(BigDecimal maxPrice) {
        this.maxPrice = maxPrice;
    }

    public String getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(String productStatus) {
        this.productStatus = productStatus;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getIsRecommend() {
        return isRecommend;
    }

    public void setIsRecommend(String isRecommend) {
        this.isRecommend = isRecommend;
    }

    public String getIsHot() {
        return isHot;
    }

    public void setIsHot(String isHot) {
        this.isHot = isHot;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }

    public String getSortField() {
        return sortField;
    }

    public void setSortField(String sortField) {
        this.sortField = sortField;
    }

    public String getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
    }
}
