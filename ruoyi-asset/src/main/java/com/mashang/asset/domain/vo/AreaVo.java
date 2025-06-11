package com.mashang.asset.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

@Data
@ApiModel(value = "区列表返回参数")
public class AreaVo {
    @ApiModelProperty(value = "区id")
    private long areaId;
    @ApiModelProperty(value = "区名字")
    private String areaName;

}
