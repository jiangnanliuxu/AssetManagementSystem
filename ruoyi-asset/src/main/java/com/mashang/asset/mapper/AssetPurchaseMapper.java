package com.mashang.asset.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.parameter.*;
import com.mashang.asset.domain.query.PurchaseStatus;
import io.lettuce.core.dynamic.annotation.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssetPurchaseMapper extends BaseMapper<AssetPurchase> {

    //新增资产信息
    int insertPurchase(List<AssetPurchaseAddParameter> assetPurchaseAddParameter);

    //导入供应商信息
    List<AssetPurchaseSupplierListParameter> page(List<String> supplierNames);

    //查询仓库名称列表
    List<AssetWarehouseUnitListParameter> pageWarehouseName(List<String> warehouseName);
    //查询计量单位名称列表
    List<AssetWarehouseUnitListParameter> pageUnitName(List<String> unitName);

    //分页查询资产信息
    List<AssetPurchaseListParameter> toPage(@Param("assetName")String assetName);

    //批量更新提交状态
    int batchUpdateSubmitStatus(@Param("purchaseId") List<Long> assetPurchaseId,
                                @Param("submitStatus") Long submitStatus);

    //批量更新提交状态查询
    List<Long> selectValidIds(List<Long> assetPurchaseId);

    //检查采购项状态
    List<AssetPurchase> selectSubmitStatus(List<Long> assetPurchaseId);

    // 更新入库信息
    int updateStorageStatus(AssetStorageInfo assetStorageInfo);
    //入库查询id
    AssetStorageInfo selectStatusById(Long assetPurchaseId);

}


