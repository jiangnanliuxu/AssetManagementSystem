package com.mashang.asset.domain.parameter;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("资产品类添加参数")
public class AssetCategoryAddParameter {

    @ApiModelProperty(value = "品类名称",required = true)
    private String categoryName;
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



}
