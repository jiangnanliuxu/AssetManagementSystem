package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

@Data
public class AssetPurchase {
  @TableId(type = IdType.AUTO)
  private Long assetPurchaseId;
  private String assetName;
  private Long submitStatus;
  private Long auditStatus;
  private Long storageStatus;
  private Double purchasePrice;
  private Double salePrice;
  private Long purchaseQuantity;
  private Long storageQuantity;
  private String classification;
  private String specification;
  private String model;
  private String size;
  private String quality;
  private String usableRange;
  private String defaultRepository;
  private Long supplierId;
  private Date createTime;
  private String createBy;
  private Date updateTime;
  private String updateBy;
  private String measuringUnit;
  private String packingUnit;
  private String purchaseReason;

}
