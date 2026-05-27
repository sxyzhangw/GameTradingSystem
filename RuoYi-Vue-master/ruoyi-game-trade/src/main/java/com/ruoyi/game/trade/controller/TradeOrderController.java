package com.ruoyi.game.trade.controller;

import java.util.List;
import java.util.Map;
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
import com.ruoyi.game.trade.domain.TradeOrder;
import com.ruoyi.game.trade.service.ITradeOrderService;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 交易订单 Controller
 */
@RestController
@RequestMapping("/trade/order")
public class TradeOrderController extends BaseController {

    @Autowired
    private ITradeOrderService tradeOrderService;

    /**
     * 查询订单列表
     */
    @GetMapping("/list")
    public TableDataInfo list(TradeOrder tradeOrder) {
        startPage();
        List<TradeOrder> list = tradeOrderService.selectTradeOrderList(tradeOrder);
        return getDataTable(list);
    }

    /**
     * 查询订单详情
     */
    @GetMapping(value = "/{orderId}")
    public AjaxResult getInfo(@PathVariable("orderId") Long orderId) {
        return success(tradeOrderService.selectTradeOrderById(orderId));
    }

    /**
     * 创建订单
     */
    @Log(title = "创建订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TradeOrder tradeOrder) {
        tradeOrder.setBuyerId(SecurityUtils.getUserId());
        return toAjax(tradeOrderService.insertTradeOrder(tradeOrder));
    }

    /**
     * 取消订单
     */
    @Log(title = "取消订单", businessType = BusinessType.UPDATE)
    @PutMapping("/{orderId}/cancel")
    public AjaxResult cancel(@PathVariable("orderId") Long orderId,
                             @RequestBody String reason) {
        return toAjax(tradeOrderService.cancelOrder(orderId, reason));
    }

    /**
     * 确认收货
     */
    @Log(title = "确认收货", businessType = BusinessType.UPDATE)
    @PutMapping("/{orderId}/confirm")
    public AjaxResult confirm(@PathVariable("orderId") Long orderId) {
        return toAjax(tradeOrderService.confirmReceive(orderId));
    }

    /**
     * 删除订单
     */
    @Log(title = "删除订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{orderIds}")
    public AjaxResult remove(@PathVariable Long[] orderIds) {
        return toAjax(tradeOrderService.deleteTradeOrderByIds(orderIds));
    }

    /**
     * 支付订单
     */
    @Log(title = "支付订单", businessType = BusinessType.UPDATE)
    @PostMapping("/{orderId}/pay")
    public AjaxResult pay(@PathVariable("orderId") Long orderId,
                          @RequestBody Map<String, String> payData) {
        try {
            String paymentMethod = payData.get("paymentMethod");
            String payPassword = payData.get("payPassword");
            int result = tradeOrderService.payOrder(orderId, paymentMethod, payPassword);
            return toAjax(result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }
}
