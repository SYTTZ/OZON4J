package io.github.syttz.ozon4j.model.sellerinfo;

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
public class V1SellerOzonLogisticsInfoResponse {

    /**
     * 可用的方案类型: - {@code UNKNOWN} 未确定, - {@code FBO}, - {@code FBS}.
     *
     * 默认值：UNKNOWN
     */
    @JsonProperty("available_schemas")
    private List<SellerOzonLogisticsInfoResponseAvailableSchemasEnum> availableSchemas;

    /**
     * 如果臭氧 交货已连接，则为 {@code true}
     */
    @JsonProperty("ozon_logistics_enabled")
    private Boolean ozonLogisticsEnabled;
}
