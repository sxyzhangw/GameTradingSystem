package com.ruoyi.game.trade.service;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.game.trade.domain.UserWallet;

public interface IUserWalletService {

    public List<UserWallet> selectUserWalletList(UserWallet userWallet);

    public UserWallet selectUserWalletById(Long walletId);

    public UserWallet selectUserWalletByUserId(Long userId);

    public int createWallet(Long userId);

    public int recharge(Long userId, BigDecimal amount);

    public int consume(Long userId, BigDecimal amount);

    public int freezeBalance(Long userId, BigDecimal amount);

    public int unfreezeBalance(Long userId, BigDecimal amount);

    public boolean checkBalanceSufficient(Long userId, BigDecimal amount);

    public boolean checkPayPassword(Long userId, String payPassword);

    public int setPayPassword(Long userId, String oldPassword, String newPassword);

    public boolean hasPayPassword(Long userId);
}
