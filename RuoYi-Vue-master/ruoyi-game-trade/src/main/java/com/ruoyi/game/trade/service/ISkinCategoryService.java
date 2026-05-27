package com.ruoyi.game.trade.service;

import java.util.List;
import com.ruoyi.game.trade.domain.SkinCategory;

/**
 * 皮肤分类 Service 接口
 */
public interface ISkinCategoryService {

    /**
     * 查询皮肤分类列表
     * @param skinCategory 皮肤分类信息
     * @return 皮肤分类列表
     */
    public List<SkinCategory> selectSkinCategoryList(SkinCategory skinCategory);

    /**
     * 查询皮肤分类详情
     * @param categoryId 分类 ID
     * @return 皮肤分类信息
     */
    public SkinCategory selectSkinCategoryById(Long categoryId);

    /**
     * 查询分类树
     * @param gameId 游戏 ID
     * @return 分类树
     */
    public List<SkinCategory> selectCategoryTreeByGameId(Long gameId);

    /**
     * 新增皮肤分类
     * @param skinCategory 皮肤分类信息
     * @return 结果
     */
    public int insertSkinCategory(SkinCategory skinCategory);

    /**
     * 修改皮肤分类
     * @param skinCategory 皮肤分类信息
     * @return 结果
     */
    public int updateSkinCategory(SkinCategory skinCategory);

    /**
     * 删除皮肤分类
     * @param categoryId 分类 ID
     * @return 结果
     */
    public int deleteSkinCategoryById(Long categoryId);

    /**
     * 批量删除皮肤分类
     * @param categoryIds 分类 ID 数组
     * @return 结果
     */
    public int deleteSkinCategoryByIds(Long[] categoryIds);
}
