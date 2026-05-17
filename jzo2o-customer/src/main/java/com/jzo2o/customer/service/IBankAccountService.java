package com.jzo2o.customer.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jzo2o.customer.model.domain.BankAccount;
import com.jzo2o.customer.model.dto.request.BankAccountUpsertReqDTO;
import com.jzo2o.customer.model.dto.response.BankAccountResDTO;

/**
 * <p>
 * 服务人员/机构银行账号 服务类
 * </p>
 *
 * @author JIAN
 * @since 2024-08-29
 */
public interface IBankAccountService extends IService<BankAccount> {
    /**
     * 新增/更新银行账户
     */
    void upsertBankAccount(BankAccountUpsertReqDTO bankAccountUpsertReqDTO);

    /**
     * 获取当前用户的银行账户
     */
    BankAccountResDTO getCurrentUserBankAccount();
}