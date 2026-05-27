package com.ruoyi.game.trade.domain;

import java.math.BigDecimal;
import java.util.Date;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 充值记录对象 recharge_record
 */
public class RechargeRecord extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 充值记录 ID */
    private Long rechargeId;

    /** 用户 ID */
    private Long userId;

    /** 充值订单号 */
    private String orderNo;

    /** 充值金额（人民币） */
    private BigDecimal amount;

    /** 获得三角券 */
    private BigDecimal triangleCoins;

    /** 汇率（1 元=10 三角券） */
    private BigDecimal exchangeRate;

    /** 支付方式（alipay/wechat/bank） */
    private String paymentMethod;

    /** 支付状态（0 待支付 1 已支付 2 失败） */
    private String paymentStatus;

    /** 支付时间 */
    private Date paymentTime;

    /** 回调数据 */
    private String callbackData;

    /** 用户昵称（关联查询） */
    private String userName;

    public void setRechargeId(Long rechargeId) {
        this.rechargeId = rechargeId;
    }

    public Long getRechargeId() {
        return rechargeId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setTriangleCoins(BigDecimal triangleCoins) {
        this.triangleCoins = triangleCoins;
    }

    public BigDecimal getTriangleCoins() {
        return triangleCoins;
    }

    public void setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentTime(Date paymentTime) {
        this.paymentTime = paymentTime;
    }

    public Date getPaymentTime() {
        return paymentTime;
    }

    public void setCallbackData(String callbackData) {
        this.callbackData = callbackData;
    }

    public String getCallbackData() {
        return callbackData;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("rechargeId", getRechargeId())
                .append("userId", getUserId())
                .append("orderNo", getOrderNo())
                .append("amount", getAmount())
                .append("triangleCoins", getTriangleCoins())
                .append("exchangeRate", getExchangeRate())
                .append("paymentMethod", getPaymentMethod())
                .append("paymentStatus", getPaymentStatus())
                .append("paymentTime", getPaymentTime())
                .append("createTime", getCreateTime())
                .toString();
    }
}
