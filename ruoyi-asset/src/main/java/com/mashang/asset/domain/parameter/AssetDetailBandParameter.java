package com.mashang.asset.domain.parameter;

import com.mashang.asset.domain.entity.AssetDetail;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;
@ApiModel("资产详情出库参数")
@Data
public class AssetDetailBandParameter {
    @ApiModelProperty("资产详情ID")
    @NotNull(message = "资产详情ID不能为空")
    private List<Long> detailIds;
    @ApiModelProperty("领用人")
    @NotNull(message = "领用人不能为空")
    private String userId;
}
