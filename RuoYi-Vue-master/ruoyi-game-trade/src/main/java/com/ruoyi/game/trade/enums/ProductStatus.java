package com.ruoyi.game.trade.enums;

/**
 * 商品状态枚举
 */
public enum ProductStatus {

    /** 出售中 */
    ON_SALE("0", "出售中"),

    /** 已售罄 */
    SOLD_OUT("1", "已售罄"),

    /** 已下架 */
    OFF_SHELF("2", "已下架");

    private final String code;
    private final String message;

    ProductStatus(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
