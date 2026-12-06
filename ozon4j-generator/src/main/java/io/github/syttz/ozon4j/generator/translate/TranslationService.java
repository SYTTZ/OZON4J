package io.github.syttz.ozon4j.generator.translate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 常驻翻译引擎：启动一次 Python 进程（加载一次 2.4GB 模型），之后通过 JSONL 逐批收发。
 *
 * <p>协议：</p>
 * <pre>
 *   Java -> Python   {"texts": ["...", "..."]}\n
 *   Python -> Java   {"translations": ["...", "..."]}\n   （按索引一一对应）
 *   Python -> Java   {"error": "..."}\n                    （本批失败）
 * </pre>
 *
 * <p>为什么不每批重启进程：模型加载要 10 秒左右，几百批累计就是几十分钟；
 * 而且逐行往返可以做到"每批完成立即落盘"，任意时刻中断都不丢进度。</p>
 */
public final class TranslationService implements AutoCloseable {

    private static final int BATCH_TIMEOUT_MINUTES = 30;

    private final Process process;
    private final Writer stdin;
    private final BufferedReader stdout;
    private final ObjectMapper mapper = SwaggerTranslator.relaxedMapper();

    public TranslationService(Path script, String engine, Map<String, String> opts) throws IOException {
        // 显式用系统 python3：torch 是针对 /usr/bin/python3 (3.9) 安装的，
        // 若 PATH 里存在其他版本（如 homebrew 的 3.15）会导致 "Failed to load PyTorch C extensions"
        String python = opts.getOrDefault("python",
                java.nio.file.Files.isExecutable(Path.of("/usr/bin/python3"))
                        ? "/usr/bin/python3" : "python3");
        List<String> command = new ArrayList<>(List.of(
                python, script.toString(), "--engine", engine, "--server"));
        if (opts.containsKey("model")) {
            command.add("--model");
            command.add(opts.get("model"));
        }
        if (opts.containsKey("email")) {
            command.add("--email");
            command.add(opts.get("email"));
        }
        ProcessBuilder pb = new ProcessBuilder(command);
        pb.environment().putIfAbsent("TRANSLATE_PYLIBS", "/tmp/pylibs");
        pb.environment().putIfAbsent("HF_HOME", "/tmp/hf-cache");
        pb.environment().putIfAbsent("TRANSFORMERS_CACHE", "/tmp/hf-cache");
        // Python 的日志输出到 stderr，转发到本进程 stderr 便于观察进度
        pb.redirectError(ProcessBuilder.Redirect.INHERIT);
        this.process = pb.start();
        this.stdin = new OutputStreamWriter(process.getOutputStream(), StandardCharsets.UTF_8);
        this.stdout = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8));
    }

    /**
     * 翻译一批文本。
     *
     * @return 与 {@code texts} 等长的译文列表；某条译不出时对应位置为 null
     */
    public List<String> translate(List<String> texts) throws IOException {
        if (texts.isEmpty()) {
            return List.of();
        }
        ObjectNode payload = mapper.createObjectNode();
        var arr = payload.putArray("texts");
        texts.forEach(arr::add);
        stdin.write(mapper.writeValueAsString(payload));
        stdin.write("\n");
        stdin.flush();

        String line = readLineWithTimeout();
        if (line == null) {
            throw new IOException("翻译进程意外结束（可能内存不足或模型加载失败，见 stderr）");
        }
        JsonNode root = mapper.readTree(line);
        if (root.has("error")) {
            throw new IOException("翻译失败：" + root.get("error").asText());
        }
        List<String> result = new ArrayList<>(texts.size());
        JsonNode translations = root.get("translations");
        if (translations != null && translations.isArray()) {
            translations.forEach(node -> result.add(node.isNull() ? null : node.asText()));
        }
        // 补齐长度，避免下游越界
        while (result.size() < texts.size()) {
            result.add(null);
        }
        return result;
    }

    private String readLineWithTimeout() throws IOException {
        // BufferedReader.readLine 没有超时参数，用独立线程 + 轮询保证不会永久挂住
        var future = java.util.concurrent.CompletableFuture.supplyAsync(() -> {
            try {
                return stdout.readLine();
            } catch (IOException e) {
                throw new java.io.UncheckedIOException(e);
            }
        });
        try {
            return future.get(BATCH_TIMEOUT_MINUTES, TimeUnit.MINUTES);
        } catch (java.util.concurrent.TimeoutException e) {
            process.destroyForcibly();
            throw new IOException("单批翻译超时（" + BATCH_TIMEOUT_MINUTES + " 分钟），进程已终止");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("翻译被中断", e);
        } catch (java.util.concurrent.ExecutionException e) {
            throw new IOException("读取翻译结果失败：" + e.getCause().getMessage(), e.getCause());
        }
    }

    @Override
    public void close() {
        try {
            stdin.close();
        } catch (IOException ignored) {
            // 忽略关闭异常
        }
        process.destroy();
        try {
            if (!process.waitFor(5, TimeUnit.SECONDS)) {
                process.destroyForcibly();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            process.destroyForcibly();
        }
    }
}
