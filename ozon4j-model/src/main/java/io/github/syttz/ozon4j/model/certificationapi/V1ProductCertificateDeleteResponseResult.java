package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 证书删除结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1ProductCertificateDeleteResponseResult {

    /**
     * 证书是否删除: - {@code true} 删除, - {@code false} 未删除.
     */
    @JsonProperty("is_delete")
    private Boolean isDelete;

    /**
     * 关于删除证书的错误的描述.
     */
    @JsonProperty("error_message")
    private String errorMessage;
}
