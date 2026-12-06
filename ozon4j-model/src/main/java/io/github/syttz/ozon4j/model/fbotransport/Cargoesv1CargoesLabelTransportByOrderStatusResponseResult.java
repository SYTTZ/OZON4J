package io.github.syttz.ozon4j.model.fbotransport;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交通运输的标签.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Cargoesv1CargoesLabelTransportByOrderStatusResponseResult {

    /**
     * 链接到标签的PDF文件.
     */
    @JsonProperty("file_url")
    private String fileUrl;

    /**
     * 没有标签的货物.
     */
    @JsonProperty("skipped_supplies_ids")
    private List<Long> skippedSuppliesIds;
}
