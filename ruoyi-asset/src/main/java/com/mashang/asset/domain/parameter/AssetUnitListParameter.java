package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("查询计量单位名称列表")
public class AssetUnitListParameter {

    @ApiModelProperty("计量单位id")
    private Long unitId;
    @ApiModelProperty("计量单位名称")
    private String unitName;
}
