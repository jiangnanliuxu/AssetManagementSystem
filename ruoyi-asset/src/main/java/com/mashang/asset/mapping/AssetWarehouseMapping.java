package com.mashang.asset.mapping;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetWarehouse;
import com.mashang.asset.domain.parameter.AssWarehouseAddParameter;
import com.mashang.asset.domain.parameter.AssWarehouseUpdateParameter;
import com.mashang.asset.domain.query.AssetWarehouseNameQuety;
import com.mashang.asset.domain.vo.AssetWarehouseListVo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AssetWarehouseMapping {

    AssetWarehouseMapping INSTANCE = Mappers.getMapper(AssetWarehouseMapping.class);
    //仓库分页查询转实体
    Page<AssetWarehouseListVo> toPage(Page<AssetWarehouse> assetWarehouses);
    //仓库新增转实体
    AssetWarehouse toCreate(AssWarehouseAddParameter assWarehouseAddParameter);
    //仓库修改转实体
    AssetWarehouse toUpdate(AssWarehouseUpdateParameter assWarehouseUpdateParameter);

    // 仓库实体转名称（在AssetCategoryController里使用）
    List<AssetWarehouseNameQuety> toNames(List<AssetWarehouse>  assetWarehouses);

}
