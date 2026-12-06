package io.github.syttz.ozon4j.model.reviewapibeta;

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
public class Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponse {

    @JsonProperty("sku_validation_error")
    private Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponseSkuValidationError skuValidationError;

    @JsonProperty("status")
    private Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponseStatusEnum status;
}
