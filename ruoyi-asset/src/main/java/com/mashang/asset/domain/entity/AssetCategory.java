package com.mashang.asset.domain.entity;


import lombok.Data;

import java.util.Date;

@Data
public class AssetCategory {

  private Long categoryId;
  private String categoryName;
  private String categoryCode;
  private String specification;
  private String model;
  private String size;
  private String quality;
  private String usableRange;
  private String defaultRepository;
  private Double purchasePrice;
  private Double salesPrice;
  private String materialImags;
  private Long supplierId;
  private Date createTime;
  private String createBy;
  private Date updateTime;
  private String updateBy;
  private String materialDiagram;
  private Long status;


}
