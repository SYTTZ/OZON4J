package io.github.syttz.ozon4j.model.fbs;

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
public class V3FbsPostingProductExemplarInfoV3 {

    /**
     * 标识器.
     */
    @JsonProperty("exemplar_id")
    private Long exemplarId;

    /**
     * 强制标记 诚实标记
     */
    @JsonProperty("mandatory_mark")
    private String mandatoryMark;

    /**
     * 货物海关申报号 (GTD)
     */
    @JsonProperty("gtd")
    private String gtd;

    /**
     * 标志着没有出海关申报号码.
     */
    @JsonProperty("is_gtd_absent")
    private Boolean isGtdAbsent;

    /**
     * 商品批发的注册号码 (RNPT).
     */
    @JsonProperty("rnpt")
    private String rnpt;

    /**
     * 没有显示出货物批发注册号码的标志.
     */
    @JsonProperty("is_rnpt_absent")
    private Boolean isRnptAbsent;

    /**
     * 标签号码.
     */
    @JsonProperty("seal_number")
    private String sealNumber;

    /**
     * 实际重量.
     */
    @JsonProperty("weight")
    private Double weight;

    /**
     * 移动设备的IMEI列表.
     */
    @JsonProperty("imei")
    private List<String> imei;
}
