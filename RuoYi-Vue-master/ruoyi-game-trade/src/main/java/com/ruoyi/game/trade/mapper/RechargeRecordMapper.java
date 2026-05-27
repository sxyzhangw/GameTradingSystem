package com.ruoyi.game.trade.mapper;

import java.util.List;
import com.ruoyi.game.trade.domain.RechargeRecord;

/**
 * 充值记录 Mapper 接口
 */
public interface RechargeRecordMapper {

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
     * 通过订单号查询充值记录
     * @param orderNo 订单号
     * @return 充值记录信息
     */
    public RechargeRecord selectRechargeRecordByOrderNo(String orderNo);

    /**
     * 新增充值记录
     * @param rechargeRecord 充值记录信息
     * @return 结果
     */
    public int insertRechargeRecord(RechargeRecord rechargeRecord);

    /**
     * 更新充值记录
     * @param rechargeRecord 充值记录信息
     * @return 结果
     */
    public int updateRechargeRecord(RechargeRecord rechargeRecord);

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

    /**
     * 查询用户充值总额
     * @param userId 用户 ID
     * @return 充值总额
     */
    public java.math.BigDecimal selectTotalRechargeByUserId(Long userId);
}
