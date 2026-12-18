package io.github.syttz.ozon4j.generator;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.syttz.ozon4j.generator.model.PackageResolver;
import io.github.syttz.ozon4j.generator.model.RawSchema;
import io.github.syttz.ozon4j.generator.model.SpecDocument;
import io.github.syttz.ozon4j.generator.model.TypeMapper;
import io.github.syttz.ozon4j.generator.client.ClientRenderer;
import io.github.syttz.ozon4j.generator.doc.ApiDocGenerator;
import io.github.syttz.ozon4j.generator.model.TypeRegistry;
import io.github.syttz.ozon4j.generator.render.EnumRenderer;
import io.github.syttz.ozon4j.generator.render.PojoRenderer;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Stream;

/**
 * 生成入口：OpenAPI JSON（swagger.json） -> Java POJO + Enum。
 *
 * <pre>
 * 用法：
 *   java -jar ozon4j-generator.jar \
 *        --input  ozon4j-generator/src/main/resources/swagger.json \
 *        --output ozon4j-model/src/main/java \
 *        --package io.github.syttz.ozon4j.model
 * </pre>
 */
public final class GeneratorMain {

    private GeneratorMain() {
    }

    public static void main(String[] args) {
        GeneratorOptions options;
        try {
            options = GeneratorOptions.parse(args);
        } catch (IllegalArgumentException e) {
            System.err.println("参数错误：" + e.getMessage());
            System.err.println();
            System.err.println(GeneratorOptions.usage());
            System.exit(2);
            return;
        }
        if (options.help) {
            System.out.println(GeneratorOptions.usage());
            return;
        }
        try {
            GenerationResult result = new Generator(options).run();
            System.out.println(result.summary());
            System.out.println("成功：写出 " + result.files() + " 个文件 -> " + options.output.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("生成失败：" + e.getMessage());
            System.exit(1);
        }
    }

    /** 可被测试复用的生成器。 */
    public static final class Generator {

        private final GeneratorOptions options;
        private final ObjectMapper mapper = new ObjectMapper();
        private int warnings;

        public Generator(GeneratorOptions options) {
            this.options = options;
        }

        /** 解析 + 规划 + 渲染，返回 "文件路径 -> 文件内容"。不写盘，便于测试。 */
        public Map<Path, String> render() throws IOException {
            Path input = Path.of(options.input);
            if (!Files.isRegularFile(input)) {
                throw new IOException("找不到输入文件：" + input.toAbsolutePath());
            }
            JsonNode root;
            try {
                root = mapper.readTree(input.toFile());
            } catch (IOException e) {
                throw new IOException("JSON 解析失败：" + e.getMessage() + "（位置 " + input + "）", e);
            }

            SpecDocument doc = SpecDocument.parse(root);
            TypeRegistry registry = TypeRegistry.plan(doc);
            PackageResolver resolver = PackageResolver.resolve(doc, options.basePackage, options.sharedPackage);
            resolver.applyTo(registry);

            TypeMapper typeMapper = new TypeMapper(registry);
            PojoRenderer pojoRenderer = new PojoRenderer(typeMapper);
            EnumRenderer enumRenderer = new EnumRenderer();
            Path outputRoot = options.output.toAbsolutePath();

            Map<Path, String> outputs = new TreeMap<>(Comparator.comparing(Path::toString));
            for (TypeRegistry.TypeInfo info : registry.all()) {
                if (info.packageName == null) {
                    warn("类型 " + info.sourceName + " 没有分配到 package，已跳过");
                    continue;
                }
                String source = isEnum(info.schema) ? enumRenderer.render(info) : pojoRenderer.render(info);
                Path file = outputRoot.resolve(info.packageName.replace('.', '/')).resolve(info.className + ".java");
                outputs.put(file, source);
            }
            if (options.docOutput != null) {
                // 文档是独立产物（不是 .java），单独写，不参与源码输出统计
                ApiDocGenerator.Result result = new ApiDocGenerator(doc, registry, typeMapper)
                        .writeTo(options.docOutput.toAbsolutePath());
                System.out.println("生成接口文档：" + result.files() + " 个文件、"
                        + result.operations() + " 个接口 -> " + options.docOutput.toAbsolutePath());
            }
            if (options.clientOutput != null) {
                Path clientRoot = options.clientOutput.toAbsolutePath();
                int count = 0;
                String supportPackage = options.supportPackage != null
                        ? options.supportPackage
                        : options.clientPackage + ".impl";
                for (ClientRenderer.Output out : new ClientRenderer(doc, registry, options.clientPackage, supportPackage)
                        .render(options.clientPackage + ".api")) {
                    outputs.put(clientRoot.resolve(out.relativePath()), out.content());
                    count++;
                }
                System.out.println("生成 client：" + count + " 个文件 -> " + clientRoot);
            }
            return outputs;
        }

        public GenerationResult run() throws IOException {
            Map<Path, String> outputs = render();
            if (options.clean && !options.dryRun) {
                clean();
            }
            if (!options.dryRun) {
                for (var entry : outputs.entrySet()) {
                    Path file = entry.getKey();
                    Files.createDirectories(file.getParent());
                    // 内容没变就不重写，保留 mtime 方便增量编译
                    if (Files.exists(file) && Files.readString(file, StandardCharsets.UTF_8).equals(entry.getValue())) {
                        continue;
                    }
                    Files.writeString(file, entry.getValue(), StandardCharsets.UTF_8);
                }
            }
            Map<String, Integer> perPackage = new TreeMap<>();
            for (Path file : outputs.keySet()) {
                perPackage.merge(packageOf(file), 1, Integer::sum);
            }
            return new GenerationResult(outputs.size(), warnings, perPackage);
        }

        /** 只清理本工具管理的包目录（basePackage / clientPackage 的 api 子包）下的 .java，绝不删别处。 */
        private void clean() throws IOException {
            cleanTree(options.output.toAbsolutePath().resolve(options.basePackage.replace('.', '/')));
            if (options.clientOutput != null) {
                cleanTree(ClientRenderer.clientBaseDir(options.clientOutput.toAbsolutePath(), options.clientPackage));
            }
        }

        private static void cleanTree(Path base) throws IOException {
            if (!Files.isDirectory(base)) {
                return;
            }
            try (Stream<Path> walk = Files.walk(base)) {
                for (Path path : walk.toList()) {
                    if (Files.isRegularFile(path) && path.getFileName().toString().endsWith(".java")) {
                        Files.delete(path);
                    }
                }
            }
        }

        private String packageOf(Path file) {
            String relative = options.output.toAbsolutePath().relativize(file).toString();
            int idx = relative.lastIndexOf(java.io.File.separatorChar);
            return relative.substring(0, idx).replace(java.io.File.separatorChar, '.');
        }

        private void warn(String message) {
            warnings++;
            System.err.println("[warn] " + message);
        }

        private static boolean isEnum(RawSchema schema) {
            return schema.isEnum();
        }
    }
}
