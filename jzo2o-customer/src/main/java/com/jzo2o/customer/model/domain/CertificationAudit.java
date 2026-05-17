package com.jzo2o.customer.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 服务人员/机构认证流水表
 * </p>
 * @author JIAN
 * @since 2024-08-30
 */
@Data
@Builder
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("certification_audit")
public class CertificationAudit implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 流水表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 服务人员/机构id
     */
    private Long serveProviderId;

    /**
     * 类型，2：服务人员，3：服务机构
     */
    private Integer serveProviderType;

    /**
     * 服务人员/机构法人姓名
     */
    private String name;

    /**
     * 服务人员/机构法人身份证号
     */
    private String idCardNo;

    /**
     * 服务人员身份证正面
     */
    private String frontImg;

    /**
     * 服务人员身份证反面
     */
    private String backImg;

    /**
     * 服务人员认证材料
     */
    private String certificationMaterial;

    /**
     * 机构名称
     */
    private String institutionName;

    /**
     * 机构统一社会信用代码
     */
    private String idNumber;

    /**
     * 机构营业执照
     */
    private String businessLicense;

    /**
     * 审核状态，0：未审核，1：已审核
     */
    private Integer auditStatus;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

    /**
     * 审核人员id(运营端)
     */
    private Long auditorId;

    /**
     * 审核人员姓名(运营端)
     */
    private String auditorName;

    /**
     * 认证状态，1：认证中，2：认证成功，3: 认证失败
     */
    private Integer certificationStatus;

    /**
     * 认证拒绝原因
     */
    private String rejectReason;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}