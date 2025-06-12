package com.mashang.asset.domain.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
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
    private Long storageQuantity;

    @NotNull(message = "采购价格不能为空")
    @DecimalMin(value = "0.01", message = "采购价格必须大于0")
    private Double purchasePrice;

    @NotNull(message = "采购日期不能为空")
    @Excel(name = "采购日期", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date purchaseDate;

    @NotNull(message = "仓库ID不能为空")
    private Long warehouseId;

}
