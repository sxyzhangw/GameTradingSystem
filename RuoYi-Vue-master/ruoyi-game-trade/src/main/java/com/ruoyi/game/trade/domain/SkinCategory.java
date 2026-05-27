package com.ruoyi.game.trade.domain;

import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 皮肤分类对象 skin_category
 */
public class SkinCategory extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 分类 ID */
    private Long categoryId;

    /** 游戏 ID */
    private Long gameId;

    /** 父分类 ID */
    private Long parentId;

    /** 分类名称 */
    private String categoryName;

    /** 分类图标 */
    private String categoryIcon;

    /** 排序 */
    private Integer sortOrder;

    /** 状态 */
    private String status;

    /** 子分类 */
    private List<SkinCategory> children;

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryIcon(String categoryIcon) {
        this.categoryIcon = categoryIcon;
    }

    public String getCategoryIcon() {
        return categoryIcon;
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

    public List<SkinCategory> getChildren() {
        return children;
    }

    public void setChildren(List<SkinCategory> children) {
        this.children = children;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("categoryId", getCategoryId())
                .append("gameId", getGameId())
                .append("parentId", getParentId())
                .append("categoryName", getCategoryName())
                .append("categoryIcon", getCategoryIcon())
                .append("sortOrder", getSortOrder())
                .append("status", getStatus())
                .toString();
    }
}
