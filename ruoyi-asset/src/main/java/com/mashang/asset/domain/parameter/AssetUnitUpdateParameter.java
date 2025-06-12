package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;


@Data
@ApiModel("资产单位编辑参数")
public class AssetUnitUpdateParameter {

    @ApiModelProperty(value = "单位id",required = true)
    @NotNull(message = "单位id不能为空")
    private Long unitId;
    @ApiModelProperty(value = "单位名称",required = true)
    @NotBlank(message = "单位名称不能为空")
    private String unitName;
    @ApiModelProperty("资产单位编辑备注")
    private String remark;
    @ApiModelProperty("资产单位状态")
    private String status;

}
