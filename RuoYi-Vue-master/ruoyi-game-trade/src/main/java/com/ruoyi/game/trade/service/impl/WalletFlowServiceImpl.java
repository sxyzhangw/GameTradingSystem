package com.ruoyi.game.trade.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.game.trade.domain.WalletFlow;
import com.ruoyi.game.trade.mapper.WalletFlowMapper;
import com.ruoyi.game.trade.service.IWalletFlowService;

/**
 * 钱包流水 Service 业务层处理
 */
@Service
public class WalletFlowServiceImpl implements IWalletFlowService {

    @Autowired
    private WalletFlowMapper walletFlowMapper;

    /**
     * 查询钱包流水列表
     *
     * @param walletFlow 钱包流水信息
     * @return 钱包流水列表
     */
    @Override
    public List<WalletFlow> selectWalletFlowList(WalletFlow walletFlow) {
        return walletFlowMapper.selectWalletFlowList(walletFlow);
    }

    /**
     * 查询钱包流水详情
     *
     * @param flowId 流水 ID
     * @return 钱包流水信息
     */
    @Override
    public WalletFlow selectWalletFlowById(Long flowId) {
        return walletFlowMapper.selectWalletFlowById(flowId);
    }

    /**
     * 新增钱包流水
     *
     * @param walletFlow 钱包流水信息
     * @return 结果
     */
    @Override
    public int insertWalletFlow(WalletFlow walletFlow) {
        return walletFlowMapper.insertWalletFlow(walletFlow);
    }

    /**
     * 批量插入钱包流水
     *
     * @param walletFlows 钱包流水列表
     * @return 结果
     */
    @Override
    public int batchInsertWalletFlow(List<WalletFlow> walletFlows) {
        return walletFlowMapper.batchInsertWalletFlow(walletFlows);
    }

    /**
     * 删除钱包流水
     *
     * @param flowId 流水 ID
     * @return 结果
     */
    @Override
    public int deleteWalletFlowById(Long flowId) {
        return walletFlowMapper.deleteWalletFlowById(flowId);
    }

    /**
     * 批量删除钱包流水
     *
     * @param flowIds 流水 ID 数组
     * @return 结果
     */
    @Override
    public int deleteWalletFlowByIds(Long[] flowIds) {
        return walletFlowMapper.deleteWalletFlowByIds(flowIds);
    }

    /**
     * 查询用户流水总数
     *
     * @param userId 用户 ID
     * @return 流水总数
     */
    @Override
    public int countWalletFlowByUserId(Long userId) {
        return walletFlowMapper.countWalletFlowByUserId(userId);
    }
}
