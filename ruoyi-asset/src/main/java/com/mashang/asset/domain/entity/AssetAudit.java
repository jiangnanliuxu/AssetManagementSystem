package com.mashang.asset.domain.entity;


import lombok.Data;

import java.util.Date;


@Data
public class AssetAudit {

  private Long auditId;
  private Long assetPurchaseId;
  private String assetName;
  private Long submitStatus;
  private Long auditStatus;
  private Long storageStatus;
  private Double price;
  private Long quantity;
  private String model;
  private String specification;
  private Date createTime;
  private String createBy;
  private Date updateTime;
  private String updateBy;
  private String opinion;
  private String delFlag;


}
