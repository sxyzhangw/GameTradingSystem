package com.ruoyi.game.trade.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.game.trade.domain.TradeOrder;

/**
 * 交易订单 Mapper 接口
 */
public interface TradeOrderMapper {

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
     * 新增订单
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
     * 删除订单
     * @param orderId 订单 ID
     * @return 结果
     */
    public int deleteTradeOrderById(Long orderId);

    /**
     * 批量删除订单
     * @param orderIds 订单 ID 数组
     * @return 结果
     */
    public int deleteTradeOrderByIds(Long[] orderIds);

    /**
     * 更新订单状态
     * @param orderId 订单 ID
     * @param orderStatus 订单状态
     * @return 结果
     */
    public int updateOrderStatus(@Param("orderId") Long orderId, @Param("orderStatus") String orderStatus);
}
