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
import org.springframework.transaction.annotation.Transactional;

import static com.ruoyi.common.constant.Constants.*;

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
    @Transactional
    public int assetDetailRepair(Long detailId) {
        AssetDetail assetDetail = assetDetailMapper.selectById(detailId);
        AssetRepair  assetRepair = new AssetRepair();
        assetRepair.setAssetId(ASSET_ID_PREFIX+DateUtils.getDate()+ SecurityUtils.getUsername());
        assetRepair.setAssetName(assetDetail.getAssetName());

        if (assetDetail.getOutboundStatus().equals(ASSET_OUTBOUND_YES)) {
            assetRepair.setAssetCategory(ASSET_CATEGORY_OUTBOUND);
        }


        assetRepair.setAssetPurchaseId(assetDetail.getAssetPurchaseId());
        assetRepair.setAssetWarehouse(
                assetPurchaseMapper.selectById(assetDetail.getAssetPurchaseId()).getDefaultRepository());
        assetRepair.setRepairUserId(SecurityUtils.getUserId());
        assetRepair.setRepairUser(SecurityUtils.getUsername());
       return assetRepairMapper.insert(assetRepair);
    }
}
