package com.ruoyi.game.trade.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.game.trade.domain.GameInfo;
import com.ruoyi.game.trade.mapper.GameInfoMapper;
import com.ruoyi.game.trade.service.IGameInfoService;

/**
 * 游戏信息 Service 业务层处理
 */
@Service
public class GameInfoServiceImpl implements IGameInfoService {

    @Autowired
    private GameInfoMapper gameInfoMapper;

    /**
     * 查询游戏信息列表
     *
     * @param gameInfo 游戏信息
     * @return 游戏信息列表
     */
    @Override
    public List<GameInfo> selectGameInfoList(GameInfo gameInfo) {
        return gameInfoMapper.selectGameInfoList(gameInfo);
    }

    /**
     * 查询游戏信息详情
     *
     * @param gameId 游戏 ID
     * @return 游戏信息
     */
    @Override
    public GameInfo selectGameInfoById(Long gameId) {
        return gameInfoMapper.selectGameInfoById(gameId);
    }

    /**
     * 新增游戏信息
     *
     * @param gameInfo 游戏信息
     * @return 结果
     */
    @Override
    public int insertGameInfo(GameInfo gameInfo) {
        return gameInfoMapper.insertGameInfo(gameInfo);
    }

    /**
     * 修改游戏信息
     *
     * @param gameInfo 游戏信息
     * @return 结果
     */
    @Override
    public int updateGameInfo(GameInfo gameInfo) {
        return gameInfoMapper.updateGameInfo(gameInfo);
    }

    /**
     * 删除游戏信息
     *
     * @param gameId 游戏 ID
     * @return 结果
     */
    @Override
    public int deleteGameInfoById(Long gameId) {
        return gameInfoMapper.deleteGameInfoById(gameId);
    }

    /**
     * 批量删除游戏信息
     *
     * @param gameIds 游戏 ID 数组
     * @return 结果
     */
    @Override
    public int deleteGameInfoByIds(Long[] gameIds) {
        return gameInfoMapper.deleteGameInfoByIds(gameIds);
    }
}
