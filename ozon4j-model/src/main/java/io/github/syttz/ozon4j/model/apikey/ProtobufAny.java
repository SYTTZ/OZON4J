package io.github.syttz.ozon4j.model.apikey;

import com.fasterxml.jackson.annotation.JsonFormat;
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
public class ProtobufAny {

    /**
     * 传输协议的类型.
     */
    @JsonProperty("typeUrl")
    private String typeUrl;

    /**
     * 错误的含义.
     */
    @JsonProperty("value")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private byte[] value;
}
