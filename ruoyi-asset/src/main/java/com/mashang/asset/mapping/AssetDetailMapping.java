package com.mashang.asset.mapping;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetDetail;
import com.mashang.asset.domain.entity.AssetUnit;
import com.mashang.asset.domain.vo.AssetDetailListVo;
import com.mashang.asset.domain.vo.AssetUnitListVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AssetDetailMapping {
    AssetDetailMapping INSTANCE = Mappers.getMapper(AssetDetailMapping.class);

    //将查询到的数据库实体类型转化为前端所需要的类型  资产详情列表
    List<AssetDetailListVo> toAssetDetailListVo(List<AssetDetail> parameter);

    Page<AssetDetailListVo> toPage(Page<AssetDetail> assetDetailPage);
}
