package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class DeliveryMethodCarriage {

    /**
     * 如果在出货中有需要在送往白俄罗斯时添加文件的商品，则为 {@code true}
     */
    @JsonProperty("all_blr_traceable")
    private Boolean allBlrTraceable;

    /**
     * 随着发货可行的操作: - {@code create} 可以创建发货; - {@code get_details} 可以获取发货信息; - {@code get_assembly_list} 可以获取选项单.
     */
    @JsonProperty("available_actions")
    private List<String> availableActions;

    /**
     * 货物量在升中.
     */
    @JsonProperty("carriage_volume")
    private Double carriageVolume;

    /**
     * 如果{@code 0} 是可以创建的运输.
     */
    @JsonProperty("id")
    private Long id;

    @JsonProperty("pickup_fee")
    private CarriagePickupFee pickupFee;

    /**
     * 货物数量
     */
    @JsonProperty("postings_count")
    private Integer postingsCount;

    /**
     * 运输中的量子数量.
     */
    @JsonProperty("quantum_count")
    private Integer quantumCount;

    /**
     * 要求的方法和日期的出货状态.
     */
    @JsonProperty("status")
    private String status;
}
