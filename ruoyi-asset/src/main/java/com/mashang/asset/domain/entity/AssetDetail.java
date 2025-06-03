package com.mashang.asset.domain.entity;


import lombok.Data;

import java.util.Date;

@Data
public class AssetDetail {

  private Long detailId;
  private String assetName;
  private Double purchasePrice;
  private String unit;
  private Date purchaseDate;
  private Long outboundStatus;
  private Long assetStatus;
  private String user;
  private Date createTime;
  private String createBy;
  private Date updateTime;
  private String updateBy;


}
