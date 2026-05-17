package com.jzo2o.customer.controller.agency;

import com.jzo2o.customer.model.dto.request.AgencyCertificationAuditAddReqDTO;
import com.jzo2o.customer.model.dto.response.RejectReasonResDTO;
import com.jzo2o.customer.service.ICertificationAuditService;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author JIAN
 */
@RestController("agencyCertificationAuditController")
@RequestMapping("/agency/agency-certification-audit")
@Api(tags = "机构端 - 认证相关接口")
public class CertificationAuditController {
    @Resource
    private ICertificationAuditService certificationAuditService;

    /**
     * 提交认证信息
     */
    @PostMapping
    public void addCertificationInfo(@RequestBody AgencyCertificationAuditAddReqDTO agencyCertificationAuditAddReqDTO) {
        certificationAuditService.addCertificationInfoForAgency(agencyCertificationAuditAddReqDTO);
    }

    /**
     * 查询当前用户最新的拒绝原因
     */
    @GetMapping("/rejectReason")
    public RejectReasonResDTO getLatestRejectReason() {
        return certificationAuditService.getLatestRejectReason();
    }
}