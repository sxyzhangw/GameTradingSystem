package com.ruoyi.game.trade.controller;

import java.util.List;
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
import com.ruoyi.game.trade.domain.Cart;
import com.ruoyi.game.trade.service.ICartService;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.core.page.TableDataInfo;

@RestController
@RequestMapping("/cart")
public class CartController extends BaseController
{
    @Autowired
    private ICartService cartService;

    @GetMapping("/list")
    public TableDataInfo list(Cart cart)
    {
        startPage();
        List<Cart> list = cartService.selectCartListByUserId(SecurityUtils.getUserId());
        return getDataTable(list);
    }

    @GetMapping(value = "/{cartId}")
    public AjaxResult getInfo(@PathVariable("cartId") Long cartId)
    {
        return success(cartService.selectCartById(cartId));
    }

    @Log(title = "购物车", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Cart cart)
    {
        cartService.addToCart(cart);
        return AjaxResult.success(cart.getCartId());
    }

    @Log(title = "购物车", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Cart cart)
    {
        return toAjax(cartService.updateCart(cart));
    }

    @Log(title = "购物车", businessType = BusinessType.DELETE)
    @DeleteMapping("/{cartIds}")
    public AjaxResult remove(@PathVariable Long[] cartIds)
    {
        return toAjax(cartService.deleteCartByIds(cartIds));
    }

    @Log(title = "购物车", businessType = BusinessType.UPDATE)
    @PutMapping("/quantity")
    public AjaxResult updateQuantity(@RequestBody Cart cart)
    {
        return toAjax(cartService.updateCartQuantity(cart.getCartId(), cart.getQuantity()));
    }

    @Log(title = "购物车", businessType = BusinessType.UPDATE)
    @PutMapping("/checked")
    public AjaxResult updateChecked(@RequestBody Cart cart)
    {
        return toAjax(cartService.updateCartChecked(cart.getCartId(), cart.getChecked()));
    }

    @Log(title = "购物车", businessType = BusinessType.UPDATE)
    @PutMapping("/checkAll")
    public AjaxResult checkAll(@RequestBody Cart cart)
    {
        return toAjax(cartService.updateCartAllChecked(SecurityUtils.getUserId(), cart.getChecked()));
    }

    @GetMapping("/count")
    public AjaxResult count()
    {
        return success(cartService.selectCartCountByUserId(SecurityUtils.getUserId()));
    }

    @Log(title = "购物车", businessType = BusinessType.DELETE)
    @DeleteMapping("/clear")
    public AjaxResult clear()
    {
        return toAjax(cartService.clearCart(SecurityUtils.getUserId()));
    }
}
