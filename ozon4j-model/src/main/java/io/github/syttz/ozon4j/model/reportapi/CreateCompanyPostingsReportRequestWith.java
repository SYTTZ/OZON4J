package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 需要添加答案的额外字段.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateCompanyPostingsReportRequestWith {

    /**
     * 要回答后,添加更多信息，请传 {@code true}
     */
    @JsonProperty("additional_data")
    private Boolean additionalData;

    /**
     * 要输出{@code filter.delivery_schema = fbs}值,否则会带来错误.，请传 {@code true}
     */
    @JsonProperty("analytics_data")
    private Boolean analyticsData;

    /**
     * 要回答后,添加买方的信息，请传 {@code true}
     */
    @JsonProperty("customer_data")
    private Boolean customerData;

    /**
     * 要回答珠宝产品的信息，请传 {@code true}
     */
    @JsonProperty("jewelry_codes")
    private Boolean jewelryCodes;
}
