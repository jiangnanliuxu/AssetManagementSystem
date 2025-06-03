package com.mashang.asset.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiParam;
import lombok.Data;
@ApiModel("资产维修详细返回参数")
@Data
public class AssetRepairDetailVo {
    @ApiParam("资产维修ID")
    private Long repairId;
    @ApiParam("固定资产ID")
    private String assetId;
    @ApiParam("固定资产名称")
    private String assetName;
    @ApiParam("资产分类")
    private String assetCategory;
    @ApiParam("资产仓库")
    private String assetWarehouse;
    @ApiParam("报修人ID")
    private Long repairUserId;
    @ApiParam("报修人")
    private String repairUser;
}
