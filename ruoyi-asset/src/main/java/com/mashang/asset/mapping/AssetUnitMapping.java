package com.mashang.asset.mapping;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetUnit;
import com.mashang.asset.domain.parameter.AssetUnitCreateParameter;
import com.mashang.asset.domain.vo.AssetUnitListVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AssetUnitMapping {

    AssetUnitMapping INSTANCE = Mappers.getMapper(AssetUnitMapping.class);

    Page<AssetUnitListVo> toPage(Page<AssetUnit> unitPage);

    AssetUnit toCreate(AssetUnitCreateParameter assetUnitCreateParameter);

}
