package com.mashang.asset.domain.parameter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
@ApiModel("资产审核参数")
public class AssetAuditCreateParameter {

    @ApiModelProperty(value = "采购id",required = true)
    @NotNull(message = "采购id不能为空")
    private Long assetPurchaseId;
    @ApiModelProperty("审核意见（2审核通过、3审核退回）")
    private String opinion;
    @ApiModelProperty("审核状态（0表示未审核，1表示已审核）")
    private Long auditStatus;
    @ApiModelProperty("入库状态（0-未入库，1-已入库）")
    private Long storageStatus;

}
