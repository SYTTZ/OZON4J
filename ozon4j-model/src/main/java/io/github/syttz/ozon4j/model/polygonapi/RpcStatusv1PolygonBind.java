package io.github.syttz.ozon4j.model.polygonapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class RpcStatusv1PolygonBind {

    @JsonProperty("code")
    private Integer code;

    @JsonProperty("details")
    private List<io.github.syttz.ozon4j.model.apikey.ProtobufAny> details;

    /**
     * 错误信息: - &lt;b&gt;delivery target polygons not provided&lt;/b&gt;  试题未经过传输; - &lt;b&gt;no delivery method id provided&lt;/b&gt;  delivery_method_id未经过传输; - &lt;b&gt;no warehouse points provided&lt;/b&gt;  没有经过传输仓库坐标; - &lt;b&gt;polygon id..... not found&lt;/b&gt;  没有在数据库中找到的试题的 ID 已经过传输; - &lt;b&gt;not found polygon for warehouse point&lt;/b&gt; 仓库点不属于任何转让的仓库.
     */
    @JsonProperty("message")
    private String message;
}
