package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V1AssemblyCarriagePostingListResponse {

    /**
     * 如果可以大量打印标签，则为 {@code true}
     */
    @JsonProperty("can_print_mass_label")
    private Boolean canPrintMassLabel;

    /**
     * 如果设置空,则数据就没有了.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 列出了发货物.
     */
    @JsonProperty("postings")
    private List<V1AssemblyCarriagePostingListResponsePosting> postings;
}
