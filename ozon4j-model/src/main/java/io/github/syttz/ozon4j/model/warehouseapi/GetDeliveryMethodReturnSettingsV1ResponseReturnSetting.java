package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于退款设置的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetDeliveryMethodReturnSettingsV1ResponseReturnSetting {

    @JsonProperty("courier_details")
    private ReturnSettingCourierDetails courierDetails;

    /**
     * 俄罗斯邮政部门的索引为 [易返回]https://seller-edu.ozon.ru/rfbs/vozvraty/vozvraty#«лёгкии-возврат»-почтои-россии).
     */
    @JsonProperty("post_office_zipcode")
    private String postOfficeZipcode;

    @JsonProperty("return_point")
    private ReturnSettingReturnPoint returnPoint;

    @JsonProperty("transport_company_details")
    private ReturnSettingTransportCompanyDetails transportCompanyDetails;
}
