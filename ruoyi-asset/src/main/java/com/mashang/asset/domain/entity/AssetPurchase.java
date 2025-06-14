package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.mashang.asset.domain.model.BaseModel;
import com.mashang.asset.domain.model.BaseModel2;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
public class AssetPurchase extends BaseModel2 {
  @TableId(type = IdType.AUTO)
  private Long assetPurchaseId;
  @ApiModelProperty("仓库ID")
  private Long warehouseId;
  @ApiModelProperty("计量单位ID")
  private Long unitId;
  @ApiModelProperty("资产名称")
  private String assetName;
  @ApiModelProperty("提交状态（0表示未提交，1表示已提交）")
  private Long submitStatus;
  @ApiModelProperty("审核状态（0表示未审核，1表示已审核）")
  private Long auditStatus;
  @ApiModelProperty("入库状态（0表示未入库，1表示已入库）")
  private Long storageStatus;
  @ApiModelProperty("审核通过状态（0表示未通过审核，1表示已通过审核）")
  private Long Opinion;
  @ApiModelProperty("采购价")
  private Double purchasePrice;
  @ApiModelProperty("销售价")
  private Double salePrice;
  @ApiModelProperty("采购数量")
  private Long purchaseQuantity;
  @ApiModelProperty("采购日期")
  private Date purchaseDate;
  @ApiModelProperty("入库数量")
  private Long storageQuantity;
  @ApiModelProperty("分类")
  private String classification;
  @ApiModelProperty("规格")
  private String specification;
  @ApiModelProperty("型号")
  private String model;
  @ApiModelProperty("尺寸")
  private String size;
  @ApiModelProperty("材质")
  private String quality;
  @ApiModelProperty("使用范围")
  private String usableRange;
  @ApiModelProperty("默认仓库")
  private String defaultRepository;
  @ApiModelProperty("供应商ID")
  private Long supplierId;
  @ApiModelProperty("计量单位")
  private String measuringUnit;
  @ApiModelProperty("包装单位")
  private String packingUnit;
  @ApiModelProperty("采购原因")
  private String purchaseReason;
  @TableLogic //逻辑删除标识
  private String delFlag;


  @TableField(exist = false)
  private AssetSupplier assetSupplier;
  @TableField(exist = false)
  private AssetCategory assetCategory;

}
