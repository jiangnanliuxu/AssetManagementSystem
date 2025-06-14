package com.mashang.asset.domain.query;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
@ApiModel("入库参数")
public class PurchaseStatus {

    @ApiModelProperty(value = "采购项ID列表", required = true)
    @NotEmpty(message = "采购项ID不能为空")
    private Long assetPurchaseId;
    @ApiModelProperty("入库状态（0表示未入库，1表示已入库）")
    private Integer storageStatus;
    @ApiModelProperty("审核状态（0表示未审核，1表示已审核）")
    private Long auditStatus;
    @ApiModelProperty("审核意见（0审核通过、1审核退回）")
    private Long opinion;


}
