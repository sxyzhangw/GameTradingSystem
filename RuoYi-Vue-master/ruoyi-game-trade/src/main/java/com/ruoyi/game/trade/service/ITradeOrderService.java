package com.ruoyi.game.trade.service;

import java.util.List;
import com.ruoyi.game.trade.domain.TradeOrder;

/**
 * 交易订单 Service 接口
 */
public interface ITradeOrderService {

    /**
     * 查询订单列表
     * @param tradeOrder 订单信息
     * @return 订单列表
     */
    public List<TradeOrder> selectTradeOrderList(TradeOrder tradeOrder);

    /**
     * 查询订单详情
     * @param orderId 订单 ID
     * @return 订单信息
     */
    public TradeOrder selectTradeOrderById(Long orderId);

    /**
     * 通过订单编号查询订单
     * @param orderNo 订单编号
     * @return 订单信息
     */
    public TradeOrder selectTradeOrderByOrderNo(String orderNo);

    /**
     * 创建订单
     * @param tradeOrder 订单信息
     * @return 结果
     */
    public int insertTradeOrder(TradeOrder tradeOrder);

    /**
     * 修改订单
     * @param tradeOrder 订单信息
     * @return 结果
     */
    public int updateTradeOrder(TradeOrder tradeOrder);

    /**
     * 更新订单状态
     * @param orderId 订单 ID
     * @param orderStatus 订单状态
     * @return 结果
     */
    public int updateOrderStatus(Long orderId, String orderStatus);

    /**
     * 取消订单
     * @param orderId 订单 ID
     * @param reason 取消原因
     * @return 结果
     */
    public int cancelOrder(Long orderId, String reason);

    /**
     * 确认收货
     * @param orderId 订单 ID
     * @return 结果
     */
    public int confirmReceive(Long orderId);


    /**
     * 删除订单
     * @param orderIds 订单 ID 数组
     * @return 结果
     */
    public int deleteTradeOrderByIds(Long[] orderIds);

    /**
     * 支付订单
     * @param orderId 订单 ID
     * @param paymentMethod 支付方式（wallet/alipay/wechat）
     * @param payPassword 支付密码（钱包支付时必填）
     * @return 结果
     */
    public int payOrder(Long orderId, String paymentMethod, String payPassword);
}


