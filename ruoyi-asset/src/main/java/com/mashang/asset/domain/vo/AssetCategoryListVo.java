package com.mashang.asset.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("资产品类分页参数")
public class AssetCategoryListVo {

    @ApiModelProperty(value = "资产品类id",required = true)
    private Long categoryId;
    @ApiModelProperty(value = "资产品类id",required = true)
    private String categoryName;
    @ApiModelProperty("资产品类编码")
    private String categoryCode;
    @ApiModelProperty("资产品类类型")
    private String categoryType;
    @ApiModelProperty("资产品类规格")
    private String specification;
    @ApiModelProperty("型号")
    private String model;
    @ApiModelProperty("尺寸")
    private String size;
    @ApiModelProperty("采购价")
    private Double purchasePrice;
    @ApiModelProperty("物料图片(多个url使用,隔开)")
    private String materialImags;
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    @ApiModelProperty("创建者")
    private String createBy;
    @ApiModelProperty("状态（0-正常,1-停用）")
    private String status;
}
