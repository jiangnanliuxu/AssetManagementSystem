package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.asset.domain.model.BaseModel;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.util.Date;

@Data
public class AssetCategory extends BaseModel {

  @TableId(type = IdType.AUTO) //主键自增
  @Excel(name = "品类id")
  private Long categoryId;
  @Excel(name = "供应商id")
  private Long supplierId;
  @Excel(name = "单位id")
  private Long unitId;
  @Excel(name = "仓库id")
  private Long warehouseId;
  @Excel(name = "品类名称")
  private String categoryName;
  @Excel(name = "品类编码")
  private String categoryCode;
  @Excel(name = "类型")
  private String categoryType;
  @Excel(name = "规格")
  private String specification;
  @Excel(name = "型号")
  private String model;
  @Excel(name = "尺寸")
  private String size;
  @Excel(name = "材质")
  private String quality;
  @Excel(name = "使用范围")
  private String usableRange;
  @Excel(name = "默认仓库")
  private String defaultRepository;
  @Excel(name = "采购价")
  private Double purchasePrice;
  @Excel(name = "销售价")
  private Double salesPrice;
  @Excel(name = "物料图片")
  private String materialImags;
  @Excel(name = "状态（0-正常,1-停用）")
  private String status;


}
