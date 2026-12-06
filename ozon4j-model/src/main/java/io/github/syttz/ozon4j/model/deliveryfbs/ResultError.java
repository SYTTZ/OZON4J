package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResultError {

    /**
     * 这是错误代码.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 错误类型: - {@code warning} 警告; - {@code critical} 危机错误.
     */
    @JsonProperty("status")
    private String status;
}
