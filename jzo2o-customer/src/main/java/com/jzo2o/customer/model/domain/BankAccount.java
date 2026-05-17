package com.jzo2o.customer.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 服务人员/机构银行账号
 * </p>
 *
 * @author JIAN
 * @since 2024-08-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("bank_account")
public class BankAccount implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 服务人员/机构id
     */
    @TableId(value = "id", type = IdType.NONE)
    private Long id;

    /**
     * 类型，2：服务人员，3：服务机构
     */
    @TableField("type")
    private Integer type;

    /**
     * 户名
     */
    @TableField("name")
    private String name;

    /**
     * 省份
     */
    @TableField("province")
    private String province;

    /**
     * 市级
     */
    @TableField("city")
    private String city;

    /**
     * 区/县
     */
    @TableField("district")
    private String district;

    /**
     * 银行名称
     */
    @TableField("bank_name")
    private String bankName;

    /**
     * 银行网点
     */
    @TableField("branch")
    private String branch;

    /**
     * 银行卡号
     */
    @TableField("account")
    private String account;

    /**
     * 开户证明
     */
    @TableField("account_certification")
    private String accountCertification;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    private LocalDateTime updateTime;
}