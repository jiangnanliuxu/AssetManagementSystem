package com.mashang.asset.mapping;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetWarehouse;
import com.mashang.asset.domain.parameter.AssWarehouseAddParameter;
import com.mashang.asset.domain.vo.AssetWarehouseListVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AssetWarehouseMapping {

    AssetWarehouseMapping INSTANCE = Mappers.getMapper(AssetWarehouseMapping.class);

    Page<AssetWarehouseListVo> toPage(Page<AssetWarehouse> assetWarehouses);

    AssetWarehouse toCreate(AssWarehouseAddParameter assWarehouseAddParameter);

}
