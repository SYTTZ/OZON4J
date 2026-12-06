package io.github.syttz.ozon4j.model.betamethod;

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
public class Postingv2PostingDigitalListResponse {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 如果不是所有发送都回来了，则为 {@code true}
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 列出了发货物.
     */
    @JsonProperty("postings")
    private List<Postingv2PostingDigitalListResponsePostings> postings;
}
