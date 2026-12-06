package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于运输方式的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsUnfulfilledListResponsePostingsDeliveryMethod {

    /**
     * 运输方式标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 运输方式的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 交货服务.
     */
    @JsonProperty("tpl_provider")
    private String tplProvider;

    /**
     * 交货服务的标识符.
     */
    @JsonProperty("tpl_provider_id")
    private Long tplProviderId;

    /**
     * 仓库名称.
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
