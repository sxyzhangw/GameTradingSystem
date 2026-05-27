package com.ruoyi.game.trade.service.impl;

import java.util.List;
import java.math.BigDecimal;
import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.game.trade.domain.RechargeRecord;
import com.ruoyi.game.trade.domain.UserWallet;
import com.ruoyi.game.trade.mapper.RechargeRecordMapper;
import com.ruoyi.game.trade.mapper.UserWalletMapper;
import com.ruoyi.game.trade.service.IRechargeRecordService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.SecurityUtils;

@Service
public class RechargeRecordServiceImpl implements IRechargeRecordService {

    @Autowired
    private RechargeRecordMapper rechargeRecordMapper;

    @Autowired
    private UserWalletMapper userWalletMapper;

    @Override
    public List<RechargeRecord> selectRechargeRecordList(RechargeRecord rechargeRecord) {
        return rechargeRecordMapper.selectRechargeRecordList(rechargeRecord);
    }

    @Override
    public RechargeRecord selectRechargeRecordById(Long rechargeId) {
        return rechargeRecordMapper.selectRechargeRecordById(rechargeId);
    }

    @Override
    @Transactional
    public int createRechargeRecord(RechargeRecord rechargeRecord) {
        String orderNo = generateOrderNo();
        rechargeRecord.setOrderNo(orderNo);

        if (rechargeRecord.getAmount() != null) {
            rechargeRecord.setExchangeRate(new BigDecimal("10"));
            rechargeRecord.setTriangleCoins(rechargeRecord.getAmount().multiply(new BigDecimal("10")));
        }

        if (StringUtils.isEmpty(rechargeRecord.getPaymentStatus())) {
            rechargeRecord.setPaymentStatus("0");
        }

        int result = rechargeRecordMapper.insertRechargeRecord(rechargeRecord);

        if ("1".equals(rechargeRecord.getPaymentStatus())) {
            rechargeRecord.setUserId(SecurityUtils.getUserId());
            rechargeRecord.setPaymentTime(new Date());
            rechargeRecordMapper.updateRechargeRecord(rechargeRecord);
            updateUserWalletBalance(rechargeRecord.getUserId(), rechargeRecord.getAmount());
        }

        return result;
    }

    @Override
    @Transactional
    public int updateRechargeRecordStatus(RechargeRecord rechargeRecord) {
        RechargeRecord oldRecord = rechargeRecordMapper.selectRechargeRecordById(rechargeRecord.getRechargeId());
        if (oldRecord == null) {
            throw new RuntimeException("充值记录不存在");
        }

        if ("1".equals(rechargeRecord.getPaymentStatus()) && !"1".equals(oldRecord.getPaymentStatus())) {
            RechargeRecord updateRecord = new RechargeRecord();
            updateRecord.setRechargeId(rechargeRecord.getRechargeId());
            updateRecord.setPaymentStatus("1");
            updateRecord.setPaymentTime(new Date());
            updateRecord.setUpdateTime(new Date());

            int result = rechargeRecordMapper.updateRechargeRecord(updateRecord);

            updateUserWalletBalance(oldRecord.getUserId(), oldRecord.getAmount());

            return result;
        } else {
            return rechargeRecordMapper.updateRechargeRecord(rechargeRecord);
        }
    }

    private void updateUserWalletBalance(Long userId, BigDecimal amount) {
        UserWallet wallet = userWalletMapper.selectUserWalletByUserId(userId);

        if (wallet == null) {
            wallet = new UserWallet();
            wallet.setUserId(userId);
            wallet.setBalance(amount);
            wallet.setFrozenBalance(BigDecimal.ZERO);
            wallet.setTotalRecharge(amount);
            wallet.setTotalConsumption(BigDecimal.ZERO);
            wallet.setStatus("0");
            wallet.setCreateBy("");
            wallet.setCreateTime(new Date());
            userWalletMapper.insertUserWallet(wallet);
        } else {
            BigDecimal newBalance = wallet.getBalance().add(amount);
            BigDecimal newTotalRecharge = wallet.getTotalRecharge().add(amount);

            wallet.setBalance(newBalance);
            wallet.setTotalRecharge(newTotalRecharge);
            wallet.setUpdateTime(new Date());

            userWalletMapper.updateUserWallet(wallet);
        }
    }

    @Override
    public BigDecimal selectTotalRechargeByUserId(Long userId) {
        return rechargeRecordMapper.selectTotalRechargeByUserId(userId);
    }

    @Override
    public int deleteRechargeRecordById(Long rechargeId) {
        return rechargeRecordMapper.deleteRechargeRecordById(rechargeId);
    }

    @Override
    public int deleteRechargeRecordByIds(Long[] rechargeIds) {
        return rechargeRecordMapper.deleteRechargeRecordByIds(rechargeIds);
    }

    private String generateOrderNo() {
        String timestamp = DateUtils.parseDateToStr(DateUtils.YYYYMMDDHHMMSS, new Date());
        int random = (int) ((Math.random() * 900) + 100);
        return "RC" + timestamp + random;
    }
}
