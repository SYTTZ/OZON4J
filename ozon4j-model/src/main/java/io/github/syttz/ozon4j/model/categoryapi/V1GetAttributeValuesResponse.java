package io.github.syttz.ozon4j.model.categoryapi;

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
public class V1GetAttributeValuesResponse {

    /**
     * 答案中只有一部分的特征值返回的迹象: - {@code true} 使用新的 {@code last_value_id}参数进行重复查询,以获得其余的值; - {@code false} 答案包含所有特征值.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 标志的值.
     */
    @JsonProperty("result")
    private List<V1GetAttributeValuesResponseDictionaryValue> result;
}
