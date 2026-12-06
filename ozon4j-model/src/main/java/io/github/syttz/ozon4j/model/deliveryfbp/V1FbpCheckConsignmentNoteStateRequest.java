package io.github.syttz.ozon4j.model.deliveryfbp;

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
public class V1FbpCheckConsignmentNoteStateRequest {

    /**
     * 交通卡的标识符.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private String supplyId;
}
