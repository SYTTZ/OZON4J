package io.github.syttz.ozon4j.model.fbosupply;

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
public class DraftCreateInfoResponseError {

    @JsonProperty("error_message")
    private ErrorErrorMessageEnum errorMessage;

    /**
     * 错误的原因: - {@code UNSPECIFIED} 未确定; - {@code ALL_ITEMS_COUNT_INVALID} 在商品组合中超过5000 SKU; - {@code ALL_ITEMS_VOLUME_INVALID} 在商品组合中商品量超过100 000升; - {@code ALL_BUNDLES_EMPTY} 商品组合空; - {@code HAS_EMPTY_BUNDLE} 至少1个商品组合在图案中空; - {@code DISABLED_FOR_SELLER} 快递运输已关闭给卖家; - {@code NO_ACTIVE_SELLER_WAREHOUSE} 至少没有1个卖家的活跃仓库; - 卖家的仓库不存在; - 货物组合太小,无法出货.
     */
    @JsonProperty("error_reasons")
    private List<DraftCreateInfoResponseErrorErrorReasonEnum> errorReasons;

    /**
     * 验证错误.
     */
    @JsonProperty("items_validation")
    private List<ErrorItemsValidation> itemsValidation;

    /**
     * 位置集群的标识符.
     */
    @JsonProperty("macrolocal_cluster_ids")
    private List<Long> macrolocalClusterIds;

    /**
     * 错误的消息.
     */
    @JsonProperty("message")
    private String message;

    /**
     * 商品标识符列表  SKU.
     */
    @JsonProperty("skus")
    private List<Long> skus;
}
