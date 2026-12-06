package io.github.syttz.ozon4j.model.orderdirect;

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
public class V1FbpEditTimeslotResponse {

    /**
     * 错误的原因: - {@code RESERVE_FAILURE_TYPE_UNSPECIFIED} 未确定; - {@code REQUEST_VALIDATION}  查询中显示了过去的预订日期; - {@code INVALID_RESERVE} 原始备份未找到,不活跃或已经包含申请,并且正在尝试重新编写; - {@code LOGISTICS_REASON}  逻辑方面错误; - {@code SCHEDULE_REASON}  时间表方面错误.
     */
    @JsonProperty("error_reasons")
    private List<V1FbpEditTimeslotResponseReserveFailureType> errorReasons;

    /**
     * 草稿的最新版本.
     */
    @JsonProperty("row_version")
    private Long rowVersion;
}
