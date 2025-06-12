package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel("资产品类更新参数")
public class AssetCategoryUpdateParameter {

    @ApiModelProperty(value = "品类id",required = true)
    @NotNull(message = "品类id不能为空")
    private Long categoryId;
    @ApiModelProperty(value = "品类名称",required = true)
    @NotBlank(message = "品类名称不能为空")
    private String categoryName;
    @ApiModelProperty("供应商id")
    private Long supplierId;
    @ApiModelProperty("单位id")
    private Long unitId;
    @ApiModelProperty("仓库id")
    private Long warehouseId;
    @ApiModelProperty("品类分类")
    private String categoryType;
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
    @ApiModelProperty("采购价")
    private Double purchasePrice;
    @ApiModelProperty("销售价")
    private Double salesPrice;
    @ApiModelProperty("物料图片(多个url使用,隔开)")
    private String materialImags;
    @ApiModelProperty("状态（0-正常,1-停用）")
    private String status;



}
