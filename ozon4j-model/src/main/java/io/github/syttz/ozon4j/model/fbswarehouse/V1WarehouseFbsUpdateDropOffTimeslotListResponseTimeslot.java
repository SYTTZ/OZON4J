package io.github.syttz.ozon4j.model.fbswarehouse;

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
public class V1WarehouseFbsUpdateDropOffTimeslotListResponseTimeslot {

    /**
     * 收购时间结束的当地时间.
     */
    @JsonProperty("acceptance_end_time_local")
    private String acceptanceEndTimeLocal;

    /**
     * 地方时间开始收购.
     */
    @JsonProperty("acceptance_start_time_local")
    private String acceptanceStartTimeLocal;

    /**
     * 时间开始时刻.
     */
    @JsonProperty("from")
    private String from;

    /**
     * 时间段的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 时间结束.
     */
    @JsonProperty("to")
    private String to;
}
