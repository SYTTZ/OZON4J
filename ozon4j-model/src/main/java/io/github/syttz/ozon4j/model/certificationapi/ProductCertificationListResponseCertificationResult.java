package io.github.syttz.ozon4j.model.certificationapi;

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
public class ProductCertificationListResponseCertificationResult {

    /**
     * 关于认证类目的信息.
     */
    @JsonProperty("certification")
    private List<ProductCertificationListResponseCertification> certification;

    /**
     * 只有一个类目.
     */
    @JsonProperty("total")
    private Long total;
}
