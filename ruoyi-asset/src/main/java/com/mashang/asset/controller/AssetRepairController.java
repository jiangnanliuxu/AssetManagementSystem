package com.mashang.asset.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.asset.domain.entity.AssetRepair;
import com.mashang.asset.domain.entity.AssetSupplier;
import com.mashang.asset.domain.vo.AssetRepairDetailVo;
import com.mashang.asset.domain.vo.AssetRepairLIstVo;
import com.mashang.asset.mapping.AssetRepairMapping;
import com.mashang.asset.service.IAssetRepairService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "资产维修")
@RestController
@RequestMapping("/repair")
public class AssetRepairController extends BaseController {
    @Autowired
    private IAssetRepairService assetRepairService;

    @ApiOperation("资产维修列表")
    @GetMapping("/list")
    public TableDataInfo<AssetRepairLIstVo> assetRepairList(String assetName){
        LambdaQueryWrapper<AssetRepair> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotEmpty(assetName), AssetRepair::getAssetName, assetName);
        queryWrapper.orderByDesc(AssetRepair::getCreateTime);
        startPage();
        return getDataTable(AssetRepairMapping.INSTANCE.toAssetRepairLIstVo(assetRepairService.list(queryWrapper)));
    }

    @ApiOperation("资产维修信息详细")
    @GetMapping("/detail/{repairId}")
    public R<AssetRepairDetailVo> assetRepairDetail(@PathVariable Long repairId){
        return R.ok(AssetRepairMapping.INSTANCE.toAssetRepairDetailVo(assetRepairService.getById(repairId)));
    }
    @ApiOperation("资产维修数据导出")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export()
    {
        List<AssetRepair> list = assetRepairService.list();
        ExcelUtil<AssetRepair> util = new ExcelUtil<AssetRepair>(AssetRepair.class);
        return util.exportExcel(list, "资产维修数据");
    }
}
