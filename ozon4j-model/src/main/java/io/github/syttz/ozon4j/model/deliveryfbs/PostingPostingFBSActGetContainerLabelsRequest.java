package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class PostingPostingFBSActGetContainerLabelsRequest {

    /**
     * 运输标识符来自 [/v1/carriage/create](#operation/CarriageAPI_CarriageCreate).
     */
    @JsonProperty("id")
    private Long id;
}
