package com.mashang.asset.domain.vo;


import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import java.util.Date;
@ApiModel("资产详情列表返回参数")
@Data
public class AssetDetailListVo {
  @ApiModelProperty("资产详情ID")
  private Long detailId;
  @ApiModelProperty("资产名称")
  private String assetName;
  @ApiModelProperty("采购价")
  private Double purchasePrice;
  @ApiModelProperty("计量单位")
  private String unit;
  @ApiModelProperty("采购日期")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
  private Date purchaseDate;
  @ApiModelProperty("出库情况（0-未出库，1-已出库）")
  private Long outboundStatus;
  @ApiModelProperty("资产状态（1-正常，0-异常")
  private Long assetStatus;
  @ApiModelProperty("领用人")
  private String userId;
  @ApiModelProperty("资产采购ID")
  private Long assetPurchaseId;
}
