package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交通公司的设置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReturnSettingTransportCompanyDetails {

    /**
     * 交通公司的名称.
     */
    @JsonProperty("transport_company_names")
    private List<String> transportCompanyNames;

    /**
     * 交通公司的邮件索引.
     */
    @JsonProperty("zipcode")
    private String zipcode;
}
