package com.mashang.asset.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetCategory;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.entity.AssetSupplier;
import com.mashang.asset.domain.entity.AssetUnit;
import com.mashang.asset.domain.parameter.AssetCategoryAddParameter;
import com.mashang.asset.domain.parameter.AssetCategoryUpdateParameter;
import com.mashang.asset.domain.parameter.AssetPurchaseSupplierListParameter;
import com.mashang.asset.domain.parameter.AssetWarehouseUnitListParameter;
import com.mashang.asset.domain.vo.AssetCategoryListVo;
import com.mashang.asset.mapper.AssetCategoryMapper;
import com.mashang.asset.mapping.AssetCategoryMapping;
import com.mashang.asset.mapping.AssetSupplierMapping;
import com.mashang.asset.mapping.AssetUnitMapping;
import com.mashang.asset.mapping.AssetWarehouseMapping;
import com.mashang.asset.service.*;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "资产品类")
@RestController
@RequestMapping("/category")
public class AssetCategoryController extends BaseController {

    @Autowired
    private IAssetCategoryService assetCategoryService;

    @Autowired
    private IAssetUnitService assetUnitService;

    @Autowired
    private IAssetWarehouseService assetWarehouseService;

    @Autowired
    private IAssetPurchaseService assetPurchaseService;

    @Autowired
    private IAssetSupplierService assetSupplierService;

    @ApiOperation("资产品类添加")
    @PostMapping("/add")
    public R addCategory(@RequestBody @Validated AssetCategoryAddParameter  assetCategoryAddParameter){
        // 校验categoryName是否为空
        if (StringUtils.isBlank(assetCategoryAddParameter.getCategoryName())) {
            throw new IllegalArgumentException("资产品类名称不能为空，请重新尝试!");
        }
        // 校验unitId不能为null或0
        if (assetCategoryAddParameter.getUnitId() == null ||
                assetCategoryAddParameter.getUnitId() == 0L) {
            throw new IllegalArgumentException("添加品类单位异常，请重新尝试");
        }
        // 校验supplierId不能为null或0
        if (assetCategoryAddParameter.getSupplierId() == null ||
                assetCategoryAddParameter.getSupplierId() == 0L) {
            throw new IllegalArgumentException("添加品类的供应商异常，请重新尝试");
        }
        // 校验warehouseId不能为null或0
        if (assetCategoryAddParameter.getWarehouseId() == null ||
                assetCategoryAddParameter.getWarehouseId() == 0L) {
            throw new IllegalArgumentException("添加品类的默认仓库异常，请重新尝试");
        }
        // 校验status是否为0和1
        if (!assetCategoryAddParameter.getStatus().equals("0")
                && !assetCategoryAddParameter.getStatus().equals("1")){
            throw new IllegalArgumentException("添加异常，状态只能选择（0-正常,1-停用）");
        }
        return toResult(assetCategoryService.save(AssetCategoryMapping.INSTANCE.toAdd(assetCategoryAddParameter)));
    }

    @ApiOperation("资产品类查询")
    @GetMapping("list")
    public TableDataInfo<AssetCategoryListVo> list(@Validated PageQuery pageQuery,String categoryName,String categoryType){

        LambdaQueryWrapper<AssetCategory> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotEmpty(categoryName),AssetCategory::getCategoryName,categoryName);
        lqw.like(StringUtils.isNotEmpty(categoryType),AssetCategory::getCategoryType,categoryType);

        Page<AssetCategory> page = assetCategoryService.page(new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize()), lqw);
        Page<AssetCategoryListVo> result = AssetCategoryMapping.INSTANCE.toPage(page);

        return getDataTable(result.getRecords(),result.getTotal());

    }

    @ApiOperation("资产品类编辑")
    @PutMapping
    public R updateCategory(@RequestBody @Validated AssetCategoryUpdateParameter assetCategoryUpdateParameter){
        // 校验unitId不能为null或0
        if (assetCategoryUpdateParameter.getUnitId() == null ||
                assetCategoryUpdateParameter.getUnitId() == 0L) {
            throw new IllegalArgumentException("修改品类单位异常，请重新尝试");
        }
        // 校验supplierId不能为null或0
        if (assetCategoryUpdateParameter.getSupplierId() == null ||
                assetCategoryUpdateParameter.getSupplierId() == 0L) {
            throw new IllegalArgumentException("修改品类的供应商异常，请重新尝试");
        }
        // 校验warehouseId不能为null或0
        if (assetCategoryUpdateParameter.getWarehouseId() == null ||
                assetCategoryUpdateParameter.getWarehouseId() == 0L) {
            throw new IllegalArgumentException("修改品类的默认仓库异常，请重新尝试");
        }
        if (!assetCategoryUpdateParameter.getStatus().equals("0")
                && !assetCategoryUpdateParameter.getStatus().equals("1")){
            throw new IllegalArgumentException("修改异常，状态只能选择（0-正常,1-停用）");
        }
        return toResult(assetCategoryService.updateById(AssetCategoryMapping.INSTANCE.toUpdate(assetCategoryUpdateParameter)));
    }

    @ApiOperation("批量删除单位")
    @DeleteMapping("/{categoryIds}")
    @ApiImplicitParam(name = "categoryIds",value = "多个品类id",required = true)
    public R deleteById(@PathVariable List<Long> categoryIds){
        return toResult(assetCategoryService.removeBatchByIds(categoryIds));
    }

    @ApiOperation("资产品类信息数据导出")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult category()
    {
        List<AssetCategory> list = assetCategoryService.list();
        ExcelUtil<AssetCategory> util = new ExcelUtil<AssetCategory>(AssetCategory.class);
        return util.exportExcel(list, "资产品类信息数据");
    }

    @ApiOperation("获取资产单位名称")
    @GetMapping("/unames")
    public R selectUnitNames(){
        return R.ok(AssetUnitMapping.INSTANCE.toName(assetUnitService.list()));
    }

    @ApiOperation("获取资产品类状态")
    @GetMapping("/status")
    public AjaxResult getStatusDict(){
        return success(DictUtils.getDictCache("sys_job_status"));
    }

    @ApiOperation("获取仓库名称")
    @GetMapping("/wnames")
    public R selectWarehouseNames(){
        return R.ok(AssetWarehouseMapping.INSTANCE.toNames(assetWarehouseService.list()));
    }

    @ApiOperation("获取供应商名称")
    @GetMapping("/snames")
    public R selectSupplierName(){
        return R.ok(AssetSupplierMapping.INSTANCE.toNames(assetSupplierService.list()));
    }

//    @ApiOperation("获取计量单位名称列表")
//    @GetMapping("/pageUnitName")
//    public List<AssetWarehouseUnitListParameter> getUnitName(@ApiParam(value = "计量单位名称", allowMultiple = true)
//                                                             @RequestParam List<String> unitName) {
//
//        return assetPurchaseService.pageUnitName(unitName);
//    }

}
