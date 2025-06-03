package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.asset.domain.model.BasicModel2;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
public class AssetDetail  extends BasicModel2 {
  @TableId(type = IdType.AUTO)
  @NotNull
  private Long detailId;
  private String assetName;
  private Double purchasePrice;
  private String unit;
  private Date purchaseDate;
  private Long outboundStatus;
  private Long assetStatus;
  private String user;
  private Long assetPurchaseId;
}
