package com.mashang.asset.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.parameter.AssetPurchaseAddParameter;
import com.mashang.asset.domain.parameter.AssetPurchaseSupplierListParameter;
import com.mashang.asset.service.IAssetPurchaseService;
import com.mashang.asset.service.IAssetWarehouseService;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.xml.transform.Result;

@Api(tags = "资产采购")
@RestController
@RequestMapping("/purchase")
public class AssetPurchaseController {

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
    public TableDataInfo page(@ApiParam(value = "供应商id")Long supplierId,
                              @ApiParam(value = "页码")Integer pageNum,
                              @ApiParam(value = "单页最大容量")Integer pageSize){

        Page<AssetPurchaseSupplierListParameter> page = assetPurchaseService.page(supplierId,pageNum,pageSize);
        return new TableDataInfo(page.getRecords(),page.getTotal());

    }

}
