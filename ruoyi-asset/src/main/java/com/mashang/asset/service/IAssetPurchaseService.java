package com.mashang.asset.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.parameter.AssetPurchaseAddParameter;
import com.mashang.asset.domain.parameter.AssetPurchaseListParameter;
import com.mashang.asset.domain.parameter.AssetPurchaseSupplierListParameter;
import com.mashang.asset.domain.parameter.AssetWarehouseUnitListParameter;

import java.util.List;

public interface IAssetPurchaseService extends IService<AssetPurchase> {

    //新增资产采购
    int addAssetPurchase(AssetPurchaseAddParameter assetPurchaseAddParameter);
    //导入供应商信息
    List<AssetPurchaseSupplierListParameter>  page(List<String> supplierName);
    //查询计量单位以及仓库名称列表
    List<AssetWarehouseUnitListParameter> pageName(List<String> unitName,List<String> warehouseName);

    //分页查询资产信息
    Page<AssetPurchaseListParameter> toPage(String assetName,Integer pageNum,Integer pageSize);
    //提交审核信息
    int submitForReview(List<Long> assetPurchaseId);
    //资产入库信息
    int toStorage(Long assetPurchaseId);
}
