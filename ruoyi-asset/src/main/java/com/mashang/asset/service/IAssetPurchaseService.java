package com.mashang.asset.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.parameter.AssetPurchaseAddParameter;
import com.mashang.asset.domain.parameter.AssetPurchaseSupplierListParameter;

public interface IAssetPurchaseService extends IService<AssetPurchase> {

    int addAssetPurchase(AssetPurchaseAddParameter assetPurchaseAddParameter);

    Page<AssetPurchaseSupplierListParameter> page(Long supplierId,Integer pageNum, Integer pageSize);

}
