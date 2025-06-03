package com.mashang.asset.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("仓库信息列表")
public class AssetWarehouseListVo {

    @TableId(type = IdType.AUTO)
    @ApiModelProperty("仓库ID")
    private Long warehouseId;
    @ApiModelProperty("仓库名称")
    private String warehouseName;
    @ApiModelProperty("仓库地址")
    private String address;
    @ApiModelProperty("管理员id")
    private Long managerId;
    @ApiModelProperty("状态（1-正常，0-异常）")
    private Long status;
    @ApiModelProperty("创建时间")
    private Date createTime;
    @ApiModelProperty("创建者")
    private String createBy;

}
