package com.jzo2o.health.constant;

/**
 * 支付相关常量
 *
 * @author itcast
 * @create 2023/11/7 17:46
 **/
public class RedisConstants {
    /**
     * 用户端订单滚动分页查询
     */
    public static final String ORDER_PAGE_QUERY = "HEALTH:ORDERS:PAGE_QUERY:PAGE_%s";

    /**
     * 用户端下单订单号生成器
     */
    public static final String ORDER_ID_GENERATOR = "HEALTH:ORDERS:GENERATOR";
}