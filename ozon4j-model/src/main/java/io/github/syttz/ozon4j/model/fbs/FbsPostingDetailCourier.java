package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 快递员的数据.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FbsPostingDetailCourier {

    /**
     * 这是一辆车.
     */
    @JsonProperty("car_model")
    private String carModel;

    /**
     * 这是车号.
     */
    @JsonProperty("car_number")
    private String carNumber;

    /**
     * 快递员的全名.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 快递员的电话总是返回空话的{@code ""}.
     */
    @JsonProperty("phone")
    private String phone;
}
