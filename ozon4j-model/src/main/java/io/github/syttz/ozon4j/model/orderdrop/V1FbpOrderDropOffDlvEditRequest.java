package io.github.syttz.ozon4j.model.orderdrop;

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
public class V1FbpOrderDropOffDlvEditRequest {

    /**
     * 交货到达的日期.
     */
    @JsonProperty("drop_off_date")
    private String dropOffDate;

    /**
     * 草稿的最新版本.
     */
    @JsonProperty("row_version")
    private Long rowVersion;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private String supplyId;
}
