package io.github.syttz.ozon4j.model.certificationapi;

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
public class Certificationv2ProductCertificateCreateResponse {

    /**
     * 如果是{@code null},则证明是无法创建的.
     */
    @JsonProperty("certificate_id")
    private Long certificateId;

    /**
     * 查询中的参数信息.
     */
    @JsonProperty("params")
    private List<Certificationv2ProductCertificateCreateResponseParam> params;

    @JsonProperty("status")
    private Certificationv2ProductCertificateCreateResponseStatusEnum status;
}
