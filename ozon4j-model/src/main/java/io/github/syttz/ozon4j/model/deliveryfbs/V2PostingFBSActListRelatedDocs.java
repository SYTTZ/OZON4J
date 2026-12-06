package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于运输文件的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V2PostingFBSActListRelatedDocs {

    /**
     * 收件和转让文件的信息.
     */
    @JsonProperty("act_of_acceptance")
    private V2PostingFBSActListRelatedDocsActofacceptance actOfAcceptance;

    /**
     * 关于分歧的文件的信息.
     */
    @JsonProperty("act_of_mismatch")
    private V2PostingFBSActListRelatedDocsActofmismatch actOfMismatch;

    /**
     * 关于余额账单的信息.
     */
    @JsonProperty("act_of_excess")
    private V2PostingFBSActListRelatedDocsActofexcess actOfExcess;
}
