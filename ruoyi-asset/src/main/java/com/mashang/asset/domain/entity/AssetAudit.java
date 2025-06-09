package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.asset.domain.model.BaseModel;
import com.mashang.asset.domain.model.BaseModel2;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.util.Date;


@Data
public class AssetAudit extends BaseModel2 {

  @TableId(type = IdType.AUTO)
  @Excel(name = "审核id")
  private Long auditId;
  @Excel(name = "资产采购id")
  private Long assetPurchaseId;
  @Excel(name = "资产名称")
  private String assetName;
  @Excel(name = "提交状态（0-未提交，1-已提交）")
  private Long submitStatus;
  @Excel(name = "审核状态（0-未审核，1-已审核）")
  private Long auditStatus;
  @Excel(name = "入库状态（0-未入库，1-已入库）")
  private Long storageStatus;
  @Excel(name = "价格")
  private Double price;
  @Excel(name = "数量")
  private Long quantity;
  @Excel(name = "型号")
  private String model;
  @Excel(name = "规格")
  private String specification;
  @Excel(name = "审核意见（0审核通过、1审核退回）")
  private Long opinion;
  @Excel(name = "审核人ID")
  private Long reviewId;



}
