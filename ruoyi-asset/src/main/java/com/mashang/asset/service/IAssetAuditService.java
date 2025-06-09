package com.mashang.asset.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.asset.domain.entity.AssetAudit;
import com.mashang.asset.domain.parameter.AssetAuditCreateParameter;

public interface IAssetAuditService extends IService<AssetAudit> {

    int auditPurchase(AssetAuditCreateParameter assetAuditCreateParameter);

}
