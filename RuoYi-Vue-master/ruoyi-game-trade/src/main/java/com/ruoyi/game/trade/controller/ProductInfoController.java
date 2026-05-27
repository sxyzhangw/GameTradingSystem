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
import com.ruoyi.game.trade.domain.TradeProduct;
import com.ruoyi.game.trade.service.ITradeProductService;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 商品信息 Controller
 */
@RestController
@RequestMapping("/product/info")
public class ProductInfoController extends BaseController {

    @Autowired
    private ITradeProductService tradeProductService;

    /**
     * 查询商品信息列表
     */
    @PreAuthorize("@ss.hasPermi('product:info:list')")
    @GetMapping("/list")
    public TableDataInfo list(TradeProduct tradeProduct) {
        startPage();
        List<TradeProduct> list = tradeProductService.selectTradeProductList(tradeProduct);
        return getDataTable(list);
    }

    /**
     * 查询商品信息详情
     */
    @PreAuthorize("@ss.hasPermi('product:info:query')")
    @GetMapping(value = "/{productId}")
    public AjaxResult getInfo(@PathVariable("productId") Long productId) {
        return success(tradeProductService.selectTradeProductById(productId));
    }

    /**
     * 新增商品信息
     */
    @PreAuthorize("@ss.hasPermi('product:info:add')")
    @Log(title = "商品信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TradeProduct tradeProduct) {
        tradeProduct.setSellerId(SecurityUtils.getUserId());
        return toAjax(tradeProductService.insertTradeProduct(tradeProduct));
    }

    /**
     * 修改商品信息
     */
    @PreAuthorize("@ss.hasPermi('product:info:edit')")
    @Log(title = "商品信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TradeProduct tradeProduct) {
        return toAjax(tradeProductService.updateTradeProduct(tradeProduct));
    }

    /**
     * 审核商品
     */
    @PreAuthorize("@ss.hasPermi('product:info:audit')")
    @Log(title = "审核商品", businessType = BusinessType.UPDATE)
    @PutMapping("/audit/{productId}/{auditStatus}")
    public AjaxResult audit(@PathVariable("productId") Long productId, @PathVariable("auditStatus") String auditStatus) {
        return toAjax(tradeProductService.auditProduct(productId, auditStatus));
    }

    /**
     * 删除商品信息
     */
    @PreAuthorize("@ss.hasPermi('product:info:remove')")
    @Log(title = "商品信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{productIds}")
    public AjaxResult remove(@PathVariable Long[] productIds) {
        return toAjax(tradeProductService.deleteTradeProductByIds(productIds));
    }
}
