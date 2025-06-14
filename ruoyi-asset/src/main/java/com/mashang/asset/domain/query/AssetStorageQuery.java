package com.mashang.asset.domain.query;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class AssetStorageQuery {

    @NotNull(message = "入库数量不能为空")
    @Min(value = 1, message = "入库数量必须大于0")
    @ApiModelProperty("入库数量")
    private Long storageQuantity;

    @NotNull(message = "采购价格不能为空")
    @DecimalMin(value = "0.01", message = "采购价格必须大于0")
    @ApiModelProperty("采购价格")
    private Double purchasePrice;

    @NotNull(message = "采购日期不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ApiModelProperty("采购日期")
    private Date purchaseDate;

    @ApiModelProperty("采购id")
    private Long assetPurchaseId;

    @NotNull(message = "仓库ID不能为空")
    @ApiModelProperty("仓库ID")
    private Long warehouseId;

}
