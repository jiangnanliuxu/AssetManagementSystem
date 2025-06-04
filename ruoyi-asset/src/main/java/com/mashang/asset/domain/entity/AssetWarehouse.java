package com.mashang.asset.domain.entity;



import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.asset.domain.model.BaseModel;
import lombok.Data;

import java.util.Date;

@Data
public class AssetWarehouse extends BaseModel {

  @TableId(type = IdType.AUTO)
  private Long warehouseId;
  private String warehouseName;
  private String address;
  private Long managerId;
  private Long status;
  private Date createTime;
  private String createBy;
  private String remark;
  private Date updateTime;
  private String updateBy;



}
