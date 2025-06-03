package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel("资产仓库新增参数")
public class AssWarehouseAddParameter {

    @ApiModelProperty(value = "仓库名称" , required = true)
    @NotBlank(message = "仓库名称不能为空")
    private String warehouseName;
    @ApiModelProperty("仓库地址")
    private String address;
    @ApiModelProperty("管理员id")
    private Long managerId;
    @ApiModelProperty("状态（1-正常，0-异常）")
    private Long status;
    @ApiParam("备注")
    private String remark;

}
