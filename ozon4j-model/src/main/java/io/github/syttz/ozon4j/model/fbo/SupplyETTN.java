package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 电子信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyETTN {

    /**
     * 如果电子TTN有效，则为 {@code true}
     */
    @JsonProperty("contains_valid")
    private Boolean containsValid;

    /**
     * 如果需要电子电报，则为 {@code true}
     */
    @JsonProperty("is_required")
    private Boolean isRequired;

    /**
     * 如果电子信息记录已加载，则为 {@code true}
     */
    @JsonProperty("is_uploaded")
    private Boolean isUploaded;
}
