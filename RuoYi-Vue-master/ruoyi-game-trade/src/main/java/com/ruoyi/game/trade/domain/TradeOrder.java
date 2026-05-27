package com.ruoyi.game.trade.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 交易订单对象 trade_order
 */
public class TradeOrder extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 订单 ID */
    private Long orderId;

    /** 订单编号 */
    private String orderNo;

    /** 买家 ID */
    private Long buyerId;

    /** 卖家 ID */
    private Long sellerId;

    /** 游戏 ID */
    private Long gameId;

    /** 订单总额（三角券） */
    private BigDecimal totalAmount;

    /** 平台服务费 */
    private BigDecimal serviceFee;

    /** 实付金额 */
    private BigDecimal actualAmount;

    /** 订单状态（00 待付款 01 待发货 02 待收货 03 已完成 10 已取消 11 退款中 12 已退款） */
    private String orderStatus;

    /** 支付方式（wallet 钱包/alipay 支付宝/wechat 微信） */
    private String paymentMethod;

    /** 支付时间 */
    private Date paymentTime;

    /** 发货时间 */
    private Date deliveryTime;

    /** 确认收货时间 */
    private Date receiveTime;

    /** 完成时间 */
    private Date completeTime;

    /** 取消时间 */
    private Date cancelTime;

    /** 关闭原因 */
    private String closeReason;

    /** 买家留言 */
    private String buyerMessage;

    /** 卖家回复 */
    private String sellerMessage;

    /** 买家昵称（关联查询） */
    private String buyerNickname;

    /** 卖家昵称（关联查询） */
    private String sellerNickname;

    /** 游戏名称（关联查询） */
    private String gameName;

    /** 订单商品列表 */
    private List<OrderProduct> orderProducts;

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setBuyerId(Long buyerId) {
        this.buyerId = buyerId;
    }

    public Long getBuyerId() {
        return buyerId;
    }

    public void setSellerId(Long sellerId) {
        this.sellerId = sellerId;
    }

    public Long getSellerId() {
        return sellerId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setServiceFee(BigDecimal serviceFee) {
        this.serviceFee = serviceFee;
    }

    public BigDecimal getServiceFee() {
        return serviceFee;
    }

    public void setActualAmount(BigDecimal actualAmount) {
        this.actualAmount = actualAmount;
    }

    public BigDecimal getActualAmount() {
        return actualAmount;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentTime(Date paymentTime) {
        this.paymentTime = paymentTime;
    }

    public Date getPaymentTime() {
        return paymentTime;
    }

    public void setDeliveryTime(Date deliveryTime) {
        this.deliveryTime = deliveryTime;
    }

    public Date getDeliveryTime() {
        return deliveryTime;
    }

    public void setReceiveTime(Date receiveTime) {
        this.receiveTime = receiveTime;
    }

    public Date getReceiveTime() {
        return receiveTime;
    }

    public void setCompleteTime(Date completeTime) {
        this.completeTime = completeTime;
    }

    public Date getCompleteTime() {
        return completeTime;
    }

    public void setCancelTime(Date cancelTime) {
        this.cancelTime = cancelTime;
    }

    public Date getCancelTime() {
        return cancelTime;
    }

    public void setCloseReason(String closeReason) {
        this.closeReason = closeReason;
    }

    public String getCloseReason() {
        return closeReason;
    }

    public void setBuyerMessage(String buyerMessage) {
        this.buyerMessage = buyerMessage;
    }

    public String getBuyerMessage() {
        return buyerMessage;
    }

    public void setSellerMessage(String sellerMessage) {
        this.sellerMessage = sellerMessage;
    }

    public String getSellerMessage() {
        return sellerMessage;
    }

    public String getBuyerNickname() {
        return buyerNickname;
    }

    public void setBuyerNickname(String buyerNickname) {
        this.buyerNickname = buyerNickname;
    }

    public String getSellerNickname() {
        return sellerNickname;
    }

    public void setSellerNickname(String sellerNickname) {
        this.sellerNickname = sellerNickname;
    }

    public String getGameName() {
        return gameName;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public List<OrderProduct> getOrderProducts() {
        return orderProducts;
    }

    public void setOrderProducts(List<OrderProduct> orderProducts) {
        this.orderProducts = orderProducts;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("orderId", getOrderId())
                .append("orderNo", getOrderNo())
                .append("buyerId", getBuyerId())
                .append("sellerId", getSellerId())
                .append("gameId", getGameId())
                .append("totalAmount", getTotalAmount())
                .append("serviceFee", getServiceFee())
                .append("actualAmount", getActualAmount())
                .append("orderStatus", getOrderStatus())
                .append("paymentMethod", getPaymentMethod())
                .append("paymentTime", getPaymentTime())
                .append("deliveryTime", getDeliveryTime())
                .append("receiveTime", getReceiveTime())
                .append("completeTime", getCompleteTime())
                .append("cancelTime", getCancelTime())
                .append("closeReason", getCloseReason())
                .append("buyerMessage", getBuyerMessage())
                .append("sellerMessage", getSellerMessage())
                .append("createTime", getCreateTime())
                .toString();
    }
}
