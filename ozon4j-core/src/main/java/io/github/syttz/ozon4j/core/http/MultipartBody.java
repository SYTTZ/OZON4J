package io.github.syttz.ozon4j.core.http;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * {@code multipart/form-data} 请求体。
 *
 * <p>Ozon 有 2 个接口需要 multipart（上传证书、上传收据），普通 JSON 序列化无法表达，
 * 因此单独建模。使用者构造好后交给生成的 client 方法即可。</p>
 *
 * <pre>
 * MultipartBody files = MultipartBody.builder()
 *         .text("name", "产品合格证")
 *         .text("number", "CERT-001")
 *         .text("type_code", "QUALITY")
 *         .file("files", "cert.pdf", pdfBytes, "application/pdf")
 *         .build();
 *
 * client.productAPIApi().productCertificateCreate(files);
 * </pre>
 *
 * <p>不要手动设置 {@code Content-Type} 头：boundary 在这里生成，
 * {@link OzonHttpRequest} 会带上正确的值。</p>
 */
public final class MultipartBody {

    /** 一个表单分片。 */
    public record Part(String name, String fileName, byte[] content, String contentType) {

        /** 是文件分片（有 fileName）。 */
        public boolean isFile() {
            return fileName != null;
        }
    }

    private final String boundary;
    private final List<Part> parts;

    private MultipartBody(String boundary, List<Part> parts) {
        this.boundary = boundary;
        this.parts = parts;
    }

    /** 随机 boundary。 */
    public String boundary() {
        return boundary;
    }

    public List<Part> parts() {
        return List.copyOf(parts);
    }

    /** 完整的 Content-Type 头值。 */
    public String contentType() {
        return "multipart/form-data; boundary=" + boundary;
    }

    /** 按 RFC 7578 序列化成完整的请求体字节。 */
    public byte[] toByteArray() throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (Part part : parts) {
            out.write(("--" + boundary + "\r\n").getBytes(StandardCharsets.UTF_8));
            String disposition = "Content-Disposition: form-data; name=\"" + escape(part.name()) + "\"";
            if (part.isFile()) {
                disposition += "; filename=\"" + escape(part.fileName()) + "\"";
            }
            out.write((disposition + "\r\n").getBytes(StandardCharsets.UTF_8));
            if (part.contentType() != null) {
                out.write(("Content-Type: " + part.contentType() + "\r\n").getBytes(StandardCharsets.UTF_8));
            }
            out.write("\r\n".getBytes(StandardCharsets.UTF_8));
            out.write(part.content() == null ? new byte[0] : part.content());
            out.write("\r\n".getBytes(StandardCharsets.UTF_8));
        }
        out.write(("--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));
        return out.toByteArray();
    }

    /** 引号内转义，避免文件名里的引号或换行破坏头部。 */
    private static String escape(String text) {
        return text == null ? "" : text.replace("\\", "\\\\").replace("\"", "\\\"").replace("\r", "").replace("\n", "");
    }

    public static Builder builder() {
        return new Builder();
    }

    /** 分片构造器。 */
    public static final class Builder {

        private final Map<String, Part> parts = new LinkedHashMap<>();

        /** 文本分片。 */
        public Builder text(String name, String value) {
            parts.put(name, new Part(name, null, value == null ? new byte[0]
                    : value.getBytes(StandardCharsets.UTF_8), null));
            return this;
        }

        /** 文件分片，Content-Type 按扩展名推断。 */
        public Builder file(String name, String fileName, byte[] content) {
            return file(name, fileName, content, guessContentType(fileName));
        }

        /** 文件分片，显式指定 Content-Type。 */
        public Builder file(String name, String fileName, byte[] content, String contentType) {
            parts.put(name, new Part(name, fileName, content, contentType));
            return this;
        }

        /** 允许同名字段出现多次（例如多个证书文件）。 */
        public Builder addFile(String name, String fileName, byte[] content, String contentType) {
            return file(name, fileName, content, contentType);
        }

        public MultipartBody build() {
            if (parts.isEmpty()) {
                throw new IllegalStateException("multipart 请求体至少需要一个分片");
            }
            return new MultipartBody(UUID.randomUUID().toString().replace("-", ""),
                    new ArrayList<>(parts.values()));
        }
    }

    /** 按文件扩展名猜 Content-Type，猜不到给 application/octet-stream。 */
    static String guessContentType(String fileName) {
        if (fileName == null) {
            return "application/octet-stream";
        }
        String lower = fileName.toLowerCase(java.util.Locale.ROOT);
        if (lower.endsWith(".pdf")) {
            return "application/pdf";
        }
        if (lower.endsWith(".png")) {
            return "image/png";
        }
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) {
            return "image/jpeg";
        }
        return "application/octet-stream";
    }
}
