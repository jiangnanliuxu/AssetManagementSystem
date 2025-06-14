package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotNull;

@ApiModel("资产供应商修改参数")
@Data
public class AssetSupplierUpdateParameter {
    @ApiModelProperty("供应商id")
    @NotNull(message = "供应商id不能为空")
    private Long supplierId;
    @ApiModelProperty("供应商名称")
    private String supplierName;
    @ApiModelProperty("供应商类型")
    private String type;
    @ApiModelProperty("供应商地址")
    private String address;
    @ApiModelProperty("供应商地址ID")
    private Long addressId;
    @ApiModelProperty("供应商地址详情")
    private String addressDtl;
    @ApiModelProperty("供应商电话")
    private String phone;
    @ApiModelProperty("供应商状态")
    private Long status;
    @ApiModelProperty("备注")
    private String remark;
}
