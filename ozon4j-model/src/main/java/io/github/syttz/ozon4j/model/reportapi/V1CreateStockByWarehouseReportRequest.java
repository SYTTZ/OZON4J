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
public class V1CreateStockByWarehouseReportRequest {

    @JsonProperty("language")
    private ReportLanguage language;

    /**
     * 仓库标识符. 查询中的值限制. 最多是50.
     *
     * 长度：最多 50 个字符。
     */
    @JsonProperty("warehouseId")
    private List<Long> warehouseId;
}
