package com.jzo2o.health.constant;

import com.jzo2o.common.constants.MqConstants;

/**
 * 即刻体检MQ常量
 * @author JIAN
 */
public interface HealthMqConstants extends MqConstants {
    interface Exchanges extends MqConstants.Exchanges {
        String HEALTH_ORDER = "health.exchange.topic.order";
    }

    interface Queues extends MqConstants.Queues {
        String DELAY_IN = "health.queue.orders.delay.in";
        String DELAY_OUT = "health.queue.orders.delay.out";
    }

    interface RoutingKeys extends MqConstants.RoutingKeys {
        String ORDER_OVERTIME_IN = "order.overtime.in";
        String ORDER_OVERTIME_OUT = "order.overtime.out";
    }
}