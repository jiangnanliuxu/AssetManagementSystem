package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiParam;
import lombok.Data;
@ApiModel
@Data
public class AssetSupplierLIstParameter {
    @ApiParam("供应商名称")
    private String supplierName;
    @ApiParam("供应商类型")
    private String type;
}
