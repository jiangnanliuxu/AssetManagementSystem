package com.mashang.asset.domain.entity;


import lombok.Data;

import java.util.Date;

@Data
public class AssetWarehouse {

  private Long id;
  private String name;
  private String address;
  private Long managerId;
  private Long status;
  private Date createTime;
  private String createBy;
  private String remark;
  private Date updateTime;
  private String updateBy;



}
