package com.mashang.asset.domain.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import java.util.Date;
@ApiModel("资产供应商列表返回参数")
@Data
public class AssetSupplierLIstVo {
    @ApiParam("供应商ID")
    private Long supplierId;
    @ApiParam("供应商名称")
    private String supplierName;
    @ApiParam("供应商类型")
    private String type;
    @ApiParam("供应商地址")
    private String address;
    @ApiParam("供应商电话")
    private String phone;
    @ApiParam("供应商状态")
    private Long status;
    @ApiParam("创建者")
    private String createBy;
    @ApiParam("创建时间")
    private Date createTime;

}
