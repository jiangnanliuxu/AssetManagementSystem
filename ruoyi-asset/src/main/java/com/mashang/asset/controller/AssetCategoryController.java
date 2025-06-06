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
import com.mashang.asset.domain.vo.AssetCategoryListVo;
import com.mashang.asset.mapper.AssetCategoryMapper;
import com.mashang.asset.mapping.AssetCategoryMapping;
import com.mashang.asset.mapping.AssetUnitMapping;
import com.mashang.asset.mapping.AssetWarehouseMapping;
import com.mashang.asset.service.IAssetCategoryService;
import com.mashang.asset.service.IAssetPurchaseService;
import com.mashang.asset.service.IAssetUnitService;
import com.mashang.asset.service.IAssetWarehouseService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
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

    @ApiOperation("资产品类添加")
    @PostMapping("/add")
    public R addCategory(@RequestBody @Validated AssetCategoryAddParameter  assetCategoryAddParameter){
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

    @ApiOperation("查询资产单位名称")
    @GetMapping("/unames")
    public R selectUnitNames(){
        return R.ok(AssetUnitMapping.INSTANCE.toName(assetUnitService.list()));
    }

    @ApiOperation("查询资产品类状态")
    @GetMapping("/status")
    public R selectCategoryStatus(){
        return R.ok(AssetCategoryMapping.INSTANCE.toStatus(assetCategoryService.list()));
    }

    @ApiOperation("查询仓库名称")
    @GetMapping("/wnames")
    public R selectWarehouseNames(){
        return R.ok(AssetWarehouseMapping.INSTANCE.toNames(assetWarehouseService.list()));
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
