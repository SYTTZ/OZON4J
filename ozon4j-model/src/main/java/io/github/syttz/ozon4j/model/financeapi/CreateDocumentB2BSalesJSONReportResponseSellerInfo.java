package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于卖家的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateDocumentB2BSalesJSONReportResponseSellerInfo {

    /**
     * 公司的名称.
     */
    @JsonProperty("company_name")
    private String companyName;

    /**
     * 其他地方.
     */
    @JsonProperty("inn")
    private String inn;

    /**
     * 现在我们要去.
     */
    @JsonProperty("kpp")
    private String kpp;
}
