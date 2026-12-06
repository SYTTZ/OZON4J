package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关闭点的细节.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeliveryDetailsDropOffPointDetails {

    /**
     * 停机点的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 唯一的省份标识符.
     */
    @JsonProperty("province_uuid")
    private String provinceUuid;

    @JsonProperty("timeslot")
    private V1fbpTimeslot timeslot;
}
