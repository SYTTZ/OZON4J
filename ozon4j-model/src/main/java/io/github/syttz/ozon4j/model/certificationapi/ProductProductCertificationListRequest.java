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
public class ProductProductCertificationListRequest {

    /**
     * 查询中返回的页面号码.
     */
    @JsonProperty("page")
    private Integer page;

    /**
     * 页面上的元素数量.
     */
    @JsonProperty("page_size")
    private Integer pageSize;
}
