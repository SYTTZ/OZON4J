package io.github.syttz.ozon4j.model.draftdrop;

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
public class V1FbpDraftDropOffDlvEditRequest {

    /**
     * 交货日期.
     */
    @JsonProperty("drop_off_date")
    private String dropOffDate;

    /**
     * 停机点的标识符.
     */
    @JsonProperty("drop_off_point_id")
    private Long dropOffPointId;

    /**
     * 唯一的省份标识符.
     */
    @JsonProperty("drop_off_province_uuid")
    private String dropOffProvinceUuid;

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
}
