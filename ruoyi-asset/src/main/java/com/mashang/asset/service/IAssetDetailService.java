package com.mashang.asset.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.asset.domain.entity.AssetDetail;
import org.springframework.web.bind.annotation.PathVariable;

public interface IAssetDetailService extends IService<AssetDetail> {
    int assetDetailRepair(Long detailId);
}
