package com.ruoyi.game.trade.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.apache.commons.codec.digest.DigestUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.game.trade.domain.UserWallet;
import com.ruoyi.game.trade.domain.WalletFlow;
import com.ruoyi.game.trade.mapper.UserWalletMapper;
import com.ruoyi.game.trade.mapper.WalletFlowMapper;
import com.ruoyi.game.trade.service.IUserWalletService;

@Service
public class UserWalletServiceImpl implements IUserWalletService {

    @Autowired
    private UserWalletMapper userWalletMapper;

    @Autowired
    private WalletFlowMapper walletFlowMapper;

    @Override
    public List<UserWallet> selectUserWalletList(UserWallet userWallet) {
        return userWalletMapper.selectUserWalletList(userWallet);
    }

    @Override
    public UserWallet selectUserWalletById(Long walletId) {
        return userWalletMapper.selectUserWalletById(walletId);
    }

    @Override
    public UserWallet selectUserWalletByUserId(Long userId) {
        return userWalletMapper.selectUserWalletByUserId(userId);
    }

    @Override
    @Transactional
    public int createWallet(Long userId) {
        UserWallet wallet = new UserWallet();
        wallet.setUserId(userId);
        wallet.setBalance(BigDecimal.ZERO);
        wallet.setFrozenBalance(BigDecimal.ZERO);
        wallet.setTotalRecharge(BigDecimal.ZERO);
        wallet.setTotalConsumption(BigDecimal.ZERO);
        wallet.setStatus("0");
        wallet.setCreateTime(new Date());
        return userWalletMapper.insertUserWallet(wallet);
    }

    @Override
    @Transactional
    public int recharge(Long userId, BigDecimal amount) {
        UserWallet wallet = userWalletMapper.selectUserWalletByUserId(userId);
        if (wallet == null) {
            createWallet(userId);
            wallet = userWalletMapper.selectUserWalletByUserId(userId);
        }
        BigDecimal balanceBefore = wallet.getBalance();
        int result = userWalletMapper.increaseBalance(wallet.getWalletId(), amount);

        WalletFlow flow = new WalletFlow();
        flow.setWalletId(wallet.getWalletId());
        flow.setUserId(userId);
        flow.setFlowType("01");
        flow.setAmount(amount);
        flow.setBalanceBefore(balanceBefore);
        flow.setBalanceAfter(balanceBefore.add(amount));
        flow.setFlowDescription("钱包充值");
        flow.setCreateTime(new Date());
        walletFlowMapper.insertWalletFlow(flow);

        return result;
    }

    @Override
    @Transactional
    public int consume(Long userId, BigDecimal amount) {
        UserWallet wallet = userWalletMapper.selectUserWalletByUserId(userId);
        if (wallet == null) {
            throw new RuntimeException("用户钱包不存在");
        }
        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("余额不足");
        }

        BigDecimal balanceBefore = wallet.getBalance();
        int result = userWalletMapper.decreaseBalance(wallet.getWalletId(), amount);

        WalletFlow flow = new WalletFlow();
        flow.setWalletId(wallet.getWalletId());
        flow.setUserId(userId);
        flow.setFlowType("02");
        flow.setAmount(amount);
        flow.setBalanceBefore(balanceBefore);
        flow.setBalanceAfter(balanceBefore.subtract(amount));
        flow.setFlowDescription("商品消费");
        flow.setCreateTime(new Date());
        walletFlowMapper.insertWalletFlow(flow);

        return result;
    }

    @Override
    @Transactional
    public int freezeBalance(Long userId, BigDecimal amount) {
        UserWallet wallet = userWalletMapper.selectUserWalletByUserId(userId);
        if (wallet == null) {
            throw new RuntimeException("用户钱包不存在");
        }
        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("可用余额不足");
        }
        return 1;
    }

    @Override
    @Transactional
    public int unfreezeBalance(Long userId, BigDecimal amount) {
        UserWallet wallet = userWalletMapper.selectUserWalletByUserId(userId);
        if (wallet == null) {
            throw new RuntimeException("用户钱包不存在");
        }
        return 1;
    }

    @Override
    public boolean checkBalanceSufficient(Long userId, BigDecimal amount) {
        UserWallet wallet = userWalletMapper.selectUserWalletByUserId(userId);
        if (wallet == null) {
            return false;
        }
        return wallet.getBalance().compareTo(amount) >= 0;
    }

    @Override
    public boolean checkPayPassword(Long userId, String payPassword) {
        UserWallet wallet = userWalletMapper.selectUserWalletByUserId(userId);
        if (wallet == null || StringUtils.isBlank(wallet.getPayPassword())) {
            return false;
        }
        String inputMd5 = DigestUtils.md5Hex(payPassword);
        return wallet.getPayPassword().equals(inputMd5);
    }

    @Override
    @Transactional
    public int setPayPassword(Long userId, String oldPassword, String newPassword) {
        UserWallet wallet = userWalletMapper.selectUserWalletByUserId(userId);
        if (wallet == null) {
            createWallet(userId);
            wallet = userWalletMapper.selectUserWalletByUserId(userId);
        }

        if (StringUtils.isNotBlank(wallet.getPayPassword())) {
            if (StringUtils.isBlank(oldPassword)) {
                throw new RuntimeException("请输入原支付密码");
            }
            String inputOldMd5 = DigestUtils.md5Hex(oldPassword);
            if (!wallet.getPayPassword().equals(inputOldMd5)) {
                throw new RuntimeException("原支付密码错误");
            }
        }

        if (StringUtils.isBlank(newPassword)) {
            throw new RuntimeException("新支付密码不能为空");
        }

        if (newPassword.length() != 6) {
            throw new RuntimeException("支付密码必须为 6 位");
        }

        if (!newPassword.matches("\\d{6}")) {
            throw new RuntimeException("支付密码必须为 6 位纯数字");
        }

        wallet.setPayPassword(DigestUtils.md5Hex(newPassword));
        wallet.setUpdateTime(new Date());
        return userWalletMapper.updateUserWallet(wallet);
    }

    @Override
    public boolean hasPayPassword(Long userId) {
        UserWallet wallet = userWalletMapper.selectUserWalletByUserId(userId);
        return wallet != null && StringUtils.isNotBlank(wallet.getPayPassword());
    }
}
