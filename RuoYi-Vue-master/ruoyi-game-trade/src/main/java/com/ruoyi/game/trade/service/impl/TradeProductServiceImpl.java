package com.ruoyi.game.trade.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.game.trade.domain.TradeProduct;
import com.ruoyi.game.trade.mapper.TradeProductMapper;
import com.ruoyi.game.trade.service.ITradeProductService;

/**
 * 交易商品 Service 业务层处理
 */
@Service
public class TradeProductServiceImpl implements ITradeProductService {

    @Autowired
    private TradeProductMapper tradeProductMapper;

    @Override
    public List<TradeProduct> selectTradeProductList(TradeProduct tradeProduct) {
        return tradeProductMapper.selectTradeProductList(tradeProduct);
    }

    @Override
    public TradeProduct selectTradeProductById(Long productId) {
        return tradeProductMapper.selectTradeProductById(productId);
    }

    @Override
    public int insertTradeProduct(TradeProduct tradeProduct) {
        tradeProduct.setAuditStatus("0");
        tradeProduct.setProductStatus("0");
        tradeProduct.setCreateTime(new Date());
        return tradeProductMapper.insertTradeProduct(tradeProduct);
    }

    @Override
    public int updateTradeProduct(TradeProduct tradeProduct) {
        tradeProduct.setUpdateTime(new Date());
        return tradeProductMapper.updateTradeProduct(tradeProduct);
    }

    @Override
    public int updateProductStatus(TradeProduct tradeProduct) {
        tradeProduct.setUpdateTime(new Date());
        return tradeProductMapper.updateTradeProduct(tradeProduct);
    }

    @Override
    public int deleteTradeProductByIds(Long[] productIds) {
        return tradeProductMapper.deleteTradeProductByIds(productIds);
    }

    @Override
    public int deleteTradeProductById(Long productId) {
        return tradeProductMapper.deleteTradeProductById(productId);
    }

    @Override
    public int updateViewCount(Long productId) {
        return tradeProductMapper.updateViewCount(productId, null);
    }

    @Override
    public int updateFavoriteCount(Long productId) {
        return tradeProductMapper.updateFavoriteCount(productId, null);
    }

    @Override
    public int auditProduct(Long productId, String auditStatus) {
        TradeProduct product = new TradeProduct();
        product.setProductId(productId);
        product.setAuditStatus(auditStatus);
        product.setUpdateTime(new Date());
        return tradeProductMapper.updateTradeProduct(product);
    }
}
