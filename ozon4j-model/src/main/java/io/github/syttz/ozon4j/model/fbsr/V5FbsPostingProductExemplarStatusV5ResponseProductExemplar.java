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
public class V5FbsPostingProductExemplarStatusV5ResponseProductExemplar {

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
     * 检查货物海关申报的状态.
     */
    @JsonProperty("gtd_check_status")
    private String gtdCheckStatus;

    /**
     * 检查货物海关申报时的错误代码.
     */
    @JsonProperty("gtd_error_codes")
    private List<String> gtdErrorCodes;

    /**
     * 没有显示的海关申报号码 (GTD) 的标志.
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
    private List<V5FbsPostingProductExemplarStatusV5ResponseProductExemplarMark> marks;

    /**
     * 商品批发的注册号码 (RNPT).
     */
    @JsonProperty("rnpt")
    private String rnpt;

    /**
     * 检查商品批发注册号码的状态.
     */
    @JsonProperty("rnpt_check_status")
    private String rnptCheckStatus;

    /**
     * 检查批量注册号码时的错误代码.
     */
    @JsonProperty("rnpt_error_codes")
    private List<String> rnptErrorCodes;

    /**
     * 实际重量.
     */
    @JsonProperty("weight")
    private Double weight;

    /**
     * 实际体重检查状态.
     */
    @JsonProperty("weight_check_status")
    private String weightCheckStatus;

    /**
     * 检测实际体重时的错误代码.
     */
    @JsonProperty("weight_error_codes")
    private List<String> weightErrorCodes;
}
