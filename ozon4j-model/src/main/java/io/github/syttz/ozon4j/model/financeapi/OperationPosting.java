package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于发送信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class OperationPosting {

    /**
     * 交付方案: - {@code FBO} 从Ozon仓库到达, - {@code FBS} 从自己的仓库到达, - {@code CROSSBORDER} 从国外到达, - {@code RFBS} 从卖家选择的出货, - {@code FBP} 从Ozon的合作仓库到达, - {@code FBOECONOMY} 从Ozon仓库到达经济货物, - {@code FBSECONOMY} 从自己的仓库到达经济货物.
     */
    @JsonProperty("delivery_schema")
    private String deliverySchema;

    /**
     * 收件收件日期.
     */
    @JsonProperty("order_date")
    private String orderDate;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
