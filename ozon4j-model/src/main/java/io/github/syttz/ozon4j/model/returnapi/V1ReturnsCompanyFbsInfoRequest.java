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
public class V1ReturnsCompanyFbsInfoRequest {

    @JsonProperty("filter")
    private V1ReturnsCompanyFbsInfoRequestFilter filter;

    @JsonProperty("pagination")
    private ReturnsCompanyFbsInfoRequestPagination pagination;
}
