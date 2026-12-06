package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于向法人出售的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class RowItemLegalEntityDocument {

    /**
     * 账单号.
     */
    @JsonProperty("number")
    private String number;

    /**
     * 时间是 GGGG-MM-DD.
     */
    @JsonProperty("sale_date")
    private String saleDate;
}
