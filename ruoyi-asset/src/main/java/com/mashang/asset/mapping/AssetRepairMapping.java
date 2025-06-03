package com.mashang.asset.mapping;

import com.mashang.asset.domain.entity.AssetRepair;
import com.mashang.asset.domain.vo.AssetRepairDetailVo;
import com.mashang.asset.domain.vo.AssetRepairLIstVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AssetRepairMapping {
    AssetRepairMapping INSTANCE = Mappers.getMapper(AssetRepairMapping.class);
     //查询到的实体转给前端的参数  资产维修列表
    List<AssetRepairLIstVo> toAssetRepairLIstVo(List<AssetRepair>  assetRepair);
    //查询到的数据库实体转给前端的参数   资产维修信息详细
    AssetRepairDetailVo toAssetRepairDetailVo(AssetRepair assetRepair);
}
