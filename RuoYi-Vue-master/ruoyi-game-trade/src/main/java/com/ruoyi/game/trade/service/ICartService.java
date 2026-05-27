package com.ruoyi.game.trade.service;

import java.util.List;
import com.ruoyi.game.trade.domain.Cart;

public interface ICartService
{
    public List<Cart> selectCartList(Cart cart);

    public List<Cart> selectCartListByUserId(Long userId);

    public Cart selectCartById(Long cartId);

    public int addToCart(Cart cart);

    public int updateCart(Cart cart);

    public int deleteCartById(Long cartId);

    public int deleteCartByIds(Long[] cartIds);

    public int updateCartQuantity(Long cartId, Integer quantity);

    public int updateCartChecked(Long cartId, String checked);

    public int updateCartAllChecked(Long userId, String checked);

    public int selectCartCountByUserId(Long userId);

    public int clearCart(Long userId);
}
