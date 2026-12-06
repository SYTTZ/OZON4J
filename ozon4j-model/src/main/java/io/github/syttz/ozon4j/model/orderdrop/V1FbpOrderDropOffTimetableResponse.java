package io.github.syttz.ozon4j.model.orderdrop;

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
public class V1FbpOrderDropOffTimetableResponse {

    /**
     * 关于停机站工作时间表的信息.
     */
    @JsonProperty("calendar")
    private List<V1FbpOrderDropOffTimetableResponseCalendar> calendar;
}
