package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;


@Data
@ApiModel("资产单位添加参数")
public class AssetUnitCreateParameter {

    @ApiModelProperty(value = "单位名称",required = true)
    @NotBlank(message = "单位名称不能为空")
    private String unitName;
    @ApiModelProperty("资产单位添加备注")
    private String remark;
    @ApiModelProperty("资产单位状态")
    private String status;
    @ApiModelProperty("资产单位编码")
    private String unitCode;

}
