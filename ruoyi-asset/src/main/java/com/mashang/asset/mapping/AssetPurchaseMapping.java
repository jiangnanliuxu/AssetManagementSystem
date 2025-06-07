package com.mashang.asset.mapping;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.parameter.AssetPurchaseListParameter;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AssetPurchaseMapping {

    AssetPurchaseMapping INSTANCE = Mappers.getMapper(AssetPurchaseMapping.class);



}
