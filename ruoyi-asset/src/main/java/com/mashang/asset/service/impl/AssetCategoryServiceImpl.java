package com.mashang.asset.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.asset.domain.entity.AssetCategory;
import com.mashang.asset.mapper.AssetCategoryMapper;
import com.mashang.asset.service.IAssetCategoryService;
import org.springframework.stereotype.Service;

@Service
public class AssetCategoryServiceImpl extends ServiceImpl<AssetCategoryMapper, AssetCategory>
        implements IAssetCategoryService {
}
