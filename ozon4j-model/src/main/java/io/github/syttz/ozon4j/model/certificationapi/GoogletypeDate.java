package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 证书的有效期. 没有之前的{@code params.issue_date}. 如果指定了{@code infinite},请不要传输设置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GoogletypeDate {

    /**
     * 现在是个天.
     *
     * 取值范围：最小值 0，最大值 31。
     */
    @JsonProperty("day")
    private Integer day;

    /**
     * 一个月.
     *
     * 取值范围：最小值 0，最大值 12。
     */
    @JsonProperty("month")
    private Integer month;

    /**
     * 一年.
     *
     * 取值范围：最小值 0，最大值 9999。
     */
    @JsonProperty("year")
    private Integer year;
}
