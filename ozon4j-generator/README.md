# ozon4j-generator

把 OpenAPI / Swagger JSON 转换成 Java 代码的命令行工具：

- **模型**：`ozon4j-model` 的全部 POJO + Enum（2422 个类）；
- **client**：`ozon4j-core` 的 58 个子 Service 接口 + 门面（497 个同步方法，失败抛 `OzonErrorException`）。

`ozon4j-spring-boot-starter` 提供 `ozon.*` 配置的自动装配。

输入是 `ozon4j-generator/src/main/resources/swagger.json`（Ozon Seller API，约 3.9 MB，OpenAPI 3.0.0）。

> 该文件随生成器模块一起发布（它是生成器的输入），不会被 `ozon4j-model` 打进 jar。

## 快速开始

```bash
# 一条命令：编译生成器 -> 生成模型 + client（会覆盖旧文件）
./ozon4j-generator/generate.sh --clean

# 只生成模型（不动 ozon4j-core）
./ozon4j-generator/generate.sh --models-only --clean

# 只看统计，不写文件
./ozon4j-generator/generate.sh --dry-run
```

`generate.sh` 会自动定位本机 Maven 本地仓库里的 Jackson jar；只要求 JDK 17+ 与 Maven。

也可以手动运行：

```bash
java -cp "ozon4j-generator/target/classes:<jackson-databind/core/annotations jars>" \
  io.github.syttz.ozon4j.generator.GeneratorMain \
  --input  ozon4j-generator/src/main/resources/swagger.json \
  --output ozon4j-model/src/main/java \
  --package io.github.syttz.ozon4j.model --clean
```

参数：

| 参数 | 说明 |
| --- | --- |
| `--input <path>` | OpenAPI/Swagger JSON（必填） |
| `--output <dir>` | 生成文件根目录，一般是 `src/main/java`（必填） |
| `--package <pkg>` | 基础包名，默认 `io.github.syttz.ozon4j.model` |
| `--shared-package <name>` | 没有任何 operation 引用到的类型放哪个子包，默认 `shared` |
| `--clean` | 生成前删除输出包目录下的 `.java`（`generate.sh` 不再默认加） |
| `--client-output <dir>` | 同时生成 client 到该目录（如 `ozon4j-core/src/main/java`） |
| `--client-package <pkg>` | client 基础包名，默认 `io.github.syttz.ozon4j.core` |
| `--models-only` | 忽略 `--client-output`，只生成模型 |
| `--dry-run` | 只打印每个包的统计，不写文件 |

## 生成结果

- 2422 个模型类，按 operation 的 tag 分包（`io.github.syttz.ozon4j.model.fbs`、`...fbosupply`、`...sellerinfo` …），58 个包。
- 116 个 client 文件：`OzonClient` 门面 + `OzonClientImpl` + 57 个 `<Tag>Api` 接口及其 `impl`。
- 每个 `components.schemas` 条目一个类；字段里内联的 object / enum 也会生成独立类，例如
  `SellerInfoResponseRating` + 内联 `ranking` 对象 → `SellerInfoResponseRatingRanking`。
- 全量编译通过（`mvn -pl ozon4j-model compile`）。

POJO 风格（Lombok）：

```java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SellerInfoResponseRating {
    @JsonProperty("value_type")           // 永远输出原始 JSON 名
    private SellerInfoResponseRatingTypeEnum valueType;
}
```

枚举风格（可精确往返）：

```java
public enum RatingStatusEnum {
    UNKNOWN("UNKNOWN"),
    OK("OK");
    @JsonValue private final String value;
    @JsonCreator public static RatingStatusEnum fromValue(String value) { ... }
}
```

## 生成的 client

结构参照 WxJava 的「门面 + 子 Service」模式，区别是方法由 paths **生成**而不是手写：

```java
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("...").apiKey("...").build());

try {
    var resp = client.fbsApi().postingFbsList(request);   // 同步返回，失败抛异常
    handle(resp);
} catch (OzonErrorException e) {
    log.warn("{} {}", e.getHttpStatus(), e.getError().getMessage());
}

// 兜底：Ozon 新增但还没生成方法的接口
client.post("/v1/brand/new-endpoint", Map.of("q", "x"), Map.class);
client.postRaw("/v1/raw", "{\"id\":1}");
```

约定：

