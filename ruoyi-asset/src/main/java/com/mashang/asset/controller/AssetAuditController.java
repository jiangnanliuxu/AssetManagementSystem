package com.mashang.asset.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.asset.domain.entity.AssetAudit;
import com.mashang.asset.domain.entity.AssetDetail;
import com.mashang.asset.domain.parameter.AssetAuditCreateParameter;
import com.mashang.asset.domain.vo.AssetAuditListVo;
import com.mashang.asset.mapping.AssetAuditMapping;
import com.mashang.asset.service.IAssetAuditService;
import com.mashang.asset.service.IAssetPurchaseService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/audit")
@Api(tags = "合同审批")
public class AssetAuditController extends BaseController {

    @Autowired
    private IAssetAuditService assetAuditService;

//    @Autowired
//    private IAssetPurchaseService assetPurchaseService;


    @ApiOperation("审批合同")
    @PostMapping
    public R assetAudit(@RequestBody @Validated AssetAuditCreateParameter assetAuditCreateParameter){
        return toResult(assetAuditService.auditPurchase(assetAuditCreateParameter));
    }


    @ApiOperation("资产审核信息")
    @GetMapping("/list")
    public TableDataInfo<AssetAuditListVo> list(@Validated PageQuery pageQuery, String assetName){

        LambdaQueryWrapper<AssetAudit> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotEmpty(assetName),AssetAudit::getAssetName,assetName);

        Page<AssetAudit> page = assetAuditService.page(new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize()), lqw);
        Page<AssetAuditListVo> result = AssetAuditMapping.INSTANCE.toPage(page);

        return getDataTable(result.getRecords(),result.getTotal());
    }


    @ApiOperation("资产审核数据导出")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export()
    {
        List<AssetAudit> list = assetAuditService.list();
        ExcelUtil<AssetAudit> util = new ExcelUtil<AssetAudit>(AssetAudit.class);
        return util.exportExcel(list, "资产审核数据");
    }

}
