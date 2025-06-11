package com.mashang.asset.domain.vo;

import com.mashang.asset.domain.parameter.AssetPurchaseListParameter;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
public class MsTableDataVo implements Serializable{

        private static final long serialVersionUID = 1L;

        /** 总记录数 */
        @ApiModelProperty("总记录数")
        private long total;

        /** 列表数据 */
        @ApiModelProperty("列表数据")
        private List<AssetPurchaseListParameter> rows;

        /** 消息状态码 */
        @ApiModelProperty("消息状态码")
        private int code;

        /** 消息内容 */
        @ApiModelProperty("消息内容")
        private String msg;

        public MsTableDataVo(List<AssetPurchaseListParameter> msTablePageVos, Long total) {
            this.total = total;
            this.rows = msTablePageVos;
        }
    }
