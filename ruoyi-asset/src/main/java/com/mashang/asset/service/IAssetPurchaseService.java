package com.mashang.asset.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.parameter.*;

import java.util.List;

public interface IAssetPurchaseService extends IService<AssetPurchase> {

    //新增资产采购
    int addAssetPurchase(AssetPurchaseAddParameter assetPurchaseAddParameter);

    //导入供应商信息
    List<AssetPurchaseSupplierListParameter>  page(List<String> supplierName);

    //查询仓库名称列表
    List<AssetWarehouseUnitListParameter> pageWarehouseName(List<String> warehouseName);

    //查询计量单位名称列表
    List<AssetWarehouseUnitListParameter> pageUnitName(List<String> unitName);

    //分页查询资产信息
    Page<AssetPurchaseListParameter> toPage(String assetName,Integer pageNum,Integer pageSize);

    //提交，审核，入库状态信息查询
    int submitForReview(List<Long> assetPurchaseId);

    //资产入库信息
    int toStorage(AssetStorageInfo storageInfo);

}
