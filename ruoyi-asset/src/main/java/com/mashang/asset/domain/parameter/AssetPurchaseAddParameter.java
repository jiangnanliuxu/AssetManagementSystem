package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@ApiModel("资产采购新增参数")
@Data
public class AssetPurchaseAddParameter {

    @ApiModelProperty(value = "采购名称" , required = true)
    @NotBlank(message = "采购名称不能为空")
    private String assetName;
    @ApiModelProperty("分类")
    private String classification;
    @ApiModelProperty("规格")
    private String specification;
    @ApiModelProperty("型号")
    private String model;
    @ApiModelProperty("尺寸")
    private String size;
    @ApiModelProperty("材质")
    private String quality;
    @ApiModelProperty("使用范围")
    private String usableRange;
    @ApiModelProperty("仓库ID（关联asset_warehouse表）")
    private Long warehouseId;
    @ApiModelProperty("采购价")
    private Double purchasePrice;
    @ApiModelProperty("销售价")
    private Double salePrice;
    @ApiModelProperty("供应商ID")
    private Long supplierId;
    @ApiModelProperty("计量单位ID（关联asset_unit表）")
    private Long unitId;
    @ApiModelProperty("包装单位")
    private String packingUnit;
    @ApiModelProperty("采购原因")
    private String purchaseReason;

}
