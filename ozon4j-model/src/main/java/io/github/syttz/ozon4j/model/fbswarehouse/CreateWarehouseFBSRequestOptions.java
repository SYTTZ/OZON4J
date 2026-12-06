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
public class CreateWarehouseFBSRequestOptions {

    /**
     * 快递员的评论,在运送时,用{@code PICK_UP}类型.
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * 邮件机号,以{@code PICK_UP}为类型.
     */
    @JsonProperty("courier_phones")
    private List<String> courierPhones;

    /**
     * 如果车组启动，则为 {@code true}
     */
    @JsonProperty("is_auto_assembly")
    private Boolean isAutoAssembly;

    /**
     * 如果交通上海报的印记已启用，则为 {@code true}
     */
    @JsonProperty("is_waybill_enabled")
    private Boolean isWaybillEnabled;
}
