package com.mashang.asset.controller;

import com.mashang.asset.domain.vo.ProvinceVo;

import com.mashang.asset.service.IMsAreaService;
import com.ruoyi.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "行政区域查询模块")
@RestController
@RequestMapping("/area")
public class AssetAreaController {

    @Autowired
    private IMsAreaService msParkAreaService;

    @ApiOperation("行政区域查询")
    @GetMapping("/list")
    public R<List<ProvinceVo>> searchArea() {
        return R.ok(msParkAreaService.searchArea());
    }
}
