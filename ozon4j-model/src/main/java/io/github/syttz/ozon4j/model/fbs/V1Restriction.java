package io.github.syttz.ozon4j.model.fbs;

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
public class V1Restriction {

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 限制最大重量在克里.
     */
    @JsonProperty("max_posting_weight")
    private Double maxPostingWeight;

    /**
     * 限制在公斤的最小重量.
     */
    @JsonProperty("min_posting_weight")
    private Double minPostingWeight;

    /**
     * 纬度限制在厘米.
     */
    @JsonProperty("width")
    private Double width;

    /**
     * 长度限制在厘米.
     */
    @JsonProperty("length")
    private Double length;

    /**
     * 限制高度在厘米.
     */
    @JsonProperty("height")
    private Double height;

    /**
     * 限制最大的运输费用.
     */
    @JsonProperty("max_posting_price")
    private Double maxPostingPrice;

    /**
     * 限制在卢布的最低运费.
     */
    @JsonProperty("min_posting_price")
    private Double minPostingPrice;
}
