package io.github.syttz.ozon4j.model.brandapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class BrandCompanyCertificationListResponseBrandCertificationResult {

    /**
     * 认证品牌的信息.
     */
    @JsonProperty("brand_certification")
    private List<BrandCompanyCertificationListResponseBrandCertification> brandCertification;

    /**
     * 总数是品牌.
     */
    @JsonProperty("total")
    private Long total;
}
