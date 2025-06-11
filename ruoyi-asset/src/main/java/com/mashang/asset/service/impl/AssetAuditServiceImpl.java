package com.mashang.asset.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.asset.domain.entity.AssetAudit;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.parameter.AssetAuditCreateParameter;
import com.mashang.asset.mapper.AssetAuditMapper;
import com.mashang.asset.mapper.AssetPurchaseMapper;
import com.mashang.asset.service.IAssetAuditService;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AssetAuditServiceImpl extends ServiceImpl<AssetAuditMapper, AssetAudit>
        implements IAssetAuditService {

    @Autowired
    private AssetAuditMapper assetAuditMapper;

    @Autowired
    private AssetPurchaseMapper assetPurchaseMapper;

    @Override
    public int auditPurchase(AssetAuditCreateParameter assetAuditCreateParameter) {

        AssetAudit assetAudit = new AssetAudit();
        assetAudit.setAssetPurchaseId(assetAuditCreateParameter.getAssetPurchaseId());
        assetAudit.setOpinion(assetAuditCreateParameter.getOpinion());
        assetAudit.setReviewId(SecurityUtils.getUserId());
        assetAudit.setAuditStatus(assetAuditCreateParameter.getAuditStatus());

        // 新增采购审批表
        assetAuditMapper.insert(assetAudit);


        // 更新资产采购审核状态
        AssetPurchase assetPurchase1 = assetPurchaseMapper.selectById(assetAuditCreateParameter.getAssetPurchaseId());
        assetPurchase1.setAuditStatus(assetAuditCreateParameter.getAuditStatus());
        assetPurchase1.setStorageStatus(assetAuditCreateParameter.getStorageStatus());
        assetPurchase1.setOpinion(assetAuditCreateParameter.getOpinion()); //审核结果
//        if (assetAuditCreateParameter.getOpinion() == "1"){
//            assetPurchase1.setStorageStatus(0L);
//        }

        return assetPurchaseMapper.updateById(assetPurchase1);

    }
}
