package com.ruoyi.game.trade.enums;

/**
 * 支付方式枚举
 */
public enum PaymentMethod {

    /** 钱包支付 */
    WALLET("wallet", "三角券钱包"),

    /** 支付宝 */
    ALIPAY("alipay", "支付宝"),

    /** 微信支付 */
    WECHAT("wechat", "微信支付");

    private final String code;
    private final String name;

    PaymentMethod(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}
