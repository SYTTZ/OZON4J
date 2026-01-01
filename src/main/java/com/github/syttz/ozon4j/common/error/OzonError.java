package com.github.syttz.ozon4j.common.error;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Ozon API错误信息封装
 *
 * <pre>
 * 对应Ozon API错误响应结构：
 * {
 *   "code": 0,
 *   "details": [
 *     {
 *       "typeUrl": "string",
 *       "value": "string"
 *     }
 *   ],
 *   "message": "string"
 * }
 * </pre>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OzonError implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * Ozon错误代码
     */
    private int code;

    /**
     * Ozon错误信息（可翻译为中文）
     */
    private String message;

    /**
     * Ozon原始错误信息（英文）
     */
    private String messageEn;

    /**
     * 错误详情信息
     */
    private List<OzonErrorDetail> details;

    /**
     * 原始JSON响应
     */
    private String json;

    public OzonError(int code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 从JSON字符串解析OzonError
     */
    public static OzonError fromJson(String json) {
        OzonGsonBuilder.create().fromJson(json, OzonError.class);
    }

    @Override
    public String toString() {
        if (this.json == null) {
            return "错误代码：" + this.code + ", 错误信息：" + this.message;
        }
        return "错误代码：" + this.code + ", 错误信息：" + this.message + "，Ozon原始响应：" + this.json;
    }
}