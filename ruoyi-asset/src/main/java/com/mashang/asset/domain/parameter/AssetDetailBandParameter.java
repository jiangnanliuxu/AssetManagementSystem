package com.mashang.asset.domain.parameter;

import com.mashang.asset.domain.entity.AssetDetail;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import java.util.List;
@ApiModel("资产详情出库参数")
@Data
public class AssetDetailBandParameter {
    @ApiParam("资产详情ID")
    private List<Long> detailIds;
    @ApiParam("领用人")
    private String user;
}
