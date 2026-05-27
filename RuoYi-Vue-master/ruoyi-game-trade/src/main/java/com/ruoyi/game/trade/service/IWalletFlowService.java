package com.ruoyi.game.trade.service;

import java.util.List;
import com.ruoyi.game.trade.domain.WalletFlow;

/**
 * 钱包流水 Service 接口
 */
public interface IWalletFlowService {

    /**
     * 查询钱包流水列表
     * @param walletFlow 钱包流水信息
     * @return 钱包流水列表
     */
    public List<WalletFlow> selectWalletFlowList(WalletFlow walletFlow);

    /**
     * 查询钱包流水详情
     * @param flowId 流水 ID
     * @return 钱包流水信息
     */
    public WalletFlow selectWalletFlowById(Long flowId);

    /**
     * 新增钱包流水
     * @param walletFlow 钱包流水信息
     * @return 结果
     */
    public int insertWalletFlow(WalletFlow walletFlow);

    /**
     * 批量插入钱包流水
     * @param walletFlows 钱包流水列表
     * @return 结果
     */
    public int batchInsertWalletFlow(List<WalletFlow> walletFlows);

    /**
     * 删除钱包流水
     * @param flowId 流水 ID
     * @return 结果
     */
    public int deleteWalletFlowById(Long flowId);

    /**
     * 批量删除钱包流水
     * @param flowIds 流水 ID 数组
     * @return 结果
     */
    public int deleteWalletFlowByIds(Long[] flowIds);

    /**
     * 查询用户流水总数
     * @param userId 用户 ID
     * @return 流水总数
     */
    public int countWalletFlowByUserId(Long userId);
}
