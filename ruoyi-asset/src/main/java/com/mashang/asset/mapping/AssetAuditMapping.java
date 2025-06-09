package com.mashang.asset.mapping;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetAudit;
import com.mashang.asset.domain.entity.AssetCategory;
import com.mashang.asset.domain.vo.AssetAuditListVo;
import com.mashang.asset.domain.vo.AssetCategoryListVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AssetAuditMapping {

    AssetAuditMapping INSTANCE = Mappers.getMapper(AssetAuditMapping.class);

    Page<AssetAuditListVo> toPage(Page<AssetAudit> assetAuditPage);

}