| 项 | 行为 |
| --- | --- |
| 返回值 | 同步 `T`，失败抛受检异常 `OzonErrorException` |
| 成功 | HTTP 200/2xx 解析成 `T` |
| 错误 | `default`/4xx/5xx → 抛 `OzonErrorException`，内含 `OzonError{httpStatus, code, codeName, message, details}` |
| 错误码 | `code` 同时支持数字（`3`）和字符串（`"RESOURCE_EXHAUSTED"`，429 官方示例是这种） |
| 重试 | 429/5xx/网络错误，指数退避；默认 `maxRetries=0`（不重试） |
| 鉴权 | 自动注入 `Client-Id` / `Api-Key` 头 |
| 无请求体的接口 | 自动发送 `{}`（Ozon 有 30 个） |
| 没有响应结构 | 返回 `OzonHttpClient.Empty`（41 个） |
| 二进制响应 | PDF/PNG 等直接返回 **`byte[]`**（不做 Base64，避免非 UTF-8 字节损坏） |
| multipart | 2 个上传接口用 `MultipartBody` 组装文件与文本分片 |
| 已下线接口 | 服务端仍返回 404 的接口自动打 `@deprecated` 并注明替代版本（25 个） |
| HTTP 实现 | 默认 `JDK_HTTP`（零第三方依赖）；另有 `JODD_HTTP` / `OK_HTTP` / `HTTP_COMPONENTS`，均需自行引入 |
| Spring | `ozon4j-spring-boot-starter` 自动装配 `OzonClient`，配置项见 `OzonProperties` |

## 为什么不用现成的 openapi-generator

这个文档里有大量不规范写法，现成工具会直接报错或生成不可编译的代码。生成器做了这些容错：

| 文档中的写法 | 处理方式 |
| --- | --- |
| `"type": "array of strings"` / `"timestamp"` / `"bool"` / `"int"` | 归一到标准类型 |
| `"format": " YYYY-MM-DD"`（带空格） | trim 后识别为 `LocalDate` |
| `"integer"/"uint64"`、`"string"/"int64"` | 统一 `Long` |
| `"enum": null` | 按普通类型处理，不生成空枚举 |
| `"ype": "object"`（拼写错误） | 当作 `type` 读取 |
| 字段名 `@type` | Java 字段 `atType` + `@JsonProperty("@type")` |
| `required` 里有、`properties` 里没有的字段（13 处） | 忽略并在类注释中说明 |
| `type: object` 但没有 properties | 生成空 POJO，且不加会冲突的 `@AllArgsConstructor` |
| `oneOf`（互斥必填） | 生成普通 POJO，把"至少提供一组"写进注释 |
| 描述里的 `<aside>`、`<br>`、`**bold**`、`` `code` `` | 转义并转成合法 Javadoc |
| 类名冲突：`money.Money` vs `moneyMoney`、仅大小写不同 | 稳定别名，且按大小写不敏感去重（兼容 macOS/Windows 文件系统） |

跨包引用统一使用全限定名，避免 2400 多个类"同名不同包"的 import 冲突。

## 代码结构

```
src/main/java/io/github/syttz/ozon4j/generator/
├── GeneratorMain.java        # 入口 + 可复用的 Generator
├── GeneratorOptions.java     # 命令行参数
├── GenerationResult.java     # 统计
├── client/
│   └── ClientRenderer.java  # paths -> 子 Service 接口 + 门面（WxJava 风格）
├── doc/
│   ├── ApiDocGenerator.java # swagger -> Markdown 接口文档
│   ├── DeadEndpoints.java   # 服务端已下线的接口清单（生成 @deprecated）
│   └── ServiceDisplayNames.java # 57 个 tag 的中文名
├── translate/
│   └── ...                  # swagger 俄文 -> 中文（见 tools/translate）
├── model/
│   ├── RawSchema.java        # 宽松读取的 schema 快照（不抛异常）
│   ├── SchemaReader.java     # JSON -> RawSchema，所有容错规则集中在这里
│   ├── SpecDocument.java     # paths / schemas / requestBodies
│   ├── TypeRegistry.java     # 类名规划、内联类命名、全局去重
│   ├── TypeMapper.java       # schema -> Java 类型
│   └── PackageResolver.java  # tag -> package 的归属计算
├── render/
│   ├── PojoRenderer.java     # POJO 渲染
│   ├── EnumRenderer.java     # enum 渲染
│   ├── Javadocs.java         # Javadoc 转义 / 摘要 / 枚举常量名
│   └── Escape.java           # 字符串字面量转义
└── util/
    ├── Names.java            # 驼峰、关键字、非法字符等命名规则
    └── JsonNodes.java        # Jackson 树遍历辅助
```

## 测试

```bash
mvn -pl ozon4j-generator test
```

50 个测试：命名规则、schema 归一化、分包规则、Javadoc 转义，以及对真实 `swagger.json`
生成结果的结构校验（类名全局唯一、引用可解析、无非法 token、空对象不带
`@AllArgsConstructor` 等）。
