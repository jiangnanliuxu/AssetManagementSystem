package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiParam;
import lombok.Data;

@ApiModel("资产供应商修改参数")
@Data
public class AssetSupplierUpdateParameter {
    @ApiParam("供应商id")
    private Long supplierId;
    @ApiParam("供应商名称")
    private String supplierName;
    @ApiParam("供应商类型")
    private String type;
    @ApiParam("供应商地址")
    private String address;
    @ApiParam("供应商电话")
    private String phone;
    @ApiParam("供应商状态")
    private Long status;
    @ApiParam("备注")
    private String remark;
}
