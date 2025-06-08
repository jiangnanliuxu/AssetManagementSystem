package com.mashang.asset.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.asset.domain.entity.AssetOperation;
import com.mashang.asset.mapper.AssetOperationMapper;
import com.mashang.asset.service.IAssetOprationService;
import org.springframework.stereotype.Service;

@Service
public class AssetOperationImpl extends ServiceImpl<AssetOperationMapper, AssetOperation>
        implements IAssetOprationService {
}
