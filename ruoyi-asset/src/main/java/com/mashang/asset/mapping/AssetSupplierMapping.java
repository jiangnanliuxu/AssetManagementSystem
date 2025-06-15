package com.mashang.asset.mapping;

import com.mashang.asset.domain.entity.AssetSupplier;
import com.mashang.asset.domain.entity.AssetWarehouse;
import com.mashang.asset.domain.parameter.AssetSupplierAddParameter;
import com.mashang.asset.domain.parameter.AssetSupplierUpdateParameter;
import com.mashang.asset.domain.query.AssetSupplierNameQuery;
import com.mashang.asset.domain.query.AssetWarehouseNameQuety;
import com.mashang.asset.domain.vo.AssetSupplierDetailVo;
import com.mashang.asset.domain.vo.AssetSupplierLIstVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AssetSupplierMapping {
    AssetSupplierMapping INSTANCE = Mappers.getMapper(AssetSupplierMapping.class);

    //前端接受的参数转数据库实体  供应商添加
    AssetSupplier toAssetSupplier(AssetSupplierAddParameter parameter);

    //前端接受的参数转数据库实体  供应商编辑
    AssetSupplier toAssetSupplier(AssetSupplierUpdateParameter parameter);

    //数据库查询到的实体转前端返回类型 供应商详细
    AssetSupplierDetailVo toAssetSupplierDetailVo(AssetSupplier parameter);

    //查询列表转为前端需要参数  供应商列表查找
    List<AssetSupplierLIstVo> toAssetSupplierLIstVo(List<AssetSupplier> parameter);

    // 供应商实体转名称（在AssetCategoryController里使用）
    List<AssetSupplierNameQuery> toNames(List<AssetSupplier>  assetWarehouses);

}
