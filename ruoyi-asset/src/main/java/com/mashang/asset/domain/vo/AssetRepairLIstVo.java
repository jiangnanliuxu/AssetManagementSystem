package com.mashang.asset.domain.vo;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.asset.domain.model.BaseModel2;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import java.util.Date;


@Data
@ApiModel("资产维修列表返回参数")
public class AssetRepairLIstVo  {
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
  @ApiParam("创建时间")
  private Date createTime;
  @ApiParam("创建者")
  private String createBy;
}
