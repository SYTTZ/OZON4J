package io.github.syttz.ozon4j.generator.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * 分包规则测试。
 */
class PackageNamingTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void tagToPackageShortensByTwoWords() {
        assertEquals("pricesstocks", PackageResolver.shortPackageName("Prices&StocksAPI", 2));
        assertEquals("fbswarehouse", PackageResolver.shortPackageName("FBSWarehouseSetup", 2));
        assertEquals("deliveryfbs", PackageResolver.shortPackageName("DeliveryFBS", 2));
        assertEquals("deliveryfbp", PackageResolver.shortPackageName("DeliveryFBPDraft", 2));
        assertEquals("fbsr", PackageResolver.shortPackageName("FBS&rFBSMarks", 2));
        assertEquals("questionsanswers", PackageResolver.shortPackageName("Questions&Answers", 2));
        assertEquals("sellerinfo", PackageResolver.shortPackageName("SellerInfo", 2));
    }

    @Test
    void collidingShortNamesFallBackToFullName() throws Exception {
        String json = """
                {"paths": {
                  "/a": {"post": {"tags": ["DeliveryFBS"], "responses": {}}},
                  "/b": {"post": {"tags": ["DeliveryFBSMarks"], "responses": {}}},
                  "/c": {"post": {"tags": ["DeliveryFBS"], "responses": {}}}
                }, "components": {"schemas": {}}}
                """;
        SpecDocument doc = SpecDocument.parse(mapper.readTree(json));
        var packages = PackageResolver.resolve(doc, "io.github.syttz.ozon4j.model", "shared").tagPackages();
        assertEquals("deliveryfbs", packages.get("DeliveryFBS"));
        assertEquals("deliveryfbsmarks", packages.get("DeliveryFBSMarks"));
        assertEquals(2, packages.values().stream().distinct().count());
    }

    @Test
    void refChainAndInlineObjectsFollowFirstTag() throws Exception {
        String json = """
                {
                  "info": {"title": "t"},
                  "paths": {
                    "/v1/known": {"post": {"tags": ["Known"],
                      "requestBody": {"content": {"application/json": {"schema": {"$ref": "#/components/schemas/InlineBody"}}}},
                      "responses": {"200": {"content": {"application/json": {"schema": {"$ref": "#/components/schemas/KnownResponse"}}}}}}},
                    "/v1/other": {"post": {"tags": ["Other"],
                      "responses": {"200": {"content": {"application/json": {"schema": {"$ref": "#/components/schemas/KnownResponse"}}}}}}}
                  },
                  "components": {"schemas": {
                    "KnownResponse": {"type": "object", "properties": {
                        "child": {"$ref": "#/components/schemas/Child"},
                        "inline": {"type": "object", "properties": {"x": {"type": "string"}}},
                        "list": {"type": "array", "items": {"type": "object", "properties": {"y": {"type": "string"}}}}
                    }},
                    "Child": {"type": "object"},
                    "InlineBody": {"type": "object", "properties": {"z": {"type": "string"}}},
                    "Orphan": {"type": "object"}
                  }}
                }
                """;
        SpecDocument doc = SpecDocument.parse(mapper.readTree(json));
        PackageResolver resolver = PackageResolver.resolve(doc, "io.github.syttz.ozon4j.model", "shared");

        assertEquals("known", resolver.rootPackages().get("KnownResponse"));
        // 内联 requestBody 里的 $ref 也算被引用（swagger.json 里 463 个 requestBody 是内联的）
        assertEquals("known", resolver.rootPackages().get("InlineBody"));
        // $ref 链上的类型跟随引用方
        assertEquals("known", resolver.rootPackages().get("Child"));
        // 多个 tag 引用同一类型：归给文档顺序里的第一个
        org.junit.jupiter.api.Assertions.assertTrue(
                resolver.reachableFrom().get("KnownResponse").startsWith("Known/POST /v1/known"),
                resolver.reachableFrom().get("KnownResponse"));
        // 完全没有被引用的进 shared
        assertEquals("shared", resolver.rootPackages().get("Orphan"));

        TypeRegistry registry = TypeRegistry.plan(doc);
        resolver.applyTo(registry);
        var inline = registry.infoOfSource("#/components/schemas/KnownResponse/properties/inline");
        assertNotNull(inline, "内联对象没有生成独立类型");
        assertEquals("KnownResponseInline", inline.className);
        assertEquals("io.github.syttz.ozon4j.model.known", inline.packageName);
        // 数组内层匿名对象命名追加 Item
        var listItem = registry.infoOfSource("#/components/schemas/KnownResponse/properties/list/items");
        assertNotNull(listItem, "数组内层对象没有生成独立类型");
        assertEquals("KnownResponseListItem", listItem.className);
    }

    @Test
    void sameStrippedClassNameGetsAliases() throws Exception {
        String json = """
                {"components": {"schemas": {
                    "moneyMoney": {"type": "object", "properties": {"amount": {"type": "string"}}},
                    "money.Money": {"type": "object", "properties": {"amount": {"type": "string"}}}
                }}, "paths": {}}
                """;
        SpecDocument doc = SpecDocument.parse(mapper.readTree(json));
        TypeRegistry registry = TypeRegistry.plan(doc);
        String first = registry.infoOfSource("moneyMoney").className;
        String second = registry.infoOfSource("money.Money").className;
        assertFalse(first.equals(second), first + " / " + second);
    }

    @Test
    void inlineClassNamesDoNotShadowComponentClasses() throws Exception {
        String json = """
                {"components": {"schemas": {
                    "Parent": {"type": "object", "properties": {"child": {"type": "object", "properties": {"leaf": {"type": "string"}}}}},
                    "ParentChild": {"type": "object"}
                }}, "paths": {}}
                """;
        SpecDocument doc = SpecDocument.parse(mapper.readTree(json));
        TypeRegistry registry = TypeRegistry.plan(doc);
        String component = registry.infoOfSource("ParentChild").className;
        String inline = registry.infoOfSource("#/components/schemas/Parent/properties/child").className;
        assertFalse(component.equals(inline), component + " / " + inline);
    }
}
