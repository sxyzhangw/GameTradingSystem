package com.ruoyi.game.trade.service;

import java.util.List;
import com.ruoyi.game.trade.domain.GameInfo;

/**
 * 游戏信息 Service 接口
 */
public interface IGameInfoService {

    /**
     * 查询游戏信息列表
     * @param gameInfo 游戏信息
     * @return 游戏信息列表
     */
    public List<GameInfo> selectGameInfoList(GameInfo gameInfo);

    /**
     * 查询游戏信息详情
     * @param gameId 游戏 ID
     * @return 游戏信息
     */
    public GameInfo selectGameInfoById(Long gameId);

    /**
     * 新增游戏信息
     * @param gameInfo 游戏信息
     * @return 结果
     */
    public int insertGameInfo(GameInfo gameInfo);

    /**
     * 修改游戏信息
     * @param gameInfo 游戏信息
     * @return 结果
     */
    public int updateGameInfo(GameInfo gameInfo);

    /**
     * 删除游戏信息
     * @param gameId 游戏 ID
     * @return 结果
     */
    public int deleteGameInfoById(Long gameId);

    /**
     * 批量删除游戏信息
     * @param gameIds 游戏 ID 数组
     * @return 结果
     */
    public int deleteGameInfoByIds(Long[] gameIds);
}
