package com.ruoyi.game.trade.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

public class UserWallet extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long walletId;

    private Long userId;

    private BigDecimal balance;

    private BigDecimal frozenBalance;

    private BigDecimal totalRecharge;

    private BigDecimal totalConsumption;

    private String status;

    private String payPassword;

    private String userName;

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

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setFrozenBalance(BigDecimal frozenBalance) {
        this.frozenBalance = frozenBalance;
    }

    public BigDecimal getFrozenBalance() {
        return frozenBalance;
    }

    public void setTotalRecharge(BigDecimal totalRecharge) {
        this.totalRecharge = totalRecharge;
    }

    public BigDecimal getTotalRecharge() {
        return totalRecharge;
    }

    public void setTotalConsumption(BigDecimal totalConsumption) {
        this.totalConsumption = totalConsumption;
    }

    public BigDecimal getTotalConsumption() {
        return totalConsumption;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setPayPassword(String payPassword) {
        this.payPassword = payPassword;
    }

    public String getPayPassword() {
        return payPassword;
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
                .append("walletId", getWalletId())
                .append("userId", getUserId())
                .append("balance", getBalance())
                .append("frozenBalance", getFrozenBalance())
                .append("totalRecharge", getTotalRecharge())
                .append("totalConsumption", getTotalConsumption())
                .append("status", getStatus())
                .append("payPassword", getPayPassword())
                .append("createTime", getCreateTime())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
