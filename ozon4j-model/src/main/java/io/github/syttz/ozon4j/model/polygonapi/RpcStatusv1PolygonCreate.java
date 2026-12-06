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
public class RpcStatusv1PolygonCreate {

    /**
     * 这是错误代码.
     */
    @JsonProperty("code")
    private Integer code;

    /**
     * 错误信息.
     */
    @JsonProperty("details")
    private List<io.github.syttz.ozon4j.model.apikey.ProtobufAny> details;

    /**
     * 错误信息: - {@code coordinates not provided} 坐标没有传输; - {@code invalid coordinates, must have two points in coordinate} 在某个点上只传输纬度或长度,需要传输两个点; - {@code the first and last points in loop must be same} 第一点和最后一个点不匹配 (根据标准的geojson规则,点必须匹配); - {@code non-full loops must have at least 4 unique vertices for polygons} 为聚合点传输的点不到四点.
     */
    @JsonProperty("message")
    private String message;
}
