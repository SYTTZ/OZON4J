package io.github.syttz.ozon4j.model.rfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于收回回款的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1WarehouseERFBSAggregatorCreateRequestDeliveryMethodReturnSettings {

    /**
     * 您与客户联系的时间数量.
     *
     * 取值范围：最大值 5。
     */
    @JsonProperty("contact_days")
    private Long contactDays;

    /**
     * 俄罗斯邮政部门的索引为 [易返回]https://seller-edu.ozon.ru/rfbs/vozvraty/vozvraty#%C2%AB%D0%BB%D1%91%D0%B3%D0%BA%D0%B8%D0%B8-%D0%B2%D0%BE%D0%B7%D0%B2%D1%80%D0%B0%D1%82%C2%BB-%D0%BF%D0%BE%D1%87%D1%82%D0%BE%D0%B8-%D1%80%D0%BE%D1%81%D1%81%D0%B8%D0%B8).
     *
     * 长度：至少 6 个字符。
     *
     * 长度：最多 6 个字符。
     */
    @JsonProperty("post_office_zipcode")
    private String postOfficeZipcode;

    @JsonProperty("return_method")
    private V1WarehouseERFBSAggregatorCreateRequestDeliveryMethodReturnSettingsReturnMethodEnum returnMethod;

    /**
     * 返回点标识符. 通过 [/v1/warehouse/rfbs/return-point/list]#operation/WarehouseRfbsReturnPointList来获取参数值.
     */
    @JsonProperty("return_point_id")
    private Long returnPointId;

    /**
     * 交通公司名称,如果{@code return_method = TRANSPORT_COMPANY},则必须设置.
     */
    @JsonProperty("transport_company_name")
    private String transportCompanyName;
}
