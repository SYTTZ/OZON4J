package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 产品量有限.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetUploadQuotaResponseTotal {

    /**
     * 您可以在个人帐户创建的商品数量.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 现在已经创造了多少产品.
     */
    @JsonProperty("usage")
    private Long usage;
}
