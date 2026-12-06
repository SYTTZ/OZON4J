package io.github.syttz.ozon4j.model.returnsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetReturnsListResponseReturnsItem {

    /**
     * 关于本件的信息.
     */
    @JsonProperty("exemplars")
    private List<GetReturnsListResponseExemplar> exemplars;

    /**
     * 返回标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 卖家的标识符.
     */
    @JsonProperty("company_id")
    private Long companyId;

    /**
     * 退款或取消的原因.
     */
    @JsonProperty("return_reason_name")
    private String returnReasonName;

    /**
     * 返回类型:{@code Cancellation} - 取消 (交付前);{@code FullReturn} - 交付时完全拒绝;{@code PartialReturn} - 交付时部分拒绝;{@code ClientReturn} - 客户返回 (交付后);{@code Unknown} - 技术返回.
     */
    @JsonProperty("type")
    private String type;

    /**
     * 返回方案:{@code FBS};{@code FBO}.
     */
    @JsonProperty("schema")
    private String schema;

    /**
     * 订单的标识符.
     */
    @JsonProperty("order_id")
    private Long orderId;

    /**
     * 订单号码.
     */
    @JsonProperty("order_number")
    private String orderNumber;

    @JsonProperty("place")
    private GetReturnsListResponsePlacenow place;

    @JsonProperty("target_place")
    private GetReturnsListResponsePlacetarget targetPlace;

    @JsonProperty("storage")
    private GetReturnsListResponseStorage storage;

    @JsonProperty("product")
    private GetReturnsListResponseProduct product;

    @JsonProperty("logistic")
    private GetReturnsListResponseLogistic logistic;

    @JsonProperty("visual")
    private GetReturnsListResponseVisual visual;

    @JsonProperty("additional_info")
    private GetReturnsListResponseAdditionalInfo additionalInfo;

    /**
     * 之前的回归标识符.
     */
    @JsonProperty("source_id")
    private Long sourceId;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 始发行的线索码.
     */
    @JsonProperty("clearing_id")
    private Long clearingId;

    /**
     * 返回原始发射的条码.
     */
    @JsonProperty("return_clearing_id")
    private Long returnClearingId;

    @JsonProperty("compensation_status")
    private GetReturnsListResponseCompensation compensationStatus;

    @JsonProperty("courier_delivery")
    private Sellerreturnsv1GetReturnsListResponseReturnsItemCourierDelivery courierDelivery;
}
