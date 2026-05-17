package com.jzo2o.market.service;

import com.jzo2o.api.market.dto.request.CouponUseReqDTO;
import com.jzo2o.api.market.dto.response.CouponUseResDTO;
import com.jzo2o.market.model.domain.CouponWriteOff;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 优惠券核销表 服务类
 * </p>
 * @author itcast
 * @since 2023-09-22
 */
public interface ICouponWriteOffService extends IService<CouponWriteOff> {
    /**
     * 核销指定的优惠卷并返回优惠金额
     */
    CouponUseResDTO use(CouponUseReqDTO couponUseReqDTO);
}