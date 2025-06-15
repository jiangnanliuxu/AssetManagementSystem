package com.mashang.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetSupplier;
import com.mashang.asset.domain.entity.AssetUnit;
import com.mashang.asset.domain.parameter.AssetUnitCreateParameter;
import com.mashang.asset.domain.parameter.AssetUnitUpdateParameter;
import com.mashang.asset.domain.vo.AssetUnitListVo;
import com.mashang.asset.mapping.AssetUnitMapping;
import com.mashang.asset.service.IAssetUnitService;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "资产单位管理")
@RestController
@RequestMapping("/unit")
public class AssetUnitController extends BaseController {


    @Autowired
    private IAssetUnitService assetUnitService;

    @ApiOperation("分页查询资产单位列表")
    @GetMapping("/list")
    public TableDataInfo<List<AssetUnitListVo>> list(@Validated PageQuery pageQuery, String unitName){

        LambdaQueryWrapper<AssetUnit> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotEmpty(unitName), AssetUnit::getUnitName,unitName);

        Page<AssetUnit> page = assetUnitService.page(new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize()), lqw);
        Page<AssetUnitListVo> result = AssetUnitMapping.INSTANCE.toPage(page);

        return getDataTable(result.getRecords(),result.getTotal());


    }

    @ApiOperation("资产单位添加功能")
    @PostMapping("/create")
    public R createUnit(@RequestBody @Validated AssetUnitCreateParameter assetUnitCreateParameter){
        if (!assetUnitCreateParameter.getStatus().equals("0")
                && !assetUnitCreateParameter.getStatus().equals("1")){
            throw new IllegalArgumentException("添加异常，状态只能选择（0-正常,1-停用）");
        }
        // 检查单位名称是否已存在
        boolean exists = assetUnitService.lambdaQuery()
                .eq(AssetUnit::getUnitName, assetUnitCreateParameter.getUnitName())
                .exists();
        if (exists) {
            throw new IllegalArgumentException("单位已存在或异常，请重新尝试");
        }
        return toResult(assetUnitService.save(AssetUnitMapping.INSTANCE.toCreate(assetUnitCreateParameter)));
    }

    @ApiOperation("资产单位编辑功能")
    @PutMapping
    public R updateUnit(@RequestBody @Validated AssetUnitUpdateParameter assetUnitUpdateParameter){
        if (!assetUnitUpdateParameter.getStatus().equals("0")
                && !assetUnitUpdateParameter.getStatus().equals("1")){
            throw new IllegalArgumentException("修改异常，状态只能选择（0-正常,1-停用）");
        }
        return toResult(assetUnitService.updateById(AssetUnitMapping.INSTANCE.toUpdate(assetUnitUpdateParameter)));
    }

    @ApiOperation("获取资产单位状态")
    @GetMapping("/status")
    public AjaxResult getStatusDict(){
        return success(DictUtils.getDictCache("sys_job_status"));
    }

    @ApiOperation("批量删除单位")
    @DeleteMapping("/{unitIds}")
    @ApiImplicitParam(name = "unitIds",value = "多个单位id",required = true)
    public R deleteById(@PathVariable List<Long> unitIds){
        return toResult(assetUnitService.removeBatchByIds(unitIds));
    }



    @ApiOperation("单位信息数据导出")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult unit()
    {
        List<AssetUnit> list = assetUnitService.list();
        ExcelUtil<AssetUnit> util = new ExcelUtil<AssetUnit>(AssetUnit.class);
        return util.exportExcel(list, "单位信息数据");
    }






}
