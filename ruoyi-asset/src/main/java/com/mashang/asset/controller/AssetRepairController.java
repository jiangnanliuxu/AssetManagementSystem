package com.mashang.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.asset.domain.entity.AssetRepair;
import com.mashang.asset.domain.vo.AssetRepairLIstVo;
import com.mashang.asset.mapping.AssetRepairMapping;
import com.mashang.asset.service.IAssetRepairService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "资产维修")
@RestController
@RequestMapping("/repair")
public class AssetRepairController extends BaseController {
    @Autowired
    private IAssetRepairService assetRepairService;

    @ApiOperation("资产维修列表")
    @GetMapping("/list")
    public TableDataInfo<AssetRepairLIstVo> assetRepairList(String assetName){
        LambdaQueryWrapper<AssetRepair> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotEmpty(assetName), AssetRepair::getAssetName, assetName);
        startPage();
        return getDataTable(AssetRepairMapping.INSTANCE.toAssetRepairLIstVo(assetRepairService.list(queryWrapper)));
    }

    @ApiOperation("资产维修信息详细")
    @GetMapping("/detail/{repairId}")
    public R assetRepairDetail(@PathVariable Long repairId){
        return R.ok(AssetRepairMapping.INSTANCE.toAssetRepairDetailVo(assetRepairService.getById(repairId)));
    }
}
