package com.mashang.asset.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.asset.domain.entity.AssetUnit;
import com.mashang.asset.mapper.AssetUnitMapper;
import com.mashang.asset.service.IAssetUnitService;
import org.springframework.stereotype.Service;

@Service
public class AssetUnitServiceImpl extends ServiceImpl<AssetUnitMapper, AssetUnit>
        implements IAssetUnitService {
}
