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
public class V1WarehouseFBSUpdateReturnPointListResponseWorkingDays {

    @JsonProperty("day")
    private V1WarehouseFBSUpdateReturnPointListResponseWorkingDaysDayEnum day;

    /**
     * 时间开始了.
     */
    @JsonProperty("from")
    private String from;

    /**
     * 时间结束.
     */
    @JsonProperty("to")
    private String to;
}
