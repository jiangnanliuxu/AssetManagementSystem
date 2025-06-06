package com.mashang.asset.domain.query;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
@ApiModel("资产单位状态参数")
public class AssetCategoryStatusQuery {

    @ApiModelProperty(value = "资产单位id",required = true)
    @NotNull(message = "资产单位id不能为空")
    private Long categoryId;
    @ApiModelProperty(value = "资产单位状态",required = true)
    @NotNull(message = "1-正常，0-异常")
    private Long status;

}
