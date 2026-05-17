package com.jzo2o.customer.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 描述用户地址的默认状态
 * @author JIAN
 */
@AllArgsConstructor
@Getter
public enum AddressDefaultStatusEnum {
    DEFAULT(1), NONE_DEFAULT(0);
    private final int status;
}