package com.mashang.asset.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
@ApiModel("资产审核列表参数")
public class AssetAuditListVo {

    @ApiModelProperty(value = "资产审核id",required = true)
    @NotNull(message = "资产审核id不能为空")
    private Long auditId;
    @ApiModelProperty("资产名称")
    private String assetName;
    @ApiModelProperty("提交状态")
    private Long submitStatus;
    @ApiModelProperty("审核状态")
    private Long auditStatus;
    @ApiModelProperty("入库状态")
    private Long storageStatus;
    @ApiModelProperty("价格")
    private Double price;
    @ApiModelProperty("数量")
    private Long quantity;
    @ApiModelProperty("型号")
    private String model;
    @ApiModelProperty("规格")
    private String specification;

}
