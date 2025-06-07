package com.mashang.asset.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.parameter.AssetPurchaseAddParameter;
import com.mashang.asset.domain.parameter.AssetPurchaseListParameter;
import com.mashang.asset.domain.parameter.AssetPurchaseSupplierListParameter;

import java.util.List;

public interface IAssetPurchaseService extends IService<AssetPurchase> {

    int addAssetPurchase(AssetPurchaseAddParameter assetPurchaseAddParameter);

    AssetPurchaseSupplierListParameter page(String supplierName);

    Page<AssetPurchaseListParameter> toPage(String assetName,Integer pageNum,Integer pageSize);

    int submitForReview(List<Long> assetPurchaseId);

    int toStorage(Long assetPurchaseId);
}
