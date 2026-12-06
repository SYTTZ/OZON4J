package io.github.syttz.ozon4j.generator.doc;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.syttz.ozon4j.generator.model.PackageResolver;
import io.github.syttz.ozon4j.generator.model.SpecDocument;
import io.github.syttz.ozon4j.generator.model.TypeMapper;
import io.github.syttz.ozon4j.generator.model.TypeRegistry;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * 接口文档生成测试：用真实 swagger 验证结构与内容。
 */
class ApiDocGeneratorTest {

    private static final Path SWAGGER = Path.of("src/main/resources/swagger.json");
    private static ApiDocGenerator generator;
    /** 被接口使用的 tag，供中文名覆盖率检查。 */
    private static java.util.Set<String> usedTags = java.util.Set.of();

    private static boolean hasSwagger() {
        return Files.isRegularFile(SWAGGER);
    }

    private static synchronized ApiDocGenerator generator() throws Exception {
        if (generator == null) {
            ObjectMapper mapper = new ObjectMapper();
            SpecDocument spec = SpecDocument.parse(
                    mapper.readTree(SWAGGER.toFile()));
            TypeRegistry registry = TypeRegistry.plan(spec);
            PackageResolver.resolve(spec, "io.github.syttz.ozon4j.model", "io.github.syttz.ozon4j.model.shared")
                    .applyTo(registry);
            generator = new ApiDocGenerator(spec, registry, new TypeMapper(registry));
            usedTags = spec.usedTags;
        }
        return generator;
    }

    @Test
    void generatesIndexAndServicePages(@TempDir Path dir) throws Exception {
        assumeTrue(hasSwagger(), "缺少真实 swagger.json");

        ApiDocGenerator.Result result = generator().writeTo(dir);

        // 57 个服务页 + 1 个索引页
        assertEquals(58, result.files(), "文件数");
        assertEquals(497, result.operations(), "接口数");

        String index = Files.readString(dir.resolve("README.md"));
        assertTrue(index.contains("# Ozon Seller API 接口文档"), index.substring(0, 80));
        assertTrue(index.contains("共 **57** 个服务"), "应包含服务总数");
        assertTrue(index.contains("497"), "应包含接口总数");
        assertTrue(index.contains("client.sellerInfoApi()"), "索引页应列出访问器");
    }

    @Test
    void servicePageHasRunableJavaSnippet(@TempDir Path dir) throws Exception {
        assumeTrue(hasSwagger());
        generator().writeTo(dir);

        String page = Files.readString(dir.resolve("sellerinfo.md"));
        assertTrue(page.contains("client.sellerInfoApi()"), "访问器名应与 client 一致");
        assertTrue(page.contains("OzonClientConfig.builder()"), "应有 client 构造代码");
        assertTrue(page.contains("sellerInfo();"), "无请求参数的接口应不带参数调用");
        assertTrue(page.contains("POST /v1/seller/info"), "应展示接口路径");
    }

    @Test
    void requestBodyFromRefIsExpanded(@TempDir Path dir) throws Exception {
        assumeTrue(hasSwagger());
        generator().writeTo(dir);

        String page = Files.readString(dir.resolve("fbs.md"));
        // 该接口的 requestBody 是 $ref，必须展开出参数表，否则会误判成"无请求参数"
        assertTrue(page.contains("Postingv4PostingFbsUnfulfilledListRequest"), "应解析出请求类型");
        assertTrue(page.contains("| `cursor` |"), "参数表应含 cursor");
        assertTrue(page.contains("| `limit` |"), "参数表应含 limit");
        assertTrue(page.contains("postingFbsUnfulfilledList(request)"), "调用应传 request");
    }

    @Test
    void everyServicePageHasRequiredSections(@TempDir Path dir) throws Exception {
        assumeTrue(hasSwagger());
        generator().writeTo(dir);

        List<Path> pages;
        try (var stream = Files.list(dir)) {
            pages = stream.filter(p -> p.toString().endsWith(".md"))
                    .filter(p -> !p.getFileName().toString().equals("README.md"))
                    .toList();
        }
        assertEquals(57, pages.size(), "服务页数量");
        for (Path page : pages) {
            String text = Files.readString(page);
            assertTrue(text.startsWith("# "), page.getFileName() + " 应以一级标题开头");
            assertTrue(text.contains("## 接口列表"), page.getFileName() + " 缺少接口列表");
            assertTrue(text.contains("### Java 调用"), page.getFileName() + " 缺少 Java 调用");
        }
    }

    @Test
    void noRawRussianLeftInChineseDocs(@TempDir Path dir) throws Exception {
        // 用中文 swagger 生成时不应残留俄文（超长首页文档除外，它们没被翻译）
        assumeTrue(Files.isRegularFile(Path.of("src/main/resources/swagger.zh-CN.json")));
        ObjectMapper mapper = new ObjectMapper();
        SpecDocument spec = SpecDocument.parse(
                mapper.readTree(Path.of("src/main/resources/swagger.zh-CN.json").toFile()));
        TypeRegistry registry = TypeRegistry.plan(spec);
        PackageResolver.resolve(spec, "io.github.syttz.ozon4j.model", "io.github.syttz.ozon4j.model.shared")
                .applyTo(registry);
        new ApiDocGenerator(spec, registry, new TypeMapper(registry)).writeTo(dir);

        String index = Files.readString(dir.resolve("README.md"));
        assertFalse(index.matches("(?s).*[А-Яа-яЁё]{5,}.*"), "索引页不应有大段俄文");
    }

    // ------------------------------------------------------------------ 中文名

    @Test
    void serviceListShowsChineseNames(@TempDir Path dir) throws Exception {
        assumeTrue(hasSwagger());
        generator().writeTo(dir);

        String index = Files.readString(dir.resolve("README.md"));
        assertTrue(index.contains("| 服务 | 中文名 |"), "表头应含中文名列");
        // 抽查几个曾经翻译错的
        assertTrue(index.contains("| Promos | 促销活动 |"), "Promos 应为促销活动");
        assertTrue(index.contains("| SellerActions | 卖家活动 |"), "SellerActions 应为卖家活动");
        assertTrue(index.contains("| FBS | FBS / rFBS 订单处理 |"), "FBS 中文名");
        // 不应再出现机器翻译的错误结果
        assertFalse(index.contains("臭氧股份"), "不应出现\"臭氧股份\"");
        assertFalse(index.contains("卖家的股票"), "不应出现\"卖家的股票\"");
        assertFalse(index.contains("黑色人"), "不应出现\"黑色人\"");
    }

    @Test
    void everyUsedTagHasChineseName() throws Exception {
        assumeTrue(hasSwagger());
        // 人工校对表必须覆盖全部被使用的 tag，新增服务时这条测试会失败提醒补充
        java.util.Set<String> missing = new java.util.TreeSet<>();
        for (String tag : usedTags) {
            if (!ServiceDisplayNames.tags().contains(tag)) {
                missing.add(tag);
            }
        }
        assertTrue(missing.isEmpty(), "以下 tag 缺少中文名: " + missing);
    }

    @Test
    void servicePageTitleIncludesChineseName(@TempDir Path dir) throws Exception {
        assumeTrue(hasSwagger());
        generator().writeTo(dir);
        String page = Files.readString(dir.resolve("promos.md"));
        assertTrue(page.startsWith("# Promos（促销活动）"), page.substring(0, 40));
    }
}
