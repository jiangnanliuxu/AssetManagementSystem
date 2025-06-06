package com.mashang.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetWarehouse;
import com.mashang.asset.domain.parameter.AssWarehouseAddParameter;
import com.mashang.asset.domain.parameter.AssWarehouseUpdateParameter;
import com.mashang.asset.domain.vo.AssetWarehouseListVo;
import com.mashang.asset.mapping.AssetWarehouseMapping;
import com.mashang.asset.service.IAssetWarehouseService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ruoyi.common.constant.Constants.WARNING_SUPPLIER_DELETE;

@Api(tags = "资产仓库")
@RestController
@RequestMapping("/warehouse")
public class AssetWarehouseController extends BaseController {

    @Autowired
    private IAssetWarehouseService assetWarehouseService;

    @ApiOperation("根据仓库id分页查询仓库信息")
    @GetMapping("/list")
    @ApiImplicitParam(name = "warehouseId",value = "仓库id",required = true)
    public TableDataInfo<List<AssetWarehouseListVo>> list(@Validated PageQuery pageQuery , Long warehouseId){

        LambdaQueryWrapper<AssetWarehouse> qw = Wrappers.lambdaQuery();
        qw.eq(AssetWarehouse::getWarehouseId,warehouseId);

        Page<AssetWarehouse> page = assetWarehouseService.page(new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize()), qw);
        Page<AssetWarehouseListVo> result = AssetWarehouseMapping.INSTANCE.toPage(page);

        return getDataTable(result.getRecords(),result.getTotal());

    }

    @ApiOperation("新增资产仓库")
    @PostMapping
    public R insertWarehouse(@RequestBody @Validated AssWarehouseAddParameter assWarehouseAddParameter){

        return toResult(assetWarehouseService.save(AssetWarehouseMapping.INSTANCE.toCreate(assWarehouseAddParameter)));

    }

    @ApiOperation("修改资产仓库")
    @PutMapping
    public R updateWarehouse(@RequestBody @Validated AssWarehouseUpdateParameter assWarehouseUpdateParameter, BindingResult result){

        return toResult(assetWarehouseService.updateById(AssetWarehouseMapping.INSTANCE.toUpdate(assWarehouseUpdateParameter)));

    }

    @ApiOperation(value = "批量删除仓库信息",notes = "支持批量删除")
    @DeleteMapping("/{warehouseIds}")
    @ApiImplicitParam(name = "warehouseIds",value = "多个仓库id",required = true)
    public R deleteById(@PathVariable List<Long> warehouseIds){

            LambdaQueryWrapper<AssetWarehouse> qw = Wrappers.lambdaQuery();
            qw.in(AssetWarehouse::getWarehouseId,warehouseIds);
            qw.eq(AssetWarehouse::getDelFlag,"0");

            Long assetWarehouseList = assetWarehouseService.count(qw);
            if (assetWarehouseList !=warehouseIds.size()){
                return R.fail("部分仓库不存在或已删除");

        }
        return toResult(assetWarehouseService.removeBatchByIds(warehouseIds));
    }

    @ApiOperation("资产仓库导出")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(){

        List<AssetWarehouse> list = assetWarehouseService.list();
        ExcelUtil<AssetWarehouse> util = new ExcelUtil<AssetWarehouse>(AssetWarehouse.class);
        return util.exportExcel(list,"仓库数据");

    }

}
