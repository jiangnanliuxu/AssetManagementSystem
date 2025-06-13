package com.mashang.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.entity.AssetWarehouse;
import com.mashang.asset.domain.parameter.*;
import com.mashang.asset.domain.query.AssetStorageQuery;
import com.mashang.asset.domain.query.SubmitRequest;
import com.mashang.asset.domain.vo.MsTableDataVo;
import com.mashang.asset.mapping.AssetPurchaseMapping;
import com.mashang.asset.service.IAssetPurchaseService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.lettuce.core.dynamic.annotation.Param;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.xml.transform.Result;
import java.util.ArrayList;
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

    @ApiOperation("获取供应商信息列表")
    @GetMapping("/page")
    public List<AssetPurchaseSupplierListParameter> getSuppliers(@ApiParam(value = "供应商名称列表", allowMultiple = true)
                                                                     @RequestParam List<String> supplierName) {

        return assetPurchaseService.page(supplierName);
    }

    @ApiOperation("获取仓库以及计量单位名称列表")
    @GetMapping("/pageName")
    public List<AssetWarehouseUnitListParameter> getName(@ApiParam(value = "计量单位名称", allowMultiple = true)
                                                         @RequestParam List<String> unitName,
                                                         @ApiParam(value = "仓库名称",allowMultiple = true)
                                                         @RequestParam List<String> warehouseName) {

        return assetPurchaseService.pageName(unitName,warehouseName);
    }

    @ApiOperation("根据资产名称查询资产信息")
    @GetMapping("/purchase/page")
    public MsTableDataVo page(@ApiParam(value = "资产名称")String assetName,
                              @ApiParam(value = "页码")Integer pageNum,
                              @ApiParam(value = "单页最大容量")Integer pageSize){

        Page<AssetPurchaseListParameter> page =assetPurchaseService.toPage(assetName,pageNum,pageSize);
        return new MsTableDataVo(page.getRecords(),page.getTotal());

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

    @ApiOperation("资产入库")
    @PostMapping("/storage/{assetPurchaseId}")
    public R updateStorage(
            @PathVariable("assetPurchaseId") Long assetPurchaseId,
            @Valid @RequestBody AssetStorageQuery request) {


        AssetStorageInfo storageInfo = new AssetStorageInfo();
        storageInfo.setAssetPurchaseId(assetPurchaseId);
        storageInfo.setStorageQuantity(request.getStorageQuantity());
        storageInfo.setPurchasePrice(request.getPurchasePrice());
        storageInfo.setPurchaseDate(request.getPurchaseDate());
        storageInfo.setWarehouseId(request.getWarehouseId());
        storageInfo.setUpdateBy(SecurityUtils.getUsername());

        try {
            int result = assetPurchaseService.toStorage(storageInfo);
            return result > 0 ? R.ok("入库操作成功") : R.fail("入库失败");
        } catch (RuntimeException e) {
            return R.fail(e.getMessage());
        }
    }

    @ApiOperation("提交资产")
    @PostMapping("/submit/{assetPurchaseId}")
    public R submitAsset(@PathVariable Long assetPurchaseId) {
        try {
            int result = assetPurchaseService.submitAsset(assetPurchaseId);
            return result > 0 ? R.ok("提交成功") : R.fail("提交失败");
        } catch (RuntimeException e) {
            return R.fail(e.getMessage());
        }
    }

    @ApiOperation("审核资产")
    @PostMapping("/audit/{assetPurchaseId}")
    public R auditAsset(@PathVariable Long assetPurchaseId) {
        try {
            int result = assetPurchaseService.auditAsset(assetPurchaseId);
            return result > 0 ? R.ok("审核通过") : R.fail("审核失败");
        } catch (RuntimeException e) {
            return R.fail(e.getMessage());
        }
    }
    //mybatisPlus实现删除资产采购
    @ApiOperation("删除资产采购记录")
    @DeleteMapping("/delete/{assetPurchaseId}")
    public R deleteAssetPurchases(@PathVariable List<Long> assetPurchaseId) {
        if (assetPurchaseId == null || assetPurchaseId.isEmpty()) {
            return R.fail("请选择要删除的记录");
        }

        //查询符合条件的记录
        List<AssetPurchase> purchases = assetPurchaseService.list(
                new QueryWrapper<AssetPurchase>()
                        .select("asset_purchase_id", "submit_status", "audit_status", "storage_status", "del_flag")
                        .in("asset_purchase_id", assetPurchaseId)
        );

        //筛选可删除的记录
        List<Long> canDeleteIds = new ArrayList<>();
        List<Long> cannotDeleteIds = new ArrayList<>();

        for (AssetPurchase purchase : purchases) {
            if ("2".equals(purchase.getDelFlag())) {
                continue; // 已删除的跳过
            }

            if (purchase.getAuditStatus() == 1 || purchase.getStorageStatus() == 1) {
                cannotDeleteIds.add(purchase.getAssetPurchaseId());
            } else {
                canDeleteIds.add(purchase.getAssetPurchaseId());
            }
        }

        //执行删除
        if (!canDeleteIds.isEmpty()) {
            UpdateWrapper<AssetPurchase> updateWrapper = new UpdateWrapper<>();
            updateWrapper.set("del_flag", "2")
                    .in("asset_purchase_id", canDeleteIds)
                    .eq("del_flag", "0");

            assetPurchaseService.update(updateWrapper);
        }

        //返回结果
        if (!cannotDeleteIds.isEmpty()) {
            return R.ok("部分删除成功，以下记录不可删除: " + cannotDeleteIds);
        }
        return R.ok("成功删除 " + canDeleteIds.size() + " 条记录");
    }

    @ApiOperation("资产采购导出")
    @PostMapping("/export1")
    @ResponseBody
    public AjaxResult export1(){

        List<AssetPurchase> list = assetPurchaseService.list();
        ExcelUtil<AssetPurchase> util = new ExcelUtil<AssetPurchase>(AssetPurchase.class);
        return util.exportExcel(list,"采购数据");

    }



}
