package io.github.syttz.ozon4j.model.sellerrating;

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
public class GetFBSRatingIndexInfoV1ResponseIndexDynamics {

    /**
     * 时间是{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("date")
    private String date;

    /**
     * 错误指数的含义.
     */
    @JsonProperty("index_by_date")
    private Double indexByDate;

    /**
     * 错误处理的费用.
     */
    @JsonProperty("processing_costs_sum_by_date")
    private Double processingCostsSumByDate;
}
