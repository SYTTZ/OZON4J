package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 货物供应组件.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyContent {

    /**
     * 商品组件的标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    /**
     * 原因是不能改变供应的商品组成: - {@code UNSPECIFIED} 未确定; - {@code INCORRECT_SUPPLY_STATE} 不正确的供应状态; - {@code DEADLINE} 供应过期; - {@code UTD_IS_UPLOADED}  已上传的电子设备; - {@code STORAGE_WAREHOUSE_IS_NOT_WMS} 不正确的存储库; - {@code CONTRACT_IS_NOT_VALID_FOR_HANDLING_ORDERS} 不有效的供应申请处理合同; - {@code SUPPLY_IS_VIRTUAL} 虚拟的供应; - 货物不属于卖家; - 货物不属于卖家.
     */
    @JsonProperty("can_not_set_reasons")
    private List<ContentCanNotEditSupplyContentReasonEnum> canNotSetReasons;

    /**
     * 如果可以改变供应的商品组成，则为 {@code true}
     */
    @JsonProperty("can_set")
    private Boolean canSet;
}
