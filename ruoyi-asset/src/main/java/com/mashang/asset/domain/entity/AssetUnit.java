package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.mashang.asset.domain.model.BaseModel;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

@Data
public class AssetUnit extends BaseModel {

  @TableId(type = IdType.AUTO) //主键自增
  @Excel(name = "单位id")
  private Long unitId;
  @Excel(name = "单位编码")
  private String unitCode;
  @Excel(name = "单位名称")
  private String unitName;
  @Excel(name = "单位状态")
  private String status;



}
