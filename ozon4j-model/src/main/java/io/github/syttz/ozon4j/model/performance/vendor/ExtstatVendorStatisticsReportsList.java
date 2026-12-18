package io.github.syttz.ozon4j.model.performance.vendor;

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
public class ExtstatVendorStatisticsReportsList {

    /**
     * Информация об отчётах.
     */
    @JsonProperty("items")
    private List<VendorStatisticsReportsListItem> items;

    /**
     * Количество отчётов.
     */
    @JsonProperty("total")
    private Long total;
}
