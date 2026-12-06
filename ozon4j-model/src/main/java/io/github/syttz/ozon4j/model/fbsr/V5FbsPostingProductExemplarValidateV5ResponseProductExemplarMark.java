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
public class V5FbsPostingProductExemplarValidateV5ResponseProductExemplarMark {

    /**
     * 检查标识符号 (KIS) 和其他标记时的错误.
     */
    @JsonProperty("errors")
    private List<String> errors;

    /**
     * 标记码的含义.
     */
    @JsonProperty("mark")
    private String mark;

    /**
     * 标记码类型: - {@code mandatory_mark} 必须标记 诚实标记; - {@code jw_uin} 珠宝产品的独特标识号码 (UIN); - {@code imei} 移动设备的IMEI; - {@code seal_number} 密封号码.
     */
    @JsonProperty("mark_type")
    private String markType;

    /**
     * 检查结果:{@code true},如果检查标识 (KIZ) 和其他标记符合要求.
     */
    @JsonProperty("valid")
    private Boolean valid;
}
