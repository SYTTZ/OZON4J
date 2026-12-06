package io.github.syttz.ozon4j.model.productapi;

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
public class V4GetUploadQuotaResponse {

    @JsonProperty("daily_create")
    private GetUploadQuotaResponseDailyCreate dailyCreate;

    @JsonProperty("daily_update")
    private GetUploadQuotaResponseDailyUpdate dailyUpdate;

    @JsonProperty("operation_limits")
    private Productv4GetUploadQuotaResponseOperationLimits operationLimits;

    @JsonProperty("total")
    private GetUploadQuotaResponseTotal total;
}
