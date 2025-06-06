package com.mashang.asset.mapping;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetUnit;
import com.mashang.asset.domain.parameter.AssetUnitCreateParameter;
import com.mashang.asset.domain.parameter.AssetUnitUpdateParameter;
import com.mashang.asset.domain.query.AssetUnitNameQuety;
import com.mashang.asset.domain.vo.AssetUnitListVo;
import com.mashang.asset.domain.query.AssetUnitStatusQuery;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AssetUnitMapping {

    AssetUnitMapping INSTANCE = Mappers.getMapper(AssetUnitMapping.class);

    Page<AssetUnitListVo> toPage(Page<AssetUnit> unitPage);

    // 单位新增转实体
    AssetUnit toCreate(AssetUnitCreateParameter assetUnitCreateParameter);

    // 单位编辑转实体
    @Mapping(source = "unitId", target = "unitId")
    AssetUnit toUpdate(AssetUnitUpdateParameter assetUnitUpdateParameter);

    // 单位列表转状态
    List<AssetUnitStatusQuery> toStatus(List<AssetUnit> assetUnits);

    // 单位列表转名称
    List<AssetUnitNameQuety> toName(List<AssetUnit> assetUnits);


}
