package com.mashang.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetDetail;
import com.mashang.asset.domain.entity.AssetOperation;
import com.mashang.asset.domain.entity.AssetUnit;
import com.mashang.asset.domain.vo.AssetDetailListVo;
import com.mashang.asset.domain.vo.AssetUnitListVo;
import com.mashang.asset.mapping.AssetDetailMapping;
import com.mashang.asset.mapping.AssetUnitMapping;
import com.mashang.asset.service.IAssetDetailService;
import com.mashang.asset.service.IAssetOprationService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "资产运维")
@RestController
@RequestMapping("/operation")
public class AssetOperationController extends BaseController {

    @Autowired
    private IAssetOprationService assetOprationService;

    @Autowired
    private IAssetDetailService assetDetailService;

    // 因为资产运维首页和资产明细相同，所以我直接照搬了资产运维的列表信息详情接口
    @ApiOperation("资产详情列表")
    @GetMapping("/list")
    public TableDataInfo<AssetDetailListVo> assetDetailList(@Validated String assetName) {
        LambdaQueryWrapper<AssetDetail> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotEmpty(assetName), AssetDetail::getAssetName, assetName);
        queryWrapper.orderByDesc(AssetDetail::getCreateTime);
        startPage();
        return getDataTable(AssetDetailMapping.INSTANCE.toAssetDetailListVo(assetDetailService.list(queryWrapper)));
    }

}
