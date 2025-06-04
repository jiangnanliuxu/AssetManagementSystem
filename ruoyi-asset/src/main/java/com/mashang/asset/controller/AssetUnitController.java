package com.mashang.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetUnit;
import com.mashang.asset.domain.parameter.AssetUnitCreateParameter;
import com.mashang.asset.domain.vo.AssetUnitListVo;
import com.mashang.asset.mapping.AssetUnitMapping;
import com.mashang.asset.service.IAssetUnitService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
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
    @PostMapping
    public R createUnit(@RequestBody @Validated AssetUnitCreateParameter assetUnitCreateParameter){
        return toResult(assetUnitService.save(AssetUnitMapping.INSTANCE.toCreate(assetUnitCreateParameter)));
    }









}
