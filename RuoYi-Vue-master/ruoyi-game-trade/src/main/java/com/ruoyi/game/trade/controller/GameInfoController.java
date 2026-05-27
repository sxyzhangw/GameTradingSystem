package com.ruoyi.game.trade.controller;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.game.trade.domain.GameInfo;
import com.ruoyi.game.trade.service.IGameInfoService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 游戏信息 Controller
 */
@RestController
@RequestMapping("/game/info")
public class GameInfoController extends BaseController {

    @Autowired
    private IGameInfoService gameInfoService;

    /**
     * 查询游戏信息列表
     */
    @PreAuthorize("@ss.hasPermi('game:info:list')")
    @GetMapping("/list")
    public TableDataInfo list(GameInfo gameInfo) {
        startPage();
        List<GameInfo> list = gameInfoService.selectGameInfoList(gameInfo);
        return getDataTable(list);
    }

    /**
     * 查询游戏信息详情
     */
    @PreAuthorize("@ss.hasPermi('game:info:query')")
    @GetMapping(value = "/{gameId}")
    public AjaxResult getInfo(@PathVariable("gameId") Long gameId) {
        return success(gameInfoService.selectGameInfoById(gameId));
    }

    /**
     * 新增游戏信息
     */
    @PreAuthorize("@ss.hasPermi('game:info:add')")
    @Log(title = "游戏管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GameInfo gameInfo) {
        return toAjax(gameInfoService.insertGameInfo(gameInfo));
    }

    /**
     * 修改游戏信息
     */
    @PreAuthorize("@ss.hasPermi('game:info:edit')")
    @Log(title = "游戏管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GameInfo gameInfo) {
        return toAjax(gameInfoService.updateGameInfo(gameInfo));
    }

    /**
     * 删除游戏信息
     */
    @PreAuthorize("@ss.hasPermi('game:info:remove')")
    @Log(title = "游戏管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{gameIds}")
    public AjaxResult remove(@PathVariable Long[] gameIds) {
        return toAjax(gameInfoService.deleteGameInfoByIds(gameIds));
    }
}
