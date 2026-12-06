package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 证书的列表.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1ProductCertificateListResponseResult {

    /**
     * 证书的信息.
     */
    @JsonProperty("certificates")
    private List<V1Certificate> certificates;

    /**
     * 页面数量.
     */
    @JsonProperty("page_count")
    private Integer pageCount;
}
