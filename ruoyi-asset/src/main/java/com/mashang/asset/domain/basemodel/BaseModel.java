package com.mashang.asset.domain.basemodel;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel
public class BaseModel {
    @ApiParam("创建者")
    @TableField(fill = FieldFill.INSERT)
    private String createBy;
    @ApiParam("创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    @ApiParam("更新时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
    @ApiParam("更新者")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateBy;
    @ApiParam("备注")
    private String remark;
}
