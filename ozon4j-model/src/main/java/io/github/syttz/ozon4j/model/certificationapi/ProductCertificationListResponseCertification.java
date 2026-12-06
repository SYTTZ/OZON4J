package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductCertificationListResponseCertification {

    /**
     * 认证类目的名称.
     */
    @JsonProperty("category_name")
    private String categoryName;

    /**
     * 标志着必须的特征.
     */
    @JsonProperty("is_required")
    private Boolean isRequired;
}
