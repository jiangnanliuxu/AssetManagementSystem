package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.asset.domain.model.BaseModel;
import com.mashang.asset.domain.model.BaseModel2;
import lombok.Data;

import java.util.Date;

@Data
public class AssetOperation extends BaseModel2 {

  @TableId(type = IdType.AUTO)
  private Long operationId;
  private String assetName;
  private Double purchasePrice;
  private String unit;
  private Date purchaseDate;
  private Long outboundStatus;
  private Long assetStatus;
  private String user;


}
