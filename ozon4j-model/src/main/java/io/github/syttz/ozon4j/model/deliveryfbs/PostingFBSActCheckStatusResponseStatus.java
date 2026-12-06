package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 这是一种方法的结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PostingFBSActCheckStatusResponseStatus {

    /**
     * 文件类型.
     */
    @JsonProperty("act_type")
    private String actType;

    /**
     * 运输中添加的货物数量,这些货物必须在今天发送.
     */
    @JsonProperty("added_to_act")
    private List<String> addedToAct;

    /**
     * 那些未被运送的货物数目,这些货物必须在下一次运输中传输.
     */
    @JsonProperty("removed_from_act")
    private List<String> removedFromAct;

    /**
     * 查询状态: - {@code in_process} 文件形成,需要等待. - {@code ready} 文件形成,准备下载. - {@code error} 文件形成时出现错误,请再次查询文件. - {@code cancelled} 文件的创建取消,请再次查询它们. - {@code The next postings aren't ready} 发生错误,发货没有被添加到发货. 稍微等待,检查查查询结果. 如果错误重复,请联系支持.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 部分运输的标志. {@code true},如果运输是部分运输,则表示运输是分为几个部分.
     */
    @JsonProperty("is_partial")
    private Boolean isPartial;

    /**
     * 如果如果答案返回{@code true},请通过 [/v2/posting/fbs/act/create]#operation/PostingAPI_PostingFBSActCreate 验证其状态.，则为 {@code true}
     */
    @JsonProperty("has_postings_for_next_carriage")
    private Boolean hasPostingsForNextCarriage;

    /**
     * 部分运输的顺序号码.
     */
    @JsonProperty("partial_num")
    private Long partialNum;
}
