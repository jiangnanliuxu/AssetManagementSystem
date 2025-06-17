package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("查询仓库名称列表")
public class AssetWarehouseListParameter {

    @ApiModelProperty("仓库id")
    private Long warehouseId;
    @ApiModelProperty("仓库名称")
    private String warehouseName;
}
