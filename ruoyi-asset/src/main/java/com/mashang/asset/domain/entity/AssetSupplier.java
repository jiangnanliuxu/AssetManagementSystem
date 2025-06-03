package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.asset.domain.basemodel.BaseModel;
import lombok.Data;

import java.util.Date;
@Data
public class AssetSupplier extends BaseModel {

  @TableId(type = IdType.AUTO)
  private Long supplierId;
  private String supplierName;
  private String type;
  private String address;
  private String phone;
  private Long status;

}
