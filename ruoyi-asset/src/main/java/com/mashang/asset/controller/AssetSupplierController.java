package com.mashang.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.mashang.asset.domain.entity.AssetCategory;
import com.mashang.asset.domain.entity.AssetRepair;
import com.mashang.asset.domain.entity.AssetSupplier;
import com.mashang.asset.domain.parameter.AssetSupplierAddParameter;
import com.mashang.asset.domain.parameter.AssetSupplierLIstParameter;
import com.mashang.asset.domain.parameter.AssetSupplierUpdateParameter;
import com.mashang.asset.domain.vo.AssetSupplierDetailVo;
import com.mashang.asset.domain.vo.AssetSupplierLIstVo;
import com.mashang.asset.mapping.AssetSupplierMapping;
import com.mashang.asset.service.IAssetCategoryService;
import com.mashang.asset.service.IAssetSupplierService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import static com.ruoyi.common.constant.Constants.WARNING_SUPPLIER_DELETE;

@Api(tags = "资产供应商")
@RestController
@RequestMapping("/supplier")
public class AssetSupplierController extends BaseController {

    @Autowired
    private IAssetSupplierService assetSupplierService;

    @Autowired
    private IAssetCategoryService assetCategoryService;

    @ApiOperation("新增资产供应商")
    @PutMapping("/add")
    public R supplierAdd(@RequestBody @Validated AssetSupplierAddParameter parameter) {
        return toResult(assetSupplierService.save(AssetSupplierMapping.INSTANCE.toAssetSupplier(parameter)));
    }

    @ApiOperation("供应商详细")
    @GetMapping("/detail/{supplierId}")
    public R<AssetSupplierDetailVo> supplierDetail(@PathVariable Long supplierId) {
        return R.ok(AssetSupplierMapping.INSTANCE.toAssetSupplierDetailVo(assetSupplierService.getById(supplierId)));
    }
    @ApiOperation("资产供应商修改")
    @PostMapping("/update")
    public R uodateSupplier(@Validated @RequestBody AssetSupplierUpdateParameter parameter) {
        return  toResult(assetSupplierService.updateById(AssetSupplierMapping.INSTANCE.toAssetSupplier(parameter)));
    }

    @ApiOperation("资产供应商列表")
    @GetMapping("/list")
    public TableDataInfo<AssetSupplierLIstVo> supplierList(@Validated AssetSupplierLIstParameter parameter) {
        LambdaQueryWrapper<AssetSupplier> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.like(StringUtils.isNotEmpty(parameter.getSupplierName()),
                AssetSupplier::getSupplierName, parameter.getSupplierName());
        queryWrapper.eq(StringUtils.isNotEmpty(parameter.getType()),AssetSupplier::getType,parameter.getType());
        queryWrapper.orderByDesc(AssetSupplier::getCreateTime);
        startPage();
        return getDataTable(AssetSupplierMapping.INSTANCE.toAssetSupplierLIstVo(assetSupplierService.list(queryWrapper)));
    }

    @ApiOperation("资产供应商删除")
    @DeleteMapping("/delete/{supplierIds}")
    public R supplierDelete(@PathVariable List<Long> supplierIds) {
        for (Long supplierId : supplierIds) {
            LambdaQueryWrapper<AssetCategory> queryWrapper = Wrappers.lambdaQuery();
            queryWrapper.eq(AssetCategory::getSupplierId, supplierId);
            List<AssetCategory> byId = assetCategoryService.list(queryWrapper);
            if (StringUtils.isNotEmpty(byId)){
              return R.fail(WARNING_SUPPLIER_DELETE);
            }
        }
       return toResult(assetSupplierService.removeByIds(supplierIds));
    }
    @ApiOperation("供应商数据导出")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export()
    {
        List<AssetSupplier> list = assetSupplierService.list();
        ExcelUtil<AssetSupplier> util = new ExcelUtil<AssetSupplier>(AssetSupplier.class);
        return util.exportExcel(list, "供应商数据");
    }

}
