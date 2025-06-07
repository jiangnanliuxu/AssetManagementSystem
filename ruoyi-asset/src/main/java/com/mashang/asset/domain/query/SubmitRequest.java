package com.mashang.asset.domain.query;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
@ApiModel("提交参数")
public class SubmitRequest {
    @ApiModelProperty(value = "采购项ID列表", required = true)
    @NotEmpty(message = "采购项ID不能为空")
    private List<Long> assetPurchaseId;

}
