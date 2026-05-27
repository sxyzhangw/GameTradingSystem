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
import com.ruoyi.game.trade.domain.WalletFlow;
import com.ruoyi.game.trade.service.IWalletFlowService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 钱包流水 Controller
 */
@RestController
@RequestMapping("/wallet/flow")
public class WalletFlowController extends BaseController {

    @Autowired
    private IWalletFlowService walletFlowService;

    /**
     * 查询钱包流水列表
     */
    @PreAuthorize("@ss.hasPermi('wallet:flow:list')")
    @GetMapping("/list")
    public TableDataInfo list(WalletFlow walletFlow) {
        startPage();
        List<WalletFlow> list = walletFlowService.selectWalletFlowList(walletFlow);
        return getDataTable(list);
    }

    /**
     * 查询钱包流水详情
     */
    @PreAuthorize("@ss.hasPermi('wallet:flow:query')")
    @GetMapping(value = "/{flowId}")
    public AjaxResult getInfo(@PathVariable("flowId") Long flowId) {
        return success(walletFlowService.selectWalletFlowById(flowId));
    }
}
