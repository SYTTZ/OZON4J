package io.github.syttz.ozon4j.model.returnapi;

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
public class V1GiveoutListRequest {

    /**
     * 页面上最后一个值的标识符.
     */
    @JsonProperty("last_id")
    private Long lastId;

    /**
     * 答案中的元素数量.
     */
    @JsonProperty("limit")
    private Long limit;
}
