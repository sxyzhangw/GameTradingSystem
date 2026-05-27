package com.ruoyi.game.trade.enums;

/**
 * 订单状态枚举
 */
public enum OrderStatus {

    /** 待付款 */
    PENDING_PAYMENT("00", "待付款"),

    /** 待发货 */
    PENDING_DELIVERY("01", "待发货"),

    /** 待收货 */
    PENDING_RECEIVE("02", "待收货"),

    /** 已完成 */
    COMPLETED("03", "已完成"),

    /** 已取消 */
    CANCELLED("10", "已取消"),

    /** 退款中 */
    REFUNDING("11", "退款中"),

    /** 已退款 */
    REFUNDED("12", "已退款");

    private final String code;
    private final String message;

    OrderStatus(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public static OrderStatus getStatusByCode(String code) {
        for (OrderStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown order status: " + code);
    }
}
