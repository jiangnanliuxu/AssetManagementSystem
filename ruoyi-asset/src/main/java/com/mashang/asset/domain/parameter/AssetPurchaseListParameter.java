package com.mashang.asset.domain.parameter;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

@Data
@ApiModel("资产采购列表参数")
public class AssetPurchaseListParameter {

    @TableId(type = IdType.AUTO)
    private Long assetPurchaseId;
    @ApiModelProperty("资产名称")
    private String assetName;
    @ApiModelProperty("提交状态（0表示未提交，1表示已提交）")
    private Long submitStatus;
    @ApiModelProperty("审核状态（0表示未审核，1表示已审核）")
    private Long auditStatus;
    @ApiModelProperty("入库状态（0表示未入库，1表示已入库）")
    private Long storageStatus;
    @ApiModelProperty("采购价")
    private Double purchasePrice;
    @ApiModelProperty("销售价")
    private Double salePrice;
    @ApiModelProperty("采购数量")
    private Long purchaseQuantity;
    @ApiModelProperty("入库数量")
    private Long storageQuantity;
    @ApiModelProperty("型号")
    private String model;
    @ApiModelProperty("规格")
    private String specification;

}
