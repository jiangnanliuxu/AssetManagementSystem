package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.asset.domain.model.BaseModel;
import lombok.Data;

import java.util.Date;

@Data
public class AssetCategory extends BaseModel {

  @TableId(type = IdType.AUTO) //主键自增
  private Long categoryId;
  private String categoryName;
  private String categoryCode;
  private String categoryType;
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
  private Long status;


}
