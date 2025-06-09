package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.asset.domain.model.BaseModel;
import com.mashang.asset.domain.model.BaseModel2;
import lombok.Data;

import java.util.Date;


@Data
public class AssetAudit extends BaseModel2 {

  @TableId(type = IdType.AUTO)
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
  private String opinion;
  private Long reviewId;



}
