package com.mashang.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.asset.domain.entity.AssetDetail;
import com.mashang.asset.domain.entity.AssetRepair;
import com.mashang.asset.domain.entity.AssetSupplier;
import com.mashang.asset.domain.parameter.AssetDetailBandParameter;
import com.mashang.asset.domain.vo.AssetDetailListVo;
import com.mashang.asset.mapping.AssetDetailMapping;
import com.mashang.asset.service.IAssetDetailService;
import com.mashang.asset.service.IAssetRepairService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ruoyi.common.constant.Constants.ASSET_CATEGORY_OUTBOUND;
import static com.ruoyi.common.constant.Constants.ASSET_OUTBOUND_YES;

@Api(tags = "资产详情")
@RestController
@RequestMapping("/detail")
public class AssetDetailController extends BaseController {
    @Autowired
    private IAssetDetailService assetDetailService;

    @Autowired
    private IAssetRepairService assetRepairService;

    @ApiOperation("资产详情列表")
    @GetMapping("/list")
    public TableDataInfo<AssetDetailListVo> assetDetailList(@Validated String assetName) {
        LambdaQueryWrapper<AssetDetail> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotEmpty(assetName), AssetDetail::getAssetName, assetName);
        queryWrapper.orderByDesc(AssetDetail::getCreateTime);
        startPage();
        return getDataTable(AssetDetailMapping.INSTANCE.toAssetDetailListVo(assetDetailService.list(queryWrapper)));
    }

    @ApiOperation("资产详情出库")
    @PostMapping("/outbound")
    public R assetDetailOutbound(@Validated @RequestBody AssetDetailBandParameter parameter) {
        //1.检测是否重复出库 2.暴力直接全部设置为出库    选择？ 我认为出库人会覆盖所以不能暴力全部出库
        for (Long detailId : parameter.getDetailIds()) {
            LambdaQueryWrapper<AssetDetail> queryWrapper=new LambdaQueryWrapper<>();
            queryWrapper.eq(AssetDetail::getDetailId,detailId);
            queryWrapper.eq(AssetDetail::getOutboundStatus,ASSET_OUTBOUND_YES);
            if (StringUtils.isNotEmpty(assetDetailService.list(queryWrapper))){
                AssetDetail one = assetDetailService.getOne(queryWrapper);
                return R.fail(one.getAssetName()+"已经被"+one.getUserId()+"出库,请勿重复出库");
            }
        }
        for (Long detailId : parameter.getDetailIds()) {
            AssetDetail byId = assetDetailService.getById(detailId);
            byId.setOutboundStatus(ASSET_OUTBOUND_YES);
            byId.setUserId(parameter.getUserId());
            assetDetailService.updateById(byId);
            LambdaQueryWrapper<AssetRepair> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(AssetRepair::getAssetPurchaseId,byId.getAssetPurchaseId());
            AssetRepair repair = assetRepairService.getOne(wrapper);
            if (repair != null) {
                repair.setAssetCategory(ASSET_CATEGORY_OUTBOUND);
                assetRepairService.updateById(repair);
            }
        }
        return R.ok();
    }

    @ApiOperation("资产详情报修")
    @PostMapping("/repair/{detailId}")
    public R assetDetailRepair(@PathVariable Long detailId){
        LambdaQueryWrapper<AssetRepair> queryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.eq(AssetRepair::getAssetPurchaseId,assetDetailService.getById(detailId).getAssetPurchaseId());
        // 重复保修判定功能
        if (StringUtils.isNotEmpty(assetRepairService.list(queryWrapper))){
            return R.fail("该"+assetDetailService.getById(detailId).getAssetName()+"已报修");
        }
        return toResult(assetDetailService.assetDetailRepair(detailId));
    }
    @ApiOperation("资产详细数据导出")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export()
    {
        List<AssetDetail> list = assetDetailService.list();
        ExcelUtil<AssetDetail> util = new ExcelUtil<AssetDetail>(AssetDetail.class);
        return util.exportExcel(list, "资产详细数据");
    }

}
