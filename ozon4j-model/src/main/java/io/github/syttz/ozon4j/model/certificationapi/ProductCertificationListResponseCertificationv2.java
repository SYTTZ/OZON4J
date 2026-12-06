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
public class ProductCertificationListResponseCertificationv2 {

    /**
     * 认证类目的标识符.
     */
    @JsonProperty("category_id")
    private Long categoryId;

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

    /**
     * 认证类型的类型标识符.
     */
    @JsonProperty("type_id")
    private Long typeId;

    /**
     * 认证类型的类型名称.
     */
    @JsonProperty("type_name")
    private String typeName;
}
