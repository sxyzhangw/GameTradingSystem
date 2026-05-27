package com.ruoyi.game.trade.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 交易商品保存 DTO
 */
public class TradeProductSaveDTO {

    /** 商品 ID（更新时使用） */
    private Long productId;

    /** 游戏 ID */
    @NotNull(message = "游戏不能为空")
    private Long gameId;

    /** 分类 ID */
    @NotNull(message = "分类不能为空")
    private Long categoryId;

    /** 品质 ID */
    @NotNull(message = "品质不能为空")
    private Long rarityId;

    /** 商品名称 */
    @NotBlank(message = "商品名称不能为空")
    private String productName;

    /** 商品描述 */
    private String productDescription;

    /** 商品图片（JSON 数组） */
    private String productImages;

    /** 价格（三角券） */
    @NotNull(message = "价格不能为空")
    @DecimalMin(value = "0.01", message = "价格必须大于 0")
    private BigDecimal price;

    /** 市场价 */
    private BigDecimal marketPrice;

    /** 库存数量 */
    @NotNull(message = "库存不能为空")
    @Min(value = 1, message = "库存至少为 1")
    private Integer stockQuantity;

    /** 发货方式（1 自动发货 2 手动发货） */
    @NotBlank(message = "发货方式不能为空")
    private String deliveryType;

    /** 自动发货数据（加密） */
    private String autoDeliveryData;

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

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getProductImages() {
        return productImages;
    }

    public void setProductImages(String productImages) {
        this.productImages = productImages;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getMarketPrice() {
        return marketPrice;
    }

    public void setMarketPrice(BigDecimal marketPrice) {
        this.marketPrice = marketPrice;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }

    public String getAutoDeliveryData() {
        return autoDeliveryData;
    }

    public void setAutoDeliveryData(String autoDeliveryData) {
        this.autoDeliveryData = autoDeliveryData;
    }
}
