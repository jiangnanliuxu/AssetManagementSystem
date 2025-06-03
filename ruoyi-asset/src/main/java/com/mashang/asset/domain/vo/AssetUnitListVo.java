package com.mashang.asset.domain.vo;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel("资产单位列表")
public class AssetUnitListVo {

  @ApiModelProperty(value = "单位id",required = true)
  @NotNull(message = "单位id不能为空")
  private Long unitId;
  @ApiModelProperty("单位编码")
  private String unitCode;
  @ApiModelProperty(value = "单位名称",required = true)
  @NotBlank(message = "单位名称不能为空")
  private String unitName;
  @ApiModelProperty("单位状态")
  private Long status;
  @ApiModelProperty("单位创建人")
  private String createBy;
  @ApiModelProperty("单位创建时间")
  private Date createTime;



}
