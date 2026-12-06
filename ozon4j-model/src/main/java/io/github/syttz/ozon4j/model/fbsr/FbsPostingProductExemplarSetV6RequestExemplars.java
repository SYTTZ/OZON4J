package io.github.syttz.ozon4j.model.fbsr;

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
public class FbsPostingProductExemplarSetV6RequestExemplars {

    /**
     * 标识器.
     */
    @JsonProperty("exemplar_id")
    private Long exemplarId;

    /**
     * 货物海关申报号 (GTD)
     */
    @JsonProperty("gtd")
    private String gtd;

    /**
     * 没有显示货物海关申报号码的标志.
     */
    @JsonProperty("is_gtd_absent")
    private Boolean isGtdAbsent;

    /**
     * 没有显示出货物批发注册号码的标志.
     */
    @JsonProperty("is_rnpt_absent")
    private Boolean isRnptAbsent;

    /**
     * 一份标本中的控制标识 (KIS) 和其他标记.
     */
    @JsonProperty("marks")
    private List<ExemplarsMarks> marks;

    /**
     * 商品批发的注册号码 (RNPT).
     */
    @JsonProperty("rnpt")
    private String rnpt;

    /**
     * 实际重量.
     */
    @JsonProperty("weight")
    private Double weight;
}
