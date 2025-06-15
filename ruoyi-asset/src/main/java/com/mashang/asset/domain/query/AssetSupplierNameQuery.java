package com.mashang.asset.domain.query;

import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class AssetSupplierNameQuery {

    @ApiModelProperty(value = "供应商id",required = true)
    @NotNull(message = "供应商id不能为空")
    private Long supplierId;
    @ApiModelProperty(value = "供应商名字",required = true)
    @NotBlank(message = "供应商名字不能为空")
    private String supplierName;

}
