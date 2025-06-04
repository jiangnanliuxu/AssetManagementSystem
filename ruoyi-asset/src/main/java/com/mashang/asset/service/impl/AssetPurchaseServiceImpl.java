package com.mashang.asset.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.mapper.AssetPurchaseMapper;
import com.mashang.asset.service.IAssetPurchaseService;
import org.springframework.stereotype.Service;

@Service
public class AssetPurchaseServiceImpl extends ServiceImpl<AssetPurchaseMapper, AssetPurchase>
        implements IAssetPurchaseService {
}
