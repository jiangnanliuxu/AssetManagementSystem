package com.mashang.asset.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.parameter.AssetPurchaseAddParameter;
import com.mashang.asset.domain.parameter.AssetPurchaseSupplierListParameter;
import io.lettuce.core.dynamic.annotation.Param;

import java.util.List;

public interface AssetPurchaseMapper extends BaseMapper<AssetPurchase> {

    int insertPurchase(List<AssetPurchaseAddParameter> assetPurchaseAddParameter);

    //导入供应商信息
    List<AssetPurchaseSupplierListParameter> page(@Param("supplierId")Long supplierId);

}
