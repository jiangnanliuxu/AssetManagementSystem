package com.mashang.asset.domain.parameter;

import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("导入供应商参数")
public class AssetPurchaseSupplierListParameter {

    @ApiModelProperty("资产采购id")
    private Long assetPurchaseId;
    @ApiModelProperty("供应商ID")
    private Long supplierId;
    @ApiModelProperty("供应商名称")
    @NotNull(message = "供应商名称不能为空")
    private String supplierName;
    @ApiModelProperty("资产名称")
    private String assetName;
    @ApiModelProperty("分类")
    private String classification;
    @ApiModelProperty("规格")
    private String specification;
    @ApiModelProperty("型号")
    private String model;
    @ApiModelProperty("计量单位")
    private String measuringUnit;
    @ApiModelProperty("采购价")
    private Double purchasePrice;

}
