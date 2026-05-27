package com.ruoyi.game.trade.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.game.trade.domain.OrderProduct;
import com.ruoyi.game.trade.mapper.OrderProductMapper;
import com.ruoyi.game.trade.service.IOrderProductService;

/**
 * 订单商品 Service 业务层处理
 */
@Service
public class OrderProductServiceImpl implements IOrderProductService {

    @Autowired
    private OrderProductMapper orderProductMapper;

    @Override
    public List<OrderProduct> selectOrderProductList(OrderProduct orderProduct) {
        return orderProductMapper.selectOrderProductList(orderProduct);
    }

    @Override
    public List<OrderProduct> selectOrderProductByOrderId(Long orderId) {
        return orderProductMapper.selectOrderProductByOrderId(orderId);
    }

    @Override
    public int insertOrderProduct(OrderProduct orderProduct) {
        return orderProductMapper.insertOrderProduct(orderProduct);
    }

    @Override
    public int batchInsertOrderProduct(List<OrderProduct> orderProducts) {
        return orderProductMapper.batchInsertOrderProduct(orderProducts);
    }

    @Override
    public int deleteOrderProductById(Long itemId) {
        return orderProductMapper.deleteOrderProductById(itemId);
    }

    @Override
    public int deleteOrderProductByOrderId(Long orderId) {
        return orderProductMapper.deleteOrderProductByOrderId(orderId);
    }
}
