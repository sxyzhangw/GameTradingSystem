package com.ruoyi.game.trade.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.game.trade.domain.TradeOrder;
import com.ruoyi.game.trade.domain.OrderProduct;
import com.ruoyi.game.trade.domain.TradeProduct;
import com.ruoyi.game.trade.domain.GameInfo;
import com.ruoyi.game.trade.enums.OrderStatus;
import com.ruoyi.game.trade.mapper.TradeOrderMapper;
import com.ruoyi.game.trade.mapper.OrderProductMapper;
import com.ruoyi.game.trade.mapper.TradeProductMapper;
import com.ruoyi.game.trade.mapper.GameInfoMapper;
import com.ruoyi.game.trade.service.ITradeOrderService;
import com.ruoyi.game.trade.service.IUserWalletService;

@Service
public class TradeOrderServiceImpl implements ITradeOrderService {

    @Autowired
    private TradeOrderMapper tradeOrderMapper;

    @Autowired
    private OrderProductMapper orderProductMapper;

    @Autowired
    private IUserWalletService userWalletService;

    @Autowired
    private TradeProductMapper tradeProductMapper;

    @Autowired
    private GameInfoMapper gameInfoMapper;

    @Override
    public TradeOrder selectTradeOrderById(Long orderId) {
        TradeOrder order = tradeOrderMapper.selectTradeOrderById(orderId);
        if (order != null) {
            List<OrderProduct> products = orderProductMapper.selectOrderProductByOrderId(orderId);
            order.setOrderProducts(products);
        }
        return order;
    }

    @Override
    public TradeOrder selectTradeOrderByOrderNo(String orderNo) {
        return tradeOrderMapper.selectTradeOrderByOrderNo(orderNo);
    }

    @Override
    public List<TradeOrder> selectTradeOrderList(TradeOrder tradeOrder) {
        return tradeOrderMapper.selectTradeOrderList(tradeOrder);
    }

    @Override
    @Transactional
    public int insertTradeOrder(TradeOrder tradeOrder) {
        // 1. 生成订单编号
        tradeOrder.setOrderNo(generateOrderNo());

        // 2. 设置订单状态
        tradeOrder.setOrderStatus(OrderStatus.PENDING_PAYMENT.getCode());
        tradeOrder.setCreateTime(new Date());

        // 3. 自动计算金额（前端只传了商品列表，后端需计算总额，并进行汇率折算）
        if (tradeOrder.getOrderProducts() != null && !tradeOrder.getOrderProducts().isEmpty()) {
            BigDecimal totalAmount = BigDecimal.ZERO;

            for (OrderProduct op : tradeOrder.getOrderProducts()) {
                // 查询商品详情获取价格和卖家信息
                TradeProduct product = tradeProductMapper.selectTradeProductById(op.getProductId());
                if (product == null) {
                    throw new RuntimeException("商品【" + op.getProductId() + "】不存在");
                }

                // 设置第一个商品的卖家ID和游戏ID（假设一个订单只来自一个卖家/游戏）
                if (tradeOrder.getSellerId() == null) {
                    tradeOrder.setSellerId(product.getSellerId());
                    tradeOrder.setGameId(product.getGameId());
                }

                // 查询游戏信息获取汇率
                GameInfo game = gameInfoMapper.selectGameInfoById(product.getGameId());
                BigDecimal exchangeRate = BigDecimal.ONE;
                if (game != null && game.getExchangeRate() != null && game.getExchangeRate().compareTo(BigDecimal.ZERO) > 0) {
                    exchangeRate = game.getExchangeRate();
                }

                // 将游戏币价格转换为人民币价格
                BigDecimal rmbPrice = product.getPrice().divide(exchangeRate, 2, RoundingMode.HALF_UP);

                // 设置商品快照信息（保存人民币价格）
                op.setProductName(product.getProductName());
                op.setProductImage(product.getProductImages());
                op.setPrice(rmbPrice);
                op.setSubtotal(rmbPrice.multiply(new BigDecimal(op.getQuantity())));

                totalAmount = totalAmount.add(op.getSubtotal());
            }

            // 4. 计算平台服务费（5%）和实付金额
            BigDecimal serviceFee = totalAmount.multiply(new BigDecimal("0.05")).setScale(2, RoundingMode.HALF_UP);
            BigDecimal actualAmount = totalAmount.add(serviceFee);

            tradeOrder.setTotalAmount(totalAmount);
            tradeOrder.setServiceFee(serviceFee);
            tradeOrder.setActualAmount(actualAmount);
        }

        // 5. 插入订单
        int result = tradeOrderMapper.insertTradeOrder(tradeOrder);

        if (result > 0 && tradeOrder.getOrderProducts() != null) {
            for (OrderProduct product : tradeOrder.getOrderProducts()) {
                product.setOrderId(tradeOrder.getOrderId());
                product.setCreateTime(new Date());
                orderProductMapper.insertOrderProduct(product);
            }
        }
        return result;
    }

