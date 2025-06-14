package com.mashang.asset.domain.parameter;

import com.mashang.asset.domain.model.BaseModel2;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel("资产入库信息")
public class AssetStorageInfo  {

    @ApiModelProperty(value = "采购项ID列表", required = true)
    @NotEmpty(message = "采购项ID不能为空")
    private Long assetPurchaseId;

    @ApiModelProperty("资产名称")
    private String assetName;

    @ApiModelProperty("资产数量")
    private Long assetQuantity;

    @ApiModelProperty("最低价格")
    private Double minPrice;

    @ApiModelProperty("最高价格")
    private Double maxPrice;

    @ApiModelProperty("计量单位")
    private String measuringUnit;

    @ApiModelProperty("型号")
    private String model;

    @ApiModelProperty("规格")
    private String specification;

    @ApiModelProperty("是否审核")
    private String auditStatus;

    @ApiModelProperty("是否提交")
    private String submitStatus;

    @ApiModelProperty("是否入库")
    private String storageStatus;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("入库数量")
    @NotNull(message = "入库数量不能为空")
    private Long storageQuantity;

    @ApiModelProperty("采购价格")
    @NotNull(message = "采购价格不能为空")
    private Double purchasePrice;

    @ApiModelProperty("采购数量")
    private Long purchaseQuantity;

    @ApiModelProperty("采购日期")
    @NotNull(message = "采购日期不能为空")
    private Date purchaseDate;

    @ApiModelProperty("仓库ID")
    @NotNull(message = "仓库不能为空")
    private Long warehouseId;

    @ApiModelProperty("更新者")
    private String updateBy;

    @ApiModelProperty("审核通过状态（0表示未通过审核，1表示已通过审核）")
    private String Opinion;


}
