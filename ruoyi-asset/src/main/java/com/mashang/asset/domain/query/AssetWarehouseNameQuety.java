package com.mashang.asset.domain.query;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class AssetWarehouseNameQuety {

    @ApiModelProperty(value = "仓库id",required = true)
    @NotNull(message = "仓库id不能为空")
    private Long warehouseId;
    @ApiModelProperty(value = "仓库名称",required = true)
    @NotBlank(message = "仓库名称不能为空")
    private String warehouseName;

}
