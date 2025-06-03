package com.mashang.asset.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.mashang.asset.domain.model.BasicModel;
import lombok.Data;

@Data
public class AssetUnit extends BasicModel {

  @TableId(type = IdType.AUTO) //主键自增
  private Long unitId;
  private String unitCode;
  private String unitName;
  private Long status;
  @TableLogic //逻辑删除的标识
  private String delFlag;



}
