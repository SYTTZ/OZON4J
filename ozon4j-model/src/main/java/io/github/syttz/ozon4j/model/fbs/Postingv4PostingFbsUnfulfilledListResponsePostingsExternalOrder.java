package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于外端的订单信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsUnfulfilledListResponsePostingsExternalOrder {

    /**
     * 如果从外部平台订单，则为 {@code true}
     */
    @JsonProperty("is_external")
    private Boolean isExternal;

    /**
     * 订单的平台名称.
     */
    @JsonProperty("platform_name")
    private String platformName;
}
