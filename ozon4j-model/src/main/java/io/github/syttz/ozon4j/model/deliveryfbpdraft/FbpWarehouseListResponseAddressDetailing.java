package io.github.syttz.ozon4j.model.deliveryfbpdraft;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 详细地址.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FbpWarehouseListResponseAddressDetailing {

    /**
     * 城市.
     */
    @JsonProperty("city")
    private String city;

    /**
     * 现在,我在这个国家.
     */
    @JsonProperty("country")
    private String country;

    /**
     * 现在是家.
     */
    @JsonProperty("house")
    private String house;

    /**
     * 地区.
     */
    @JsonProperty("region")
    private String region;

    /**
     * 路上.
     */
    @JsonProperty("street")
    private String street;

    /**
     * 邮件表.
     */
    @JsonProperty("zipcode")
    private String zipcode;
}
