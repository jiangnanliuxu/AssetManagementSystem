package com.mashang.asset.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

@ApiModel("资产供应商详情返回参数")
@Data
public class AssetSupplierDetailVo {
    @ApiModelProperty("供应商ID")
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
