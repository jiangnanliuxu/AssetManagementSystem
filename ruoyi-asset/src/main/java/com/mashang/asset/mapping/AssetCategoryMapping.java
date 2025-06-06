package com.mashang.asset.mapping;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetCategory;
import com.mashang.asset.domain.entity.AssetUnit;
import com.mashang.asset.domain.parameter.AssetCategoryAddParameter;
import com.mashang.asset.domain.parameter.AssetCategoryUpdateParameter;
import com.mashang.asset.domain.query.AssetCategoryStatusQuery;
import com.mashang.asset.domain.query.AssetUnitNameQuety;
import com.mashang.asset.domain.vo.AssetCategoryListVo;
import com.mashang.asset.domain.vo.AssetUnitListVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AssetCategoryMapping {

    AssetCategoryMapping INSTANCE = Mappers.getMapper(AssetCategoryMapping.class);

    Page<AssetCategoryListVo> toPage(Page<AssetCategory> categoryPage);

    // 品类新增转实体
    AssetCategory toAdd(AssetCategoryAddParameter assetCategoryAddParameter);

    // 品类编辑转实体
    AssetCategory toUpdate(AssetCategoryUpdateParameter assetCategoryUpdateParameter);

    // 品类列表转状态
    List<AssetCategoryStatusQuery> toStatus(List<AssetCategory> assetCategories);

}
