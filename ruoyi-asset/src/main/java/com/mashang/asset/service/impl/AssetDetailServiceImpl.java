package com.mashang.asset.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.asset.domain.entity.AssetDetail;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.entity.AssetRepair;
import com.mashang.asset.mapper.AssetDetailMapper;
import com.mashang.asset.mapper.AssetPurchaseMapper;
import com.mashang.asset.mapper.AssetRepairMapper;
import com.mashang.asset.service.IAssetDetailService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AssetDetailServiceImpl extends ServiceImpl<AssetDetailMapper, AssetDetail>
        implements IAssetDetailService {
    @Autowired
    private AssetDetailMapper assetDetailMapper;

    @Autowired
    private AssetRepairMapper  assetRepairMapper;

    @Autowired
    private AssetPurchaseMapper assetPurchaseMapper;

    @Override
    public int assetDetailRepair(Long detailId) {
        AssetDetail assetDetail = assetDetailMapper.selectById(detailId);
        AssetRepair  assetRepair = new AssetRepair();
        assetRepair.setAssetId("BZ"+DateUtils.getDate()+ SecurityUtils.getUsername());
        assetRepair.setAssetName(assetDetail.getAssetName());
        assetRepair.setAssetCategory("按人出库");
        assetRepair.setAssetPurchaseId(assetDetail.getAssetPurchaseId());
        assetRepair.setAssetWarehouse(
                assetPurchaseMapper.selectById(assetDetail.getAssetPurchaseId()).getDefaultRepository());
        assetRepair.setRepairUserId(SecurityUtils.getUserId());
        assetRepair.setRepairUser(SecurityUtils.getUsername());
       return assetRepairMapper.insert(assetRepair);
    }
}
