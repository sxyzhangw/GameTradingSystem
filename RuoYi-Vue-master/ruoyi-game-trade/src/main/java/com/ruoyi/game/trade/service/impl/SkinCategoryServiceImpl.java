package com.ruoyi.game.trade.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.game.trade.domain.SkinCategory;
import com.ruoyi.game.trade.mapper.SkinCategoryMapper;
import com.ruoyi.game.trade.service.ISkinCategoryService;

/**
 * 皮肤分类 Service 业务层处理
 */
@Service
public class SkinCategoryServiceImpl implements ISkinCategoryService {

    @Autowired
    private SkinCategoryMapper skinCategoryMapper;

    /**
     * 查询皮肤分类列表
     *
     * @param skinCategory 皮肤分类信息
     * @return 皮肤分类列表
     */
    @Override
    public List<SkinCategory> selectSkinCategoryList(SkinCategory skinCategory) {
        return skinCategoryMapper.selectSkinCategoryList(skinCategory);
    }

    /**
     * 查询皮肤分类详情
     *
     * @param categoryId 分类 ID
     * @return 皮肤分类信息
     */
    @Override
    public SkinCategory selectSkinCategoryById(Long categoryId) {
        return skinCategoryMapper.selectSkinCategoryById(categoryId);
    }

    /**
     * 查询分类树
     *
     * @param gameId 游戏 ID
     * @return 分类树
     */
    @Override
    public List<SkinCategory> selectCategoryTreeByGameId(Long gameId) {
        return skinCategoryMapper.selectCategoryTreeByGameId(gameId);
    }

    /**
     * 新增皮肤分类
     *
     * @param skinCategory 皮肤分类信息
     * @return 结果
     */
    @Override
    public int insertSkinCategory(SkinCategory skinCategory) {
        return skinCategoryMapper.insertSkinCategory(skinCategory);
    }

    /**
     * 修改皮肤分类
     *
     * @param skinCategory 皮肤分类信息
     * @return 结果
     */
    @Override
    public int updateSkinCategory(SkinCategory skinCategory) {
        return skinCategoryMapper.updateSkinCategory(skinCategory);
    }

    /**
     * 删除皮肤分类
     *
     * @param categoryId 分类 ID
     * @return 结果
     */
    @Override
    public int deleteSkinCategoryById(Long categoryId) {
        return skinCategoryMapper.deleteSkinCategoryById(categoryId);
    }

    /**
     * 批量删除皮肤分类
     *
     * @param categoryIds 分类 ID 数组
     * @return 结果
     */
    @Override
    public int deleteSkinCategoryByIds(Long[] categoryIds) {
        return skinCategoryMapper.deleteSkinCategoryByIds(categoryIds);
    }
}
