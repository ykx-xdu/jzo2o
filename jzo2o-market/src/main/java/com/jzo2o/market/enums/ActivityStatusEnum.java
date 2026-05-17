package com.jzo2o.market.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 活动状态枚举类
 * @author JIAN
 */
@Getter
@AllArgsConstructor
public enum ActivityStatusEnum {
    NO_DISTRIBUTE(1, "待生效"),
    DISTRIBUTING(2, "进行中"),
    LOSE_EFFICACY(3, "已失效"),
    VOIDED(4, "作废");

    @EnumValue
    @JsonValue
    private int status;
    private String name;

    public boolean equals(Integer status) {
        return status != null && this.status == status;
    }
}