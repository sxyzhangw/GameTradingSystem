package com.ruoyi.game.trade.service;

import java.util.List;
import java.math.BigDecimal;
import com.ruoyi.game.trade.domain.RechargeRecord;

/**
 * 充值记录 Service 接口
 */
public interface IRechargeRecordService {

    /**
     * 查询充值记录列表
     * @param rechargeRecord 充值记录信息
     * @return 充值记录列表
     */
    public List<RechargeRecord> selectRechargeRecordList(RechargeRecord rechargeRecord);

    /**
     * 查询充值记录详情
     * @param rechargeId 充值记录 ID
     * @return 充值记录信息
     */
    public RechargeRecord selectRechargeRecordById(Long rechargeId);

    /**
     * 创建充值记录
     * @param rechargeRecord 充值记录信息
     * @return 结果
     */
    public int createRechargeRecord(RechargeRecord rechargeRecord);

    /**
     * 更新充值记录状态
     * @param rechargeRecord 充值记录信息
     * @return 结果
     */
    public int updateRechargeRecordStatus(RechargeRecord rechargeRecord);

    /**
     * 查询用户充值总额
     * @param userId 用户 ID
     * @return 充值总额
     */
    public BigDecimal selectTotalRechargeByUserId(Long userId);

    /**
     * 删除充值记录
     * @param rechargeId 充值记录 ID
     * @return 结果
     */
    public int deleteRechargeRecordById(Long rechargeId);

    /**
     * 批量删除充值记录
     * @param rechargeIds 充值记录 ID 数组
     * @return 结果
     */
    public int deleteRechargeRecordByIds(Long[] rechargeIds);
}
