package com.mashang.asset.domain.entity;


import lombok.Data;

import java.util.Date;
@Data
public class AssetUnit {

  private Long unitId;
  private String unitCode;
  private String unitName;
  private String remark;
  private Long status;
  private Date createTime;
  private String createBy;
  private Date updateTime;
  private String updateBy;



}
