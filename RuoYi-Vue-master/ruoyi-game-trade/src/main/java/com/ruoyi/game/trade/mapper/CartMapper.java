package com.ruoyi.game.trade.mapper;

import java.util.List;
import com.ruoyi.game.trade.domain.Cart;

public interface CartMapper
{
    public List<Cart> selectCartList(Cart cart);

    public List<Cart> selectCartListByUserId(Long userId);

    public Cart selectCartById(Long cartId);

    public Cart selectCartByUserAndProduct(Long userId, Long productId);

    public int insertCart(Cart cart);

    public int updateCart(Cart cart);

    public int deleteCartById(Long cartId);

    public int deleteCartByIds(Long[] cartIds);

    public int deleteCartByUserId(Long userId);

    public int updateCartQuantity(Cart cart);

    public int updateCartChecked(Cart cart);

    public int updateCartAllChecked(Cart cart);

    public int selectCartCountByUserId(Long userId);
}
