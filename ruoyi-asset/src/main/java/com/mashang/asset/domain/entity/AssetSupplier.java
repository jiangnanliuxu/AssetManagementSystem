package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.mashang.asset.domain.model.BaseModel;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.util.Date;
@Data
public class AssetSupplier extends BaseModel {

  @TableId(type = IdType.AUTO)
  @Excel(name = "供应商编号", sort=Integer.MAX_VALUE)
  private Long supplierId;
  @Excel(name = "供应商名称")
  private String supplierName;
  @Excel(name = "供应商类型")
  private String type;
  @Excel(name = "供应商地址")
  private String address;
  @Excel(name = "供应商地址ID")
  private Long addressId;
  @Excel(name = "供应商地址详情")
  private String addressDtl;
  @Excel(name = "供应商电话")
  private String phone;
  @Excel(name = "供应商状态" ,readConverterExp = "状态（1: 正常, 0: 异常）")
  private Long status;


}
