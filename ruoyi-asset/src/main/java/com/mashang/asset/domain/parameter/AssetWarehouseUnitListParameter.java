package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("查询仓库名称以及计量单位名称列表")
public class AssetWarehouseUnitListParameter {

    @ApiModelProperty("计量单位id")
    private Long unitId;
    @ApiModelProperty("计量单位名称")
    private String unitName;
    @ApiModelProperty("仓库id")
    private Long warehouseId;
    @ApiModelProperty("仓库名称")
    private String warehouseName;
}
