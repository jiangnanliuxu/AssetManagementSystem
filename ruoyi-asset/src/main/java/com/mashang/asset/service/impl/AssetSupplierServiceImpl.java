package com.mashang.asset.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.asset.domain.entity.AssetSupplier;
import com.mashang.asset.mapper.AssetSupplierMapper;
import com.mashang.asset.service.IAssetSupplierService;
import org.springframework.stereotype.Service;

@Service
public class AssetSupplierServiceImpl extends ServiceImpl<AssetSupplierMapper, AssetSupplier>
        implements IAssetSupplierService {
}
