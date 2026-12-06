package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 符合要求类型的列表.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V2ProductCertificateAccordanceTypesResponseResult {

    /**
     * 基本的符合要求.
     */
    @JsonProperty("base")
    private List<V2ProductCertificateAccordanceTypesResponseType> base;

    /**
     * 符合危险商品的类型.
     */
    @JsonProperty("hazard")
    private List<V2ProductCertificateAccordanceTypesResponseType> hazard;
}
