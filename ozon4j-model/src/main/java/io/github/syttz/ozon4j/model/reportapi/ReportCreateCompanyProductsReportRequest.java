package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReportCreateCompanyProductsReportRequest {

    @JsonProperty("language")
    private ReportLanguage language;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private List<String> offerId;

    /**
     * 搜索记录内容,检查是否存在.
     */
    @JsonProperty("search")
    private String search;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private List<Long> sku;

    @JsonProperty("visibility")
    private ReportCreateCompanyProductsReportRequestVisibility visibility;
}
