package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.asset.domain.model.BaseModel2;
import lombok.Data;


@Data
public class AssetRepair  extends BaseModel2 {
  @TableId(type = IdType.AUTO)
  private Long repairId;
  private String assetId;
  private String assetName;
  private String assetCategory;
  private String assetWarehouse;
  private Long repairUserId;
  private String repairUser;


}
