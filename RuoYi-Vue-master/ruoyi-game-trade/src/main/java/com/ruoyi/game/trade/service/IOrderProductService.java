package com.ruoyi.game.trade.service;

import java.util.List;
import com.ruoyi.game.trade.domain.OrderProduct;

/**
 * 订单商品 Service 接口
 */
public interface IOrderProductService {

    /**
     * 查询订单商品列表
     * @param orderProduct 订单商品信息
     * @return 订单商品列表
     */
    public List<OrderProduct> selectOrderProductList(OrderProduct orderProduct);

    /**
     * 根据订单ID查询订单商品
     * @param orderId 订单ID
     * @return 订单商品列表
     */
    public List<OrderProduct> selectOrderProductByOrderId(Long orderId);

    /**
     * 新增订单商品
     * @param orderProduct 订单商品信息
     * @return 结果
     */
    public int insertOrderProduct(OrderProduct orderProduct);

    /**
     * 批量新增订单商品
     * @param orderProducts 订单商品列表
     * @return 结果
     */
    public int batchInsertOrderProduct(List<OrderProduct> orderProducts);

    /**
     * 删除订单商品
     * @param itemId 订单商品ID
     * @return 结果
     */
    public int deleteOrderProductById(Long itemId);

    /**
     * 根据订单ID删除订单商品
     * @param orderId 订单ID
     * @return 结果
     */
    public int deleteOrderProductByOrderId(Long orderId);
}
