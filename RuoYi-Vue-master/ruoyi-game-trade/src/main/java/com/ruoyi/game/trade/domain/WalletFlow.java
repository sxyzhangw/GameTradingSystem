package com.ruoyi.game.trade.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 钱包流水对象 wallet_flow
 */
public class WalletFlow extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 流水 ID */
    private Long flowId;

    /** 钱包 ID */
    private Long walletId;

    /** 用户 ID */
    private Long userId;

    /** 流水类型（01 充值 02 消费 03 提现 04 退款 05 冻结 06 解冻） */
    private String flowType;

    /** 变动金额 */
    private BigDecimal amount;

    /** 变动前余额 */
    private BigDecimal balanceBefore;

    /** 变动后余额 */
    private BigDecimal balanceAfter;

    /** 关联订单号 */
    private String relatedOrder;

    /** 流水描述 */
    private String flowDescription;

    public void setFlowId(Long flowId) {
        this.flowId = flowId;
    }

    public Long getFlowId() {
        return flowId;
    }

    public void setWalletId(Long walletId) {
        this.walletId = walletId;
    }

    public Long getWalletId() {
        return walletId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setFlowType(String flowType) {
        this.flowType = flowType;
    }

    public String getFlowType() {
        return flowType;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setBalanceBefore(BigDecimal balanceBefore) {
        this.balanceBefore = balanceBefore;
    }

    public BigDecimal getBalanceBefore() {
        return balanceBefore;
    }

    public void setBalanceAfter(BigDecimal balanceAfter) {
        this.balanceAfter = balanceAfter;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }

    public void setRelatedOrder(String relatedOrder) {
        this.relatedOrder = relatedOrder;
    }

    public String getRelatedOrder() {
        return relatedOrder;
    }

    public void setFlowDescription(String flowDescription) {
        this.flowDescription = flowDescription;
    }

    public String getFlowDescription() {
        return flowDescription;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("flowId", getFlowId())
                .append("walletId", getWalletId())
                .append("userId", getUserId())
                .append("flowType", getFlowType())
                .append("amount", getAmount())
                .append("balanceBefore", getBalanceBefore())
                .append("balanceAfter", getBalanceAfter())
                .append("relatedOrder", getRelatedOrder())
                .append("flowDescription", getFlowDescription())
                .append("createTime", getCreateTime())
                .toString();
    }
}
