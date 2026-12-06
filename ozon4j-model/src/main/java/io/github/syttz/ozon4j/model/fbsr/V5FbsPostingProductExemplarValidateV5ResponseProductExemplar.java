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
public class V5FbsPostingProductExemplarValidateV5ResponseProductExemplar {

    /**
     * 复印件验证错误.
     */
    @JsonProperty("errors")
    private List<String> errors;

    /**
     * 货物海关申报号 (GTD)
     */
    @JsonProperty("gtd")
    private String gtd;

    /**
     * 检查标识符号 (KIS) 和其他标记时的错误.
     */
    @JsonProperty("marks")
    private List<V5FbsPostingProductExemplarValidateV5ResponseProductExemplarMark> marks;

    /**
     * 商品批发的注册号码 (RNPT).
     */
    @JsonProperty("rnpt")
    private String rnpt;

    /**
     * 检查结果:{@code true},如果复印件代码符合要求.
     */
    @JsonProperty("valid")
    private Boolean valid;

    /**
     * 实际重量.
     */
    @JsonProperty("weight")
    private Double weight;
}
