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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import sun.plugin2.message.Message;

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
        return result > 0 ? R.ok("新增成功") : R.fail("新增失败");

    }

    @ApiOperation("获取供应商信息列表")
    @GetMapping("/page")
    public List<AssetPurchaseSupplierListParameter> getSuppliers(@ApiParam(value = "供应商名称列表", allowMultiple = true)
                                                                     @RequestParam List<String> supplierName) {

        return assetPurchaseService.page(supplierName);
    }

    @ApiOperation("获取仓库名称列表")
    @GetMapping("/pageWarehouseName")
    public List<AssetWarehouseListParameter> getWarehouseName(@ApiParam(value = "仓库名称")
                                                                  @RequestParam(required = false) List<String> warehouseName) {

        return assetPurchaseService.pageWarehouseName(warehouseName);
    }

    @ApiOperation("获取计量单位名称列表")
    @GetMapping("/pageUnitName")
    public List<AssetUnitListParameter> getUnitName(@ApiParam(value = "计量单位名称")
                                                             @RequestParam(required = false) List<String> unitName) {

        return assetPurchaseService.pageUnitName(unitName);
    }

    @ApiOperation("根据资产名称查询资产信息")
    @GetMapping("/purchase/page")
    public MsTableDataVo page(@ApiParam(value = "资产名称")String assetName,
                              @ApiParam(value = "页码")Integer pageNum,
                              @ApiParam(value = "单页最大容量")Integer pageSize){

        Page<AssetPurchaseListParameter> page =assetPurchaseService.toPage(assetName,pageNum,pageSize);

        MsTableDataVo vo = new MsTableDataVo(page.getRecords(),page.getTotal());
        vo.setMsg("查询成功");
        return vo;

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
    @PostMapping("/storage")
    public R updateStorage(@Valid @RequestBody AssetStorageQuery request) {


        AssetStorageInfo storageInfo = new AssetStorageInfo();
        storageInfo.setAssetPurchaseId(request.getAssetPurchaseId());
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

    //mybatisPlus实现删除资产采购
    @ApiOperation("删除资产采购记录")
    @DeleteMapping("/delete/{assetPurchaseId}")
    @Transactional(rollbackFor = Exception.class) // 添加事务注解
    public R deleteAssetPurchases(@PathVariable List<Long> assetPurchaseId) {
        if (assetPurchaseId == null || assetPurchaseId.isEmpty()) {
            return R.fail("请选择要删除的记录");
        }

        // 查询所有记录
        List<AssetPurchase> purchases = assetPurchaseService.list(
                new QueryWrapper<AssetPurchase>()
                        .select("asset_purchase_id", "submit_status", "audit_status", "storage_status", "del_flag")
                        .in("asset_purchase_id", assetPurchaseId)
        );

        // 检查是否存在已删除的记录
        List<Long> alreadyDeletedIds = new ArrayList<>();
        for (AssetPurchase purchase : purchases) {
            if ("2".equals(purchase.getDelFlag())) {
                alreadyDeletedIds.add(purchase.getAssetPurchaseId());
            }
        }

        if (!alreadyDeletedIds.isEmpty()) {
            return R.fail("操作失败：以下记录已删除，不可重复删除: " + alreadyDeletedIds);
        }

        // 检查所有记录是否可删除
        List<Long> cannotDeleteIds = new ArrayList<>();
        for (AssetPurchase purchase : purchases) {
            if (purchase.getAuditStatus() == 1 || purchase.getStorageStatus() == 1) {
                cannotDeleteIds.add(purchase.getAssetPurchaseId());
            }
        }

        if (!cannotDeleteIds.isEmpty()) {
            return R.fail("操作失败：以下记录不可删除（已审核/已入库）: " + cannotDeleteIds);
        }

        // 所有记录都可删除，执行批量删除
        try {
            UpdateWrapper<AssetPurchase> updateWrapper = new UpdateWrapper<>();
            updateWrapper.set("del_flag", "2")
                    .in("asset_purchase_id", assetPurchaseId)
                    .eq("del_flag", "0");

            boolean success = assetPurchaseService.update(updateWrapper);

            if (success) {
                return R.ok("成功删除 " + assetPurchaseId.size() + " 条记录");
            } else {
                return R.fail("删除操作失败，请稍后重试");
            }
        } catch (Exception e) {
            throw new RuntimeException("删除过程中发生错误", e);
        }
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
