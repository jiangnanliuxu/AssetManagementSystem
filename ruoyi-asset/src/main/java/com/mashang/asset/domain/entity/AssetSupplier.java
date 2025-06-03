package com.mashang.asset.domain.entity;


import lombok.Data;

import java.util.Date;

@Data
public class AssetSupplier {

  private Long supplierId;
  private String supplierName;
  private String type;
  private String address;
  private String phone;
  private Long status;
  private Date createTime;
  private String createBy;
  private String remark ;
  private Date updateTime;
  private String updateBy;


}
