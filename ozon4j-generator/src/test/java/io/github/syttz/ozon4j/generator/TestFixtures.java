package io.github.syttz.ozon4j.generator;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

/**
 * 测试共用：真实 swagger.json 只生成一遍，多个测试类共享结果。
 */
final class TestFixtures {

    private static final Path SWAGGER = Path.of("src/main/resources/swagger.json");
    private static Map<Path, String> cached;

    private TestFixtures() {
    }

    static boolean hasSwagger() {
        return Files.isRegularFile(SWAGGER);
    }

    /** 生成全部源码（不写盘）。耗时约 2~3 秒，只跑一次。 */
    static synchronized Map<Path, String> generatedSources() {
        if (cached == null) {
            GeneratorOptions options = new GeneratorOptions();
            options.input = SWAGGER.toString();
            options.output = Path.of("target/generated-test-sources").resolve("com/syt/ozon4j/model");
            options.basePackage = "io.github.syttz.ozon4j.model";
            // 让产物路径里也带 basePackage，与真实生成位置一致
            try {
                cached = new GeneratorMain.Generator(options).render();
            } catch (Exception e) {
                throw new IllegalStateException("生成失败", e);
            }
        }
        return cached;
    }

    static String sourceOf(Map<Path, String> outputs, String simpleClassName) {
        return outputs.entrySet().stream()
                .filter(e -> e.getKey().getFileName().toString().equals(simpleClassName + ".java"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow(() -> new AssertionError("没有生成 " + simpleClassName));
    }

    static Path pathOf(Map<Path, String> outputs, String simpleClassName) {
        return outputs.keySet().stream()
                .filter(p -> p.getFileName().toString().equals(simpleClassName + ".java"))
                .findFirst()
                .orElseThrow(() -> new AssertionError("没有生成 " + simpleClassName));
    }
}
