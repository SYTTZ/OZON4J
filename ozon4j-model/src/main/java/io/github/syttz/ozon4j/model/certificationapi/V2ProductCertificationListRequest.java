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
public class V2ProductCertificationListRequest {

    /**
     * 页面号码.
     */
    @JsonProperty("page")
    private Long page;

    /**
     * 页面上的元素数量.
     *
     * 取值范围：最小值 1，最大值 1000。
     */
    @JsonProperty("page_size")
    private Long pageSize;
}
