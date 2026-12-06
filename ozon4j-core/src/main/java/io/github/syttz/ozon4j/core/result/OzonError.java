package io.github.syttz.ozon4j.core.result;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Ozon API 的错误信息，与生成的模型解耦。
 *
 * <p>为什么要独立于 {@code RpcStatus} / {@code GooglerpcStatus}：文档里错误体有大坑——
 * 同一个字段 {@code code}，在 {@code rpcStatus} 里是 <b>数字</b>（gRPC 语义，如 3、5、8），
 * 但 429 的官方示例是 <b>字符串</b> {@code "RESOURCE_EXHAUSTED"}，还有接口只返回 {@code message}。
 * 生成的模型只能表示其中一种，所以这里自己宽松地解析，并把两种形态都保留下来。</p>
 *
 * <p>本类只做数据载体，不抛异常、不做业务判断。</p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class OzonError {

    /** HTTP 状态码；网络错误/超时等没有 HTTP 响应时为 0。 */
    private int httpStatus;

    /** gRPC 风格数字错误码（3=INVALID_ARGUMENT，5=NOT_FOUND，8=RESOURCE_EXHAUSTED，14=UNAVAILABLE）；缺失时为 -1。 */
    private int code;

    /** 错误码的原始文本形态（如 {@code "RESOURCE_EXHAUSTED"}）；数字错误码时为 null。 */
    private String codeName;

    /** 错误描述。 */
    private String message;

    /** 错误详情，原样保留。 */
    private List<Detail> details;

    /** 传输层错误（连接失败、超时、响应体非法等）；非传输错误时为 null。 */
    private String transportError;

    /** 把数字/字符串错误码解析成枚举，便于 switch。 */
    public OzonErrorCode getErrorCode() {
        if (codeName != null && !codeName.isBlank()) {
            OzonErrorCode byName = OzonErrorCode.fromCodeName(codeName);
            if (byName != OzonErrorCode.UNSUPPORTED) {
                return byName;
            }
        }
        return code >= 0 ? OzonErrorCode.fromCode(code) : OzonErrorCode.UNSUPPORTED;
    }

    /** 是否是网络/传输层错误（此时 {@link #code} 无意义）。 */
    public boolean isTransportError() {
        return transportError != null;
    }

    /** 传输层错误的快捷构造。 */
    public static OzonError transport(Throwable cause) {
        String msg = cause == null
                ? "unknown"
                : (cause.getMessage() == null ? cause.getClass().getName() : cause.getMessage());
        return OzonError.builder()
                .httpStatus(0)
                .code(-1)
                .message(msg)
                .transportError(msg)
                .build();
    }

    /**
     * 从错误响应体解析；任何解析异常都退化成"只带 HTTP 状态码 + 原始文本"的错误，绝不向上抛。
     */
    public static OzonError fromBody(ObjectMapper mapper, int httpStatus, String body) {
        try {
            if (body != null && !body.isBlank()) {
                JsonNode root = mapper.readTree(body);
                if (root.isObject()) {
                    String message = textOrNull(root.get("message"));
                    String codeName = null;
                    int code = -1;
                    JsonNode codeNode = root.get("code");
                    if (codeNode != null) {
                        if (codeNode.isNumber()) {
                            code = codeNode.asInt();
                        } else if (codeNode.isTextual()) {
                            String text = codeNode.asText();
                            codeName = text;
                            // 少数文档把数字写成字符串
                            try {
                                code = Integer.parseInt(text.trim());
                                if (code >= 0) {
                                    codeName = null;
                                }
                            } catch (NumberFormatException ignored) {
                                // 保持文本形态
                            }
                        }
                    }
                    return OzonError.builder()
                            .httpStatus(httpStatus)
                            .code(code)
                            .codeName(codeName)
                            .message(message != null ? message : body)
                            .details(parseDetails(root.get("details")))
                            .build();
                }
            }
        } catch (Exception ignored) {
            // 落到下面的兜底
        }
        return OzonError.builder()
                .httpStatus(httpStatus)
                .code(-1)
                .message(body == null || body.isBlank() ? "HTTP " + httpStatus : body)
                .build();
    }

    private static String textOrNull(JsonNode node) {
        return node != null && node.isValueNode() && !node.isNull() ? node.asText() : null;
    }

    /**
     * details 有两种形态：{@code {"typeUrl","value"}} 或内联 {@code {"@type","code","message"}}。
     * 后者的额外字段塞进 raw，不丢信息。
     */
    private static List<Detail> parseDetails(JsonNode node) {
        if (node == null || !node.isArray() || node.isEmpty()) {
            return null;
        }
        List<Detail> details = new ArrayList<>(node.size());
        for (JsonNode item : node) {
            if (!item.isObject()) {
                continue;
            }
            Detail detail = Detail.builder()
                    .typeUrl(textOrNull(item.get("typeUrl")) != null ? textOrNull(item.get("typeUrl")) : textOrNull(item.get("@type")))
                    .value(textOrNull(item.get("value")))
                    .build();
            if (detail.getTypeUrl() == null && detail.getValue() == null) {
                // 内联形态：把剩余字段收进 raw
                detail.setRaw(new HashMap<>());
                item.properties().forEach(e -> detail.getRaw().put(e.getKey(), e.getValue().isValueNode() ? e.getValue().asText() : e.getValue().toString()));
            }
            details.add(detail);
        }
        return details;
    }

    /** 与 WxJava 的 {@code WxError.toString()} 一致：输出错误体 JSON，便于日志排查。 */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        sb.append("\"httpStatus\":").append(httpStatus);
        sb.append(",\"code\":").append(code);
        if (codeName != null) {
            sb.append(",\"codeName\":\"").append(codeName).append('"');
        }
        sb.append(",\"message\":\"").append(message == null ? "" : message.replace("\"", "\\\"").replace("\n", "\\n")).append('"');
        if (details != null && !details.isEmpty()) {
            sb.append(",\"details\":").append(details);
        }
        if (transportError != null) {
            sb.append(",\"transportError\":\"").append(transportError.replace("\"", "\\\"")).append('"');
        }
        return sb.append('}').toString();
    }

    /** 错误详情的一条。 */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Detail {
        /** protobuf 类型 URL；内联形态下对应 {@code "@type"}。 */
        @JsonProperty("typeUrl")
        private String typeUrl;
        /** base64 编码的 Any 值。 */
        private String value;
        /** 内联形态（如 {@code {"@type":..,"code":..,"message":..}}）下的其余字段。 */
        private java.util.Map<String, String> raw;
    }
}
