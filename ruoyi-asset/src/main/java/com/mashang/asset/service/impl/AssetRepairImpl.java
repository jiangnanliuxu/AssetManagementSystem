package com.mashang.asset.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.asset.domain.entity.AssetRepair;
import com.mashang.asset.mapper.AssetRepairMapper;
import com.mashang.asset.service.IAssetRepairService;
import org.springframework.stereotype.Service;

@Service
public class AssetRepairImpl extends ServiceImpl<AssetRepairMapper, AssetRepair>
        implements IAssetRepairService {
}
