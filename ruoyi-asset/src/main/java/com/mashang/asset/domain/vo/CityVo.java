package com.mashang.asset.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "市列表返回参数")
public class CityVo {
    @ApiModelProperty(value = "市id")
    private long cityId;
    @ApiModelProperty(value = "市名字")
    private String cityName;
    @ApiModelProperty(value = "区列表")
    private List<AreaVo> areaVos;

}
