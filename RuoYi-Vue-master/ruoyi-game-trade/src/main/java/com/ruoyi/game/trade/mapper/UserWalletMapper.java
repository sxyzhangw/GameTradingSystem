package com.ruoyi.game.trade.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.game.trade.domain.UserWallet;

/**
 * 用户钱包 Mapper 接口
 */
public interface UserWalletMapper {

    /**
     * 查询钱包列表
     * @param userWallet 钱包信息
     * @return 钱包列表
     */
    public List<UserWallet> selectUserWalletList(UserWallet userWallet);

    /**
     * 查询钱包详情
     * @param walletId 钱包 ID
     * @return 钱包信息
     */
    public UserWallet selectUserWalletById(Long walletId);

    /**
     * 通过用户 ID 查询钱包
     * @param userId 用户 ID
     * @return 钱包信息
     */
    public UserWallet selectUserWalletByUserId(Long userId);

    /**
     * 新增钱包
     * @param userWallet 钱包信息
     * @return 结果
     */
    public int insertUserWallet(UserWallet userWallet);

    /**
     * 修改钱包
     * @param userWallet 钱包信息
     * @return 结果
     */
    public int updateUserWallet(UserWallet userWallet);

    /**
     * 删除钱包
     * @param walletId 钱包 ID
     * @return 结果
     */
    public int deleteUserWalletById(Long walletId);

    /**
     * 批量删除钱包
     * @param walletIds 钱包 ID 数组
     * @return 结果
     */
    public int deleteUserWalletByIds(Long[] walletIds);

    /**
     * 更新余额
     * @param walletId 钱包 ID
     * @param balance 新余额
     * @return 结果
     */
    public int updateBalance(@Param("walletId") Long walletId, @Param("balance") java.math.BigDecimal balance);

    /**
     * 增加余额
     * @param walletId 钱包 ID
     * @param amount 增加金额
     * @return 结果
     */
    public int increaseBalance(@Param("walletId") Long walletId, @Param("amount") java.math.BigDecimal amount);

    /**
     * 减少余额
     * @param walletId 钱包 ID
     * @param amount 减少金额
     * @return 结果
     */
    public int decreaseBalance(@Param("walletId") Long walletId, @Param("amount") java.math.BigDecimal amount);
}
