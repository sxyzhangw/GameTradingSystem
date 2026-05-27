package com.ruoyi.game.trade.controller;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.game.trade.domain.ProductFavorite;
import com.ruoyi.game.trade.service.IProductFavoriteService;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 商品收藏 Controller
 */
@RestController
@RequestMapping("/product/favorite")
public class ProductFavoriteController extends BaseController {

    @Autowired
    private IProductFavoriteService productFavoriteService;

    @PreAuthorize("@ss.hasPermi('product:favorite:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductFavorite productFavorite) {
        startPage();
        List<ProductFavorite> list = productFavoriteService.selectProductFavoriteList(productFavorite);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('product:favorite:add')")
    @Log(title = "商品收藏", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductFavorite productFavorite) {
        productFavorite.setUserId(SecurityUtils.getUserId());
        productFavoriteService.insertProductFavorite(productFavorite);
        return success(productFavorite.getFavoriteId());
    }

    @PreAuthorize("@ss.hasPermi('product:favorite:remove')")
    @Log(title = "商品收藏", businessType = BusinessType.DELETE)
    @DeleteMapping("/{favoriteIds}")
    public AjaxResult remove(@PathVariable Long[] favoriteIds) {
        return toAjax(productFavoriteService.deleteProductFavoriteByIds(favoriteIds));
    }
}
