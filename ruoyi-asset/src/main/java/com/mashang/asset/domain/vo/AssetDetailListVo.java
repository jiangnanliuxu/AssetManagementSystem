package com.mashang.asset.domain.vo;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import java.util.Date;
@ApiModel("资产详情列表返回参数")
@Data
public class AssetDetailListVo {
  @ApiParam("资产详情ID")
  private Long detailId;
  @ApiParam("资产名称")
  private String assetName;
  @ApiParam("采购价")
  private Double purchasePrice;
  @ApiParam("计量单位")
  private String unit;
  @ApiParam("采购日期")
  private Date purchaseDate;
  @ApiParam("出库情况（0-未出库，1-已出库）")
  private Long outboundStatus;
  @ApiParam("资产状态（1-正常，0-异常")
  private Long assetStatus;
  @ApiParam("领用人")
  private String user;
  @ApiParam("资产采购ID")
  private Long assetPurchaseId;
}
