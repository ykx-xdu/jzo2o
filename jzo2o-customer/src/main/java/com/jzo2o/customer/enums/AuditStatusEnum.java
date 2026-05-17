package com.jzo2o.customer.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 审核状态枚举类
 * @author JIAN
 */
@Getter
@AllArgsConstructor
public enum AuditStatusEnum {
    UNAUDITED(0, "未审核"),
    AUDITED(1, "已审核");

    /**
     * 状态值
     */
    private final int status;

    /**
     * 描述
     */
    private final String description;
}