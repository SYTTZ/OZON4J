package io.github.syttz.ozon4j.model.orderdirect;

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
public class Fbpv1FbpOrderDirectTplDlvEditRequest {

    /**
     * 草稿的最新版本.
     */
    @JsonProperty("row_version")
    private Long rowVersion;

    /**
     * 供应申请的标识符.
     */
    @JsonProperty("supply_id")
    private String supplyId;

    /**
     * 发货单号.
     */
    @JsonProperty("tracking_number")
    private String trackingNumber;

    /**
     * 交通公司的名称.
     */
    @JsonProperty("transport_company_name")
    private String transportCompanyName;
}
