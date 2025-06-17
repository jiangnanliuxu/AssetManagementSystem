package com.mashang.asset.domain.parameter;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("资产仓库修改参数")
public class AssWarehouseUpdateParameter {

    @ApiModelProperty(value = "仓库id" , required = true)
    @NotNull(message = "仓库id不能为空")
    private Long warehouseId;
    @ApiModelProperty(value = "仓库名称" , required = true)
    @NotBlank(message = "仓库名称不能为空")
    private String warehouseName;
    @NotNull(message = "仓库地址不能为空")
    private String address;
    @ApiModelProperty("仓库地址ID")
    @NotNull(message = "仓库地址ID不能为空")
    private Long addressId;
    @ApiModelProperty("仓库地址详情")
    @NotNull(message = "仓库地址详情不能为空")
    private String addressDtl;
    @ApiModelProperty("管理员id")
    private Long managerId;
    @ApiModelProperty("状态（1-正常，0-异常）")
    private Long status;
    @ApiModelProperty("备注")
    private String remark;

}
