package com.mashang.asset.domain.query;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class AssetUnitNameQuety {

    @ApiModelProperty(value = "资产单位id",required = true)
    @NotNull(message = "资产单位id不能为空")
    private Long unitId;
    @ApiModelProperty(value = "资产单位名称",required = true)
    @NotNull(message = "单位名称不能为空")
    private String unitName;

}
