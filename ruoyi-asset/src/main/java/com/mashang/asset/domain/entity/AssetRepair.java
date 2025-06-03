package com.mashang.asset.domain.entity;


import lombok.Data;

import java.util.Date;

@Data
public class AssetRepair {

  private Long repairId;
  private Long assetId;
  private String assetName;
  private String assetCategory;
  private String assetWarehouse;
  private Long repairUserId;
  private String repairUser;
  private Date createTime;
  private String createBy;
  private Date updateTime;
  private String updateBy;


}
