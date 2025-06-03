package com.mashang.asset.domain.entity;


import lombok.Data;

import java.util.Date;

@Data
public class AssetOperation {

  private Long operationId;
  private String assetName;
  private Double purchasePrice;
  private String unit;
  private Date purchaseDate;
  private Long outboundStatus;
  private Long assetStatus;
  private String user;
  private Date createTime;
  private String creatBy;
  private Date updateTime;
  private String updateBy;

}
