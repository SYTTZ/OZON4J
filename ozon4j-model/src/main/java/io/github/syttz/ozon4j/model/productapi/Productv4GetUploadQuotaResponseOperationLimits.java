package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 货物处理的限制.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Productv4GetUploadQuotaResponseOperationLimits {

    /**
     * 产品数量可以在一分钟内创造.
     */
    @JsonProperty("limit")
    private Long limit;

    @JsonProperty("limit_type")
    private Productv4GetUploadQuotaResponseOperationLimitsLimitTypeEnum limitType;
}
