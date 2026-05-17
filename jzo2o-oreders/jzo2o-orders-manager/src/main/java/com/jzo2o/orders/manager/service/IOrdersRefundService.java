package com.jzo2o.orders.manager.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jzo2o.orders.base.model.domain.OrdersRefund;
import com.jzo2o.orders.manager.model.dto.OrderCancelDTO;

import java.util.List;

/**
 * <p>
 * 订单退款表 服务类
 * </p>
 *
 * @author itcast
 * @since 2023-09-07
 */
public interface IOrdersRefundService extends IService<OrdersRefund> {

    /**
     * 查询指定数量的退款订单
     *
     * @param count 数量
     */
    List<OrdersRefund> queryRefundOrderListByCount(Integer count);

    /**
     * 保存退款记录信息
     * <br/><b>仅供内部使用!!!</b>
     */
    boolean saveRefundInfo(OrderCancelDTO orderRefundInfo);

    /**
     * 通过订单退款信息退款(内部无校验)
     * <br/><b>仅供内部使用!!!</b>
     */
    void refundOrderByRefundRecord(OrdersRefund refundRecord);
}