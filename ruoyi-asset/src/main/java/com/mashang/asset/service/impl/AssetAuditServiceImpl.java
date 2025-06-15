package com.mashang.asset.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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
import org.springframework.transaction.annotation.Transactional;

@Service
public class AssetAuditServiceImpl extends ServiceImpl<AssetAuditMapper, AssetAudit>
        implements IAssetAuditService {

    @Autowired
    private AssetAuditMapper assetAuditMapper;

    @Autowired
    private AssetPurchaseMapper assetPurchaseMapper;

    @Override
    @Transactional
    public int auditPurchase(AssetAuditCreateParameter assetAuditCreateParameter) {



        AssetPurchase assetPurchase = assetPurchaseMapper.selectById(assetAuditCreateParameter.getAssetPurchaseId());
        if (assetPurchase == null) {
            throw new IllegalArgumentException("采购记录不存在，请检查采购ID！");
        }

        // 校验 auditStatus 必须为 1
        if (!assetAuditCreateParameter.getAuditStatus().equals(1L)) {
            throw new IllegalArgumentException("审核状态必须为1（已审核）");
        }

        // 校验 opinion 必须为 2 或 3
        if (!assetAuditCreateParameter.getOpinion().equals(2L)
                && !assetAuditCreateParameter.getOpinion().equals(3L)) {
            throw new IllegalArgumentException("审核意见必须为2或3，请重新输入");
        }

        // 创建审批表属性
        AssetAudit assetAudit = new AssetAudit();
        assetAudit.setAssetPurchaseId(assetAuditCreateParameter.getAssetPurchaseId());
        assetAudit.setOpinion(assetAuditCreateParameter.getOpinion());
        assetAudit.setReviewId(SecurityUtils.getUserId());
        assetAudit.setAuditStatus(assetAuditCreateParameter.getAuditStatus());
        assetAudit.setAssetPurchaseId(assetAuditCreateParameter.getAssetPurchaseId());

        // 将AssetPurchase的属性赋值给AssetAudit
        assetAudit.setAssetName(assetPurchase.getAssetName());
        assetAudit.setPrice(assetPurchase.getPurchasePrice());
        assetAudit.setQuantity(assetPurchase.getPurchaseQuantity());
        assetAudit.setModel(assetPurchase.getModel());
        assetAudit.setSpecification(assetPurchase.getSpecification());
        assetAudit.setStorageStatus(assetPurchase.getStorageStatus());
        // 新增采购审批表
        assetAuditMapper.insert(assetAudit);




        // 更新资产采购审核状态
        AssetPurchase assetPurchase1 = assetPurchaseMapper.selectById(assetAuditCreateParameter.getAssetPurchaseId());
        assetPurchase1.setAuditStatus(assetAuditCreateParameter.getAuditStatus());
        assetPurchase1.setOpinion(assetAuditCreateParameter.getOpinion()); //审核结果


        return assetPurchaseMapper.updateById(assetPurchase1);

    }
}
