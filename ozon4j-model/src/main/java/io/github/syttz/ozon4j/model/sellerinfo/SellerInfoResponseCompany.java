package io.github.syttz.ozon4j.model.sellerinfo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 公司.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SellerInfoResponseCompany {

    /**
     * 现在,我在这个国家.
     */
    @JsonProperty("country")
    private String country;

    /**
     * 货币: - {@code RUB} 俄罗斯卢布; - {@code EUR} 欧元; - {@code USD} 美元; - {@code CNY} 元; - {@code BYN} 白俄罗斯卢布; - {@code KZT}  тенге; - {@code KGS} 吉尔吉斯.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * 其他地方.
     */
    @JsonProperty("inn")
    private String inn;

    /**
     * 法律人名.
     */
    @JsonProperty("legal_name")
    private String legalName;

    /**
     * 公司名称是Ozon.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 火,火,火
     */
    @JsonProperty("ogrn")
    private String ogrn;

    /**
     * 拥有自己的形式.
     */
    @JsonProperty("ownership_form")
    private String ownershipForm;

    @JsonProperty("tax_system")
    private CompanyTaxSystemEnum taxSystem;
}
