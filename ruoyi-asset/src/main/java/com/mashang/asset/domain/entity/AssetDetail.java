package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.mashang.asset.domain.model.BaseModel2;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
public class AssetDetail  extends BaseModel2 {
  @TableId(type = IdType.AUTO)
  @NotNull
  @Excel(name = "资产详情ID",sort = Integer.MAX_VALUE)
  private Long detailId;
  @Excel(name = "资产名称")
  private String assetName;
  @Excel(name = "采购价")
  private Double purchasePrice;
  @Excel(name = "计量单位")
  private String unit;
  @Excel(name = "采购日期", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
  private Date purchaseDate;
  @Excel(name = "出库情况",readConverterExp = "（0-未出库，1-已出库）")
  private Long outboundStatus;
  @Excel(name = "资产状态",readConverterExp = "（1-正常，0-异常）")
  private Long assetStatus;
  @Excel(name = "领用人")
  private String userId;
  @Excel(name = "资产采购ID")
  private Long assetPurchaseId;
}
