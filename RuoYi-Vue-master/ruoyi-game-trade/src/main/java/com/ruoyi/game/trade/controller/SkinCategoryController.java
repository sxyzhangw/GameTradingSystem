package com.ruoyi.game.trade.controller;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.game.trade.domain.SkinCategory;
import com.ruoyi.game.trade.service.ISkinCategoryService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 皮肤分类 Controller
 */
@RestController
@RequestMapping("/skin/category")
public class SkinCategoryController extends BaseController {

    @Autowired
    private ISkinCategoryService skinCategoryService;

    /**
     * 查询皮肤分类列表
     */
    @PreAuthorize("@ss.hasPermi('skin:category:list')")
    @GetMapping("/list")
    public TableDataInfo list(SkinCategory skinCategory) {
        startPage();
        List<SkinCategory> list = skinCategoryService.selectSkinCategoryList(skinCategory);
        return getDataTable(list);
    }

    /**
     * 查询皮肤分类详情
     */
    @PreAuthorize("@ss.hasPermi('skin:category:query')")
    @GetMapping(value = "/{categoryId}")
    public AjaxResult getInfo(@PathVariable("categoryId") Long categoryId) {
        return success(skinCategoryService.selectSkinCategoryById(categoryId));
    }

    /**
     * 新增皮肤分类
     */
    @PreAuthorize("@ss.hasPermi('skin:category:add')")
    @Log(title = "皮肤分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SkinCategory skinCategory) {
        return toAjax(skinCategoryService.insertSkinCategory(skinCategory));
    }

    /**
     * 修改皮肤分类
     */
    @PreAuthorize("@ss.hasPermi('skin:category:edit')")
    @Log(title = "皮肤分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SkinCategory skinCategory) {
        return toAjax(skinCategoryService.updateSkinCategory(skinCategory));
    }

    /**
     * 删除皮肤分类
     */
    @PreAuthorize("@ss.hasPermi('skin:category:remove')")
    @Log(title = "皮肤分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{categoryIds}")
    public AjaxResult remove(@PathVariable Long[] categoryIds) {
        return toAjax(skinCategoryService.deleteSkinCategoryByIds(categoryIds));
    }
}
