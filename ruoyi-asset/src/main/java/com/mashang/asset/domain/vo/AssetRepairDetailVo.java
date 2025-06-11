package com.mashang.asset.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;
@ApiModel("资产维修详细返回参数")
@Data
public class AssetRepairDetailVo {
    @ApiModelProperty("资产维修ID")
    private Long repairId;
    @ApiModelProperty("固定资产ID")
    private String assetId;
    @ApiModelProperty("固定资产名称")
    private String assetName;
    @ApiModelProperty("资产分类")
    private String assetCategory;
    @ApiModelProperty("资产仓库")
    private String assetWarehouse;
    @ApiModelProperty("报修人ID")
    private Long repairUserId;
    @ApiModelProperty("报修人")
    private String repairUser;
}
