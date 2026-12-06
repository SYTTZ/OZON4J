package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 根据rFBS的计算.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DetailsRfbsDetails {

    /**
     * 总额.
     */
    @JsonProperty("total")
    private Double total;

    /**
     * 收购者发送的账单.
     */
    @JsonProperty("transfer_delivery")
    private Double transferDelivery;

    /**
     * 返回给买家的转账.
     */
    @JsonProperty("transfer_delivery_return")
    private Double transferDeliveryReturn;

    /**
     * 交货费用补偿.
     */
    @JsonProperty("compensation_delivery_return")
    private Double compensationDeliveryReturn;

    /**
     * 部分补偿给买家.
     */
    @JsonProperty("partial_compensation")
    private Double partialCompensation;

    /**
     * 部分补偿还.
     */
    @JsonProperty("partial_compensation_return")
    private Double partialCompensationReturn;
}
