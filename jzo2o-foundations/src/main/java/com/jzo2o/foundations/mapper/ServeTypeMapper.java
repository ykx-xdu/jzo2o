package com.jzo2o.foundations.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jzo2o.foundations.model.domain.ServeType;
import com.jzo2o.foundations.model.dto.response.ServeAggregationTypeSimpleResDTO;

import java.util.List;

/**
 * <p>
 * 服务类型表 Mapper 接口
 * </p>
 *
 * @author itcast
 * @since 2023-07-03
 */
public interface ServeTypeMapper extends BaseMapper<ServeType> {
    /**
     * 根据区域id查询简略列表
     */
    List<ServeAggregationTypeSimpleResDTO> getServeTypeListByRegionId(Long regionId);
}