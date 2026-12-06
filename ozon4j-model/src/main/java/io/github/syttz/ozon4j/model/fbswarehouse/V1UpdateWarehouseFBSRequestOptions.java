package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 库存设置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1UpdateWarehouseFBSRequestOptions {

    /**
     * 快递员的评论,在运送时,用{@code PICK_UP}类型.
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * 邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机号,邮寄机,邮寄机号,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机号,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄机,邮寄邮寄至邮寄机,邮寄至邮寄至至至至至至至邮件,邮寄至邮件,邮寄至至邮寄至邮寄至至邮寄至邮件,邮寄至邮寄至邮件,邮寄至邮件,邮寄至邮寄至邮件,邮寄至邮件
     */
    @JsonProperty("courier_phones")
    private List<String> courierPhones;

    /**
     * 车组的标志.
     *
     * 默认值：false
     */
    @JsonProperty("is_auto_assembly")
    private Boolean isAutoAssembly;

    /**
     * 交通卡的印记标志.
     *
     * 默认值：false
     */
    @JsonProperty("is_waybill_enabled")
    private Boolean isWaybillEnabled;
}
