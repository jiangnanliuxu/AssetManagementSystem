package com.mashang.asset.domain.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import java.util.Date;
@ApiModel("资产供应商列表返回参数")
@Data
public class AssetSupplierLIstVo {
    @ApiModelProperty("供应商ID")
    private Long supplierId;
    @ApiModelProperty("供应商名称")
    private String supplierName;
    @ApiModelProperty("供应商类型")
    private String type;
    @ApiModelProperty("供应商地址ID")
    private Long addressId;
    @ApiModelProperty("供应商地址详情")
    private String addressDtl;
    @ApiModelProperty("供应商地址")
    private String address;
    @ApiModelProperty("供应商电话")
    private String phone;
    @ApiModelProperty("供应商状态")
    private Long status;
    @ApiModelProperty("创建者")
    private String createBy;
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

}
