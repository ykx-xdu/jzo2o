package com.jzo2o.api.market.dto.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@ApiModel("优惠券使用返回信息模型")
@NoArgsConstructor
@AllArgsConstructor
public class CouponUseResDTO {
    @ApiModelProperty("优惠金额")
    private BigDecimal discountAmount;
}