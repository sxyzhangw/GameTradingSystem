package com.ruoyi.game.trade.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.game.trade.domain.UserWallet;
import com.ruoyi.game.trade.service.IUserWalletService;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.SecurityUtils;

@RestController
@RequestMapping("/wallet/manage")
public class UserWalletController extends BaseController {

    @Autowired
    private IUserWalletService userWalletService;

    @PreAuthorize("@ss.hasPermi('wallet:manage:list')")
    @GetMapping("/list")
    public TableDataInfo list(UserWallet userWallet) {
        startPage();
        List<UserWallet> list = userWalletService.selectUserWalletList(userWallet);
        return getDataTable(list);
    }

    @GetMapping("/my")
    public AjaxResult getMyWallet() {
        Long userId = SecurityUtils.getUserId();
        UserWallet wallet = userWalletService.selectUserWalletByUserId(userId);
        if (wallet == null) {
            userWalletService.createWallet(userId);
            wallet = userWalletService.selectUserWalletByUserId(userId);
        }
        return success(wallet);
    }

    @PreAuthorize("@ss.hasPermi('wallet:manage:recharge')")
    @Log(title = "钱包充值", businessType = BusinessType.UPDATE)
    @PostMapping("/recharge")
    public AjaxResult recharge(@RequestBody BigDecimal amount) {
        Long userId = SecurityUtils.getUserId();
        return toAjax(userWalletService.recharge(userId, amount));
    }

    @Log(title = "支付密码", businessType = BusinessType.UPDATE)
    @PostMapping("/setPayPassword")
    public AjaxResult setPayPassword(@RequestBody Map<String, String> params) {
        Long userId = SecurityUtils.getUserId();
        String oldPassword = params.get("oldPassword");
        String newPassword = params.get("newPassword");
        userWalletService.setPayPassword(userId, oldPassword, newPassword);
        return success();
    }

    @GetMapping("/check/{amount}")
    public AjaxResult checkBalance(@PathVariable("amount") BigDecimal amount) {
        Long userId = SecurityUtils.getUserId();
        boolean sufficient = userWalletService.checkBalanceSufficient(userId, amount);
        return success(sufficient);
    }
}
