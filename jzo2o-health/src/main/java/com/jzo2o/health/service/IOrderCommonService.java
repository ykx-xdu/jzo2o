package com.jzo2o.health.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jzo2o.health.model.OrderUpdateStatusDTO;
import com.jzo2o.health.model.domain.Orders;

/**
 * <p>
 * 订单表 服务类
 * </p>
 *
 * @author itcast
 * @since 2023-08-02
 */
public interface IOrderCommonService extends IService<Orders> {
    /**
     * 更新指定id订单的状态
     */
    Boolean updateStatus(OrderUpdateStatusDTO orderUpdateStatusReqDTO);
}