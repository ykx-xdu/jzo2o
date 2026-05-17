package com.jzo2o.customer.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jzo2o.api.customer.dto.response.AddressBookResDTO;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.customer.model.domain.AddressBook;
import com.jzo2o.customer.model.dto.request.AddressBookPageQueryReqDTO;
import com.jzo2o.customer.model.dto.request.AddressBookUpsertReqDTO;

import java.util.List;

/**
 * <p>
 * 地址薄 服务类
 * </p>
 * @author itcast
 * @since 2023-07-06
 */
public interface IAddressBookService extends IService<AddressBook> {

    /**
     * 根据用户id和城市编码获取地址
     * @param userId   用户id
     * @param cityCode 城市编码
     * @return 地址编码
     */
    List<AddressBookResDTO> getByUserIdAndCity(Long userId, String cityCode);

    /**
     * 增加地址信息
     */
    void insert(AddressBookUpsertReqDTO addressBookUpsertReqDTO);

    /**
     * 查询地址信息
     */
    PageResult<AddressBook> page(AddressBookPageQueryReqDTO addressBookPageQueryReqDTO);

    /**
     * 修改地址信息
     */
    void updateById(Long id, AddressBookUpsertReqDTO addressBookUpsertReqDTO);

    /**
     * 修改默认地址
     */
    void updateDefault(Long id, int flag);

    /**
     * 获取用户默认地址
     */
    AddressBook getDefaultAddress();
}