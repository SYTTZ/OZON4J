package io.github.syttz.ozon4j.model.orderpickup;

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
public class V1FbpOrderPickUpDlvEditResponse {

    @JsonProperty("error")
    private io.github.syttz.ozon4j.model.orderdirect.V1OrderValidationError error;

    /**
     * 如果有错误，则为 {@code true}
     */
    @JsonProperty("is_error")
    private Boolean isError;

    /**
     * 草稿的最新版本.
     */
    @JsonProperty("row_version")
    private Long rowVersion;
}
