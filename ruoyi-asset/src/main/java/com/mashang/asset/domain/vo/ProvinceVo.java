package com.mashang.asset.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "省返回参数")
public class ProvinceVo {
    @ApiModelProperty(value = "省id")
    private long provinceId;
    @ApiModelProperty(value = "省名字")
    private String provinceName;
    @ApiModelProperty(value = "市列表")
    private List<CityVo> cityVos;
}
