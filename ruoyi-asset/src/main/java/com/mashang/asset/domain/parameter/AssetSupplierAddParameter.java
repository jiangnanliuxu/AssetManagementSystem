package com.mashang.asset.domain.parameter;

import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotNull;

@ApiModel("资产供应商新增参数")
@Data
public class AssetSupplierAddParameter {
    @ApiModelProperty("供应商名称")
    @NotNull(message = "供应商名称不能为空")
    private String supplierName;
    @ApiModelProperty("供应商类型")
    @NotNull(message = "供应商类型不能为空")
    private String type;
    @ApiModelProperty("供应商地址")
    @NotNull(message = "供应商地址不能为空")
    private String address;
    @ApiModelProperty("供应商地址ID")
    @NotNull(message = "供应商地址ID不能为空")
    private Long addressId;
    @ApiModelProperty("供应商地址详情")
    @NotNull(message = "供应商地址详情不能为空")
    private String addressDtl;
    @ApiModelProperty("供应商电话")
    @NotNull(message = "供应商电话不能为空")
    private String phone;
    @ApiModelProperty("供应商状态")
    @NotNull(message = "供应商状态不能为空")
    private Long status;
    @ApiModelProperty("备注")
    private String remark;
}
