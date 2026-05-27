package com.ruoyi.game.trade.domain;

import java.math.BigDecimal;
import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 游戏信息对象 game_info
 */
public class GameInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 游戏 ID */
    private Long gameId;

    /** 游戏名称 */
    private String gameName;

    /** 游戏图标 URL */
    private String gameIcon;

    /** 游戏描述 */
    private String gameDescription;

    /** 货币单位名称（如：三角券、点券、金币等） */
    private String currencyUnit;

    /** 充值汇率（1 元 = 多少游戏货币） */
    private BigDecimal exchangeRate;

    /** 商品分类列表（JSON 格式） */
    private String productCategories;

    /** 商品品质列表（JSON 格式） */
    private String productRarities;

    /** 排序 */
    private Integer sortOrder;

    /** 状态（0 正常 1 停用） */
    private String status;

    /** 分类列表 */
    private List<SkinCategory> categories;

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public String getGameName() {
        return gameName;
    }

    public void setGameIcon(String gameIcon) {
        this.gameIcon = gameIcon;
    }

    public String getGameIcon() {
        return gameIcon;
    }

    public void setGameDescription(String gameDescription) {
        this.gameDescription = gameDescription;
    }

    public String getGameDescription() {
        return gameDescription;
    }

    public void setCurrencyUnit(String currencyUnit) {
        this.currencyUnit = currencyUnit;
    }

    public String getCurrencyUnit() {
        return currencyUnit;
    }

    public void setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public void setProductCategories(String productCategories) {
        this.productCategories = productCategories;
    }

    public String getProductCategories() {
        return productCategories;
    }

    public void setProductRarities(String productRarities) {
        this.productRarities = productRarities;
    }

    public String getProductRarities() {
        return productRarities;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public List<SkinCategory> getCategories() {
        return categories;
    }

    public void setCategories(List<SkinCategory> categories) {
        this.categories = categories;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("gameId", getGameId())
                .append("gameName", getGameName())
                .append("gameIcon", getGameIcon())
                .append("gameDescription", getGameDescription())
                .append("currencyUnit", getCurrencyUnit())
                .append("exchangeRate", getExchangeRate())
                .append("productCategories", getProductCategories())
                .append("productRarities", getProductRarities())
                .append("sortOrder", getSortOrder())
                .append("status", getStatus())
                .toString();
    }
}
