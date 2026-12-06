package io.github.syttz.ozon4j.model.returnsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 收藏所,回归的地方.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetReturnsListResponsePlacetarget {

    /**
     * 仓库标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 他们的名字.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 现在,我有个地址.
     */
    @JsonProperty("address")
    private String address;
}
