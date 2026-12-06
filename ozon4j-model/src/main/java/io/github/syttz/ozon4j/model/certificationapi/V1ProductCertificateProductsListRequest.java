package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 以下字段组至少提供一组：`page` + `page_size`；`limit`。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1ProductCertificateProductsListRequest {

    /**
     * 证书的标识符.
     */
    @JsonProperty("certificate_id")
    private Integer certificateId;

    /**
     * 在页面上最后值的标识符. 在第一个查询时,请空置这个字段.
     */
    @JsonProperty("last_id")
    private Long lastId;

    /**
     * 页面上的值数量.
     *
     * 取值范围：最小值 1，最大值 1000。
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 检查状态,在与证书联系时.
     */
    @JsonProperty("product_status_code")
    private String productStatusCode;

    /**
     * 列表的页面号码. 最少值为 1.
     *
     * 已废弃
     */
    @JsonProperty("page")
    private Integer page;

    /**
     * 页面上的物体数量.
     *
     * 取值范围：最小值 1，最大值 100。
     *
     * 已废弃
     */
    @JsonProperty("page_size")
    private Integer pageSize;
}