    /**
     * 生成订单编号：OD + 年月日时分秒 + 6位随机数
     * 示例：OD20260409142827000123
     */
    private String generateOrderNo() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyyMMddHHmmss");
        String dateStr = sdf.format(new Date());
        int random = (int) (Math.random() * 900000) + 100000;
        return "OD" + dateStr + random;
    }

    @Override
    @Transactional
    public int updateTradeOrder(TradeOrder tradeOrder) {
        tradeOrder.setUpdateTime(new Date());
        return tradeOrderMapper.updateTradeOrder(tradeOrder);
    }

    @Override
    @Transactional
    public int updateOrderStatus(Long orderId, String orderStatus) {
        return tradeOrderMapper.updateOrderStatus(orderId, orderStatus);
    }

    @Override
    @Transactional
    public int cancelOrder(Long orderId, String reason) {
        TradeOrder order = new TradeOrder();
        order.setOrderId(orderId);
        order.setOrderStatus(OrderStatus.CANCELLED.getCode());
        order.setCloseReason(reason);
        order.setCancelTime(new Date());
        order.setUpdateTime(new Date());
        return tradeOrderMapper.updateTradeOrder(order);
    }

    @Override
    @Transactional
    public int confirmReceive(Long orderId) {
        TradeOrder order = new TradeOrder();
        order.setOrderId(orderId);
        order.setOrderStatus(OrderStatus.COMPLETED.getCode());
        order.setCompleteTime(new Date());
        order.setUpdateTime(new Date());
        return tradeOrderMapper.updateTradeOrder(order);
    }

    @Override
    @Transactional
    public int deleteTradeOrderByIds(Long[] orderIds) {
        return tradeOrderMapper.deleteTradeOrderByIds(orderIds);
    }

    @Override
    @Transactional
    public int payOrder(Long orderId, String paymentMethod, String payPassword) {
        TradeOrder order = tradeOrderMapper.selectTradeOrderById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }

        if (!OrderStatus.PENDING_PAYMENT.getCode().equals(order.getOrderStatus())) {
            throw new RuntimeException("订单状态异常，无法支付");
        }

        if (!order.getBuyerId().equals(SecurityUtils.getUserId())) {
            throw new RuntimeException("无权操作此订单");
        }

        if (paymentMethod == null || paymentMethod.isEmpty()) {
            throw new RuntimeException("支付方式不能为空");
        }

        if ("wallet".equals(paymentMethod)) {
            boolean hasPassword = userWalletService.hasPayPassword(order.getBuyerId());

            if (hasPassword) {
                if (payPassword == null || payPassword.isEmpty()) {
                    throw new RuntimeException("请输入支付密码");
                }
                if (!userWalletService.checkPayPassword(order.getBuyerId(), payPassword)) {
                    throw new RuntimeException("支付密码错误");
                }
            } else {
                throw new RuntimeException("您尚未设置支付密码，请先在【个人中心-我的钱包】中设置");
            }

            if (!userWalletService.checkBalanceSufficient(order.getBuyerId(), order.getActualAmount())) {
                throw new RuntimeException("钱包余额不足");
            }

            int consumeResult = userWalletService.consume(order.getBuyerId(), order.getActualAmount());
            if (consumeResult <= 0) {
                throw new RuntimeException("支付失败");
            }
        } else if ("alipay".equals(paymentMethod) || "wechat".equals(paymentMethod)) {
            throw new RuntimeException("暂不支持该支付方式");
        } else {
            throw new RuntimeException("不支持的支付方式");
        }

        TradeOrder updateOrder = new TradeOrder();
        updateOrder.setOrderId(orderId);
        updateOrder.setOrderStatus(OrderStatus.PENDING_DELIVERY.getCode());
        updateOrder.setPaymentMethod(paymentMethod);
        updateOrder.setPaymentTime(new Date());

        int result = tradeOrderMapper.updateTradeOrder(updateOrder);
        if (result <= 0) {
            throw new RuntimeException("订单状态更新失败");
        }

        // 支付成功后：扣减库存、增加销量
        List<OrderProduct> orderProducts = orderProductMapper.selectOrderProductByOrderId(orderId);
        if (orderProducts != null && !orderProducts.isEmpty()) {
            for (OrderProduct op : orderProducts) {
                TradeProduct product = tradeProductMapper.selectTradeProductById(op.getProductId());
                if (product != null) {
                    // 扣减库存
                    int newStock = product.getStockQuantity() - op.getQuantity();
                    if (newStock < 0) {
                        throw new RuntimeException("商品【" + product.getProductName() + "】库存不足");
                    }

                    // 增加销量
                    int newSales = (product.getSalesCount() == null ? 0 : product.getSalesCount()) + op.getQuantity();

                    // 判断库存为0时自动下架
                    String newStatus = product.getProductStatus();
                    if (newStock == 0) {
                        newStatus = "1";
                    }

                    TradeProduct updateProduct = new TradeProduct();
                    updateProduct.setProductId(op.getProductId());
                    updateProduct.setStockQuantity(newStock);
                    updateProduct.setSalesCount(newSales);
                    updateProduct.setProductStatus(newStatus);
                    updateProduct.setUpdateTime(new Date());
                    tradeProductMapper.updateTradeProduct(updateProduct);
                }
            }
        }

        return result;
    }
}
