package io.github.syttz.ozon4j.model.deliveryfbp;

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
public class V1FbpCreateActResponse {

    /**
     * 错误的原因: - {@code CREATE_ACT_ERROR_REASON_UNSPECIFIED} 未确定; - {@code INVALID_ORDER_TYPE} 不能为所述供应标识符创建行为.
     *
     * 默认值：CREATE_ACT_ERROR_REASON_UNSPECIFIED
     */
    @JsonProperty("errors")
    private List<FbpCreateActResponseCreateActErrorReason> errors;

    /**
     * 接待证件的标识符.
     */
    @JsonProperty("file_uuid")
    private String fileUuid;

    /**
     * 如果查询没有错误，则为 {@code true}
     */
    @JsonProperty("is_success")
    private Boolean isSuccess;
}
