package com.mashang.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.parameter.AssetPurchaseListParameter;
import com.mashang.asset.domain.parameter.AssetPurchaseAddParameter;
import com.mashang.asset.domain.parameter.AssetPurchaseSupplierListParameter;
import com.mashang.asset.domain.query.SubmitRequest;
import com.mashang.asset.domain.vo.MsTableDataVo;
import com.mashang.asset.mapping.AssetPurchaseMapping;
import com.mashang.asset.service.IAssetPurchaseService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import io.lettuce.core.dynamic.annotation.Param;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.xml.transform.Result;
import java.util.List;

@Api(tags = "资产采购")
@RestController
@RequestMapping("/purchase")
public class AssetPurchaseController extends BaseController {

    @Autowired
    private IAssetPurchaseService assetPurchaseService;

    @ApiOperation("新增资产采购")
    @PostMapping
    public R insertPurchase(@RequestBody @Validated AssetPurchaseAddParameter assetPurchaseAddParameter){

        int result = assetPurchaseService.addAssetPurchase(assetPurchaseAddParameter);
        return result > 0 ? R.ok() : R.fail("新增失败");

    }

    @ApiOperation("导入供应商信息")
    @GetMapping("/page")
    public AssetPurchaseSupplierListParameter page(@ApiParam(value = "供应商名称")String supplierName){

        AssetPurchaseSupplierListParameter page = assetPurchaseService.page(supplierName);
        return page;

    }

    @ApiOperation("根据资产名称查询资产信息")
    @GetMapping("/purchase/page")
    public MsTableDataVo page(@ApiParam(value = "资产名称")String assetName,
                              @ApiParam(value = "页码")Integer pageNum,
                              @ApiParam(value = "单页最大容量")Integer pageSize){

        Page<AssetPurchaseListParameter> page =assetPurchaseService.toPage(assetName,pageNum,pageSize);
        return new MsTableDataVo(page.getRecords(), (int) page.getTotal());

    }

    // 5.2.3 提交审核
    @ApiOperation("提交审核")
    @PostMapping("/submit")
    public R submitForReview(@RequestBody SubmitRequest request) {

        try {
            int result = assetPurchaseService.submitForReview(request.getAssetPurchaseId());
            return R.ok("成功提交 " + result + " 项采购申请");
        } catch (RuntimeException e) {

            return R.fail(e.getMessage());
        }
    }

}
