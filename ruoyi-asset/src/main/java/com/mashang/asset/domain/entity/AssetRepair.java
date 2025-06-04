package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.mashang.asset.domain.model.BaseModel2;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;


@Data
public class AssetRepair  extends BaseModel2 {
  @TableId(type = IdType.AUTO)
  @Excel(name = "资产维修ID", sort=Integer.MAX_VALUE)
  private Long repairId;
  @Excel(name = "固定资产ID")
  private String assetId;
  @Excel(name = "固定资产名称")
  private String assetName;
  @Excel(name = "资产分类")
  private String assetCategory;
  @Excel(name = "资产仓库")
  private String assetWarehouse;
  @Excel(name = "报修人id")
  private Long repairUserId;
  @Excel(name = "报修人")
  private String repairUser;
  @Excel(name = "资产采购ID")
  private Long assetPurchaseId;



}
