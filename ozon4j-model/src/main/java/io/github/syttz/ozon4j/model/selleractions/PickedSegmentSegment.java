package io.github.syttz.ozon4j.model.selleractions;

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
public class PickedSegmentSegment {

    /**
     * 部分的描述.
     */
    @JsonProperty("description")
    private String description;

    /**
     * 部分标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 部分的名称.
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("type")
    private PickedSegmentSegmentTypeEnum type;
}
