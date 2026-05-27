package com.ruoyi.game.trade.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.game.trade.mapper.CartMapper;
import com.ruoyi.game.trade.domain.Cart;
import com.ruoyi.game.trade.service.ICartService;
import com.ruoyi.common.utils.SecurityUtils;

@Service
public class CartServiceImpl implements ICartService
{
    @Autowired
    private CartMapper cartMapper;

    @Override
    public List<Cart> selectCartList(Cart cart)
    {
        return cartMapper.selectCartList(cart);
    }

    @Override
    public List<Cart> selectCartListByUserId(Long userId)
    {
        return cartMapper.selectCartListByUserId(userId);
    }

    @Override
    public Cart selectCartById(Long cartId)
    {
        return cartMapper.selectCartById(cartId);
    }

    @Override
    public int addToCart(Cart cart)
    {
        cart.setUserId(SecurityUtils.getUserId());

        Cart existingCart = cartMapper.selectCartByUserAndProduct(cart.getUserId(), cart.getProductId());
        if (existingCart != null)
        {
            cart.setCartId(existingCart.getCartId());
            cart.setQuantity(existingCart.getQuantity() + cart.getQuantity());
            cartMapper.updateCart(cart);
            return 1;
        }
        else
        {
            if (cart.getQuantity() == null)
            {
                cart.setQuantity(1);
            }
            if (cart.getChecked() == null)
            {
                cart.setChecked("1");
            }
            return cartMapper.insertCart(cart);
        }
    }



    @Override
    public int updateCart(Cart cart)
    {
        return cartMapper.updateCart(cart);
    }

    @Override
    public int deleteCartById(Long cartId)
    {
        return cartMapper.deleteCartById(cartId);
    }

    @Override
    public int deleteCartByIds(Long[] cartIds)
    {
        return cartMapper.deleteCartByIds(cartIds);
    }

    @Override
    public int updateCartQuantity(Long cartId, Integer quantity)
    {
        Cart cart = new Cart();
        cart.setCartId(cartId);
        cart.setQuantity(quantity);
        return cartMapper.updateCartQuantity(cart);
    }

    @Override
    public int updateCartChecked(Long cartId, String checked)
    {
        Cart cart = new Cart();
        cart.setCartId(cartId);
        cart.setChecked(checked);
        return cartMapper.updateCartChecked(cart);
    }

    @Override
    public int updateCartAllChecked(Long userId, String checked)
    {
        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setChecked(checked);
        return cartMapper.updateCartAllChecked(cart);
    }

    @Override
    public int selectCartCountByUserId(Long userId)
    {
        return cartMapper.selectCartCountByUserId(userId);
    }

    @Override
    public int clearCart(Long userId)
    {
        return cartMapper.deleteCartByUserId(userId);
    }
}
