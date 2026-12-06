package io.github.syttz.ozon4j.model.warehouseapi;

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
public class ReturnSettingReturnPointWorkingDays {

    @JsonProperty("day")
    private ReturnSettingReturnPointWorkingDaysDayEnum day;

    /**
     * 时间开始了.
     *
     * 格式： HH:MM
     */
    @JsonProperty("from")
    private String from;

    /**
     * 时间结束.
     *
     * 格式： HH:MM
     */
    @JsonProperty("to")
    private String to;
}
