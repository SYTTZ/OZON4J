package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 其他交通运输公司的运输细节.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DirectDetailsByTplDetails {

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
