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
import com.ruoyi.game.trade.domain.RechargeRecord;
import com.ruoyi.game.trade.service.IRechargeRecordService;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 充值记录 Controller
 */
@RestController
@RequestMapping("/recharge/record")
public class RechargeRecordController extends BaseController {

    @Autowired
    private IRechargeRecordService rechargeRecordService;

    /**
     * 查询充值记录列表
     */
    @PreAuthorize("@ss.hasPermi('recharge:record:list')")
    @GetMapping("/list")
    public TableDataInfo list(RechargeRecord rechargeRecord) {
        startPage();
        List<RechargeRecord> list = rechargeRecordService.selectRechargeRecordList(rechargeRecord);
        return getDataTable(list);
    }

    /**
     * 查询充值记录详情
     */
    @PreAuthorize("@ss.hasPermi('recharge:record:query')")
    @GetMapping(value = "/{rechargeId}")
    public AjaxResult getInfo(@PathVariable("rechargeId") Long rechargeId) {
        return success(rechargeRecordService.selectRechargeRecordById(rechargeId));
    }

    /**
     * 创建充值记录
     */
    @PreAuthorize("@ss.hasPermi('recharge:record:add')")
    @Log(title = "充值记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody RechargeRecord rechargeRecord) {
        rechargeRecord.setUserId(SecurityUtils.getUserId());
        return toAjax(rechargeRecordService.createRechargeRecord(rechargeRecord));
    }

    /**
     * 修改充值记录状态
     */
    @PreAuthorize("@ss.hasPermi('recharge:record:edit')")
    @Log(title = "充值记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody RechargeRecord rechargeRecord) {
        return toAjax(rechargeRecordService.updateRechargeRecordStatus(rechargeRecord));
    }

    /**
     * 删除充值记录
     */
    @PreAuthorize("@ss.hasPermi('recharge:record:remove')")
    @Log(title = "充值记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{rechargeIds}")
    public AjaxResult remove(@PathVariable Long[] rechargeIds) {
        return toAjax(rechargeRecordService.deleteRechargeRecordByIds(rechargeIds));
    }
}
