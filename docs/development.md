# 开发与代码生成

本项目所有模型与 client 代码都由 `swagger.json` 自动生成，**不要手改生成产物**。

## 构建

```bash
mvn clean install
```

## 重新生成代码

```bash
./ozon4j-generator/generate.sh --clean          # 模型 + client
./ozon4j-generator/generate.sh --models-only    # 只生成模型
./ozon4j-generator/generate.sh --dry-run        # 只看统计
```

等价的手动命令：

```bash
java -cp <classpath> io.github.syttz.ozon4j.generator.GeneratorMain \
     --input  ozon4j-generator/src/main/resources/swagger.json \
     --output ozon4j-model/src/main/java \
     --client-output ozon4j-core/src/main/java \
     --client-package io.github.syttz.ozon4j.core
```

## 生成接口文档

```bash
java -cp <classpath> io.github.syttz.ozon4j.generator.GeneratorMain \
     --input  ozon4j-generator/src/main/resources/swagger.zh-CN.json \
     --output ozon4j-model/src/main/java \
     --models-only \
     --doc-output docs/api
```

## 更新 swagger.json

Ozon 更新文档后：

1. 替换 `ozon4j-generator/src/main/resources/swagger.json`
2. 重新翻译：`TranslateMain --engine local --model /tmp/nllb`（增量，已翻过的跳过）
3. 重新生成代码与文档

---

## 类型映射

| OpenAPI | Java | 说明 |
| --- | --- | --- |
| `integer/int32` | `Integer` | |
| `integer/int64`、无 format | `Long` | Ozon 的 ID 全是 int64 |
| `number` | `Double` | |
| `boolean` | `Boolean` | |
| `string/date-time` | `OffsetDateTime` | Ozon 返回 UTC（`Z` 结尾） |
| `string/date` | `LocalDate` | |
| `string/byte` | `byte[]` | 配 `@JsonFormat(shape = STRING)` |
| `array` | `List<T>` | |
| `object`（无 properties） | `Map<String, Object>` | 比空 POJO 安全 |
| `$ref` | 目标类 | 跨包用全限定名 |
| `enum` | 枚举类 | 独立文件 |

**全部使用包装类型**：Ozon 大量字段可空，避免 NPE。

## 容错处理

`swagger.json` 里有不少不规范写法，生成器做了归一化：

| 脏数据 | 处理 |
| --- | --- |
| `type: "array of strings"` | 视为 `array` |
| `format: " YYYY-MM-DD"` | 去空格后匹配 |
| `type: "timestamp"` | 视为 `string` |
| `"ype": "object"`（拼错） | 有 properties 就当对象 |
| `"enum": null` | 按普通类型处理 |
| `properties` 下直接写 `$ref` | `$ref` 优先 |

原则：**永远不抛异常，拿不准就降级，保底产物必须能编译**。

## 模块

```
ozon4j-generator/src/main/java/com/syt/ozon4j/generator/
├── GeneratorMain.java          生成入口（模型 + client + 文档）
├── model/                      解析与类型规划
│   ├── RawSchema.java          宽容解析的类型快照
│   ├── SchemaReader.java       JSON → RawSchema
│   ├── SpecDocument.java       文档整体解析
│   ├── TypeRegistry.java       类名规划、内联对象命名
│   ├── TypeMapper.java         OpenAPI 类型 → Java 类型
│   └── PackageResolver.java    tag → 包名
├── render/                     Java 代码渲染
├── client/                     client 代码渲染
├── doc/                        Markdown 接口文档生成
└── translate/                  俄文翻译
```

## 翻译俄文

Ozon 文档 99% 是俄文。仓库内置本地翻译工具（NLLB 模型，无配额限制），
已把 4512 条描述译成中文，缓存在 `translations/zh-CN.json`：

```bash
# 统计待翻译量
java -cp ... io.github.syttz.ozon4j.generator.translate.TranslateMain --scan

# 增量翻译
java -cp ... io.github.syttz.ozon4j.generator.translate.TranslateMain \
     --engine local --model /tmp/nllb
```

模型准备与完整说明见 [tools/translate/README.md](../tools/translate/README.md)。

## 测试

```bash
mvn test
```

| 模块 | 测试数 | 覆盖 |
| --- | ---: | --- |
| `ozon4j-generator` | 65 | 命名、schema 归一化、分包、Javadoc、真实文档生成、翻译、接口文档 |
| `ozon4j-core` | 55 | 4 种 HTTP 实现 × 12 个场景（48）+ 7 个单例：错误码、重试、multipart、二进制 |
| `ozon4j-spring-boot-starter` | 6 | 自动装配、属性绑定、缺省凭据报错 |
| `ozon4j-test` | 13 | 假服务器自身行为 |

提交前请确保 `mvn clean install` 通过，且生成的产物已一并提交。

## 全接口实测结果

用真实 LOTMI 账户对全部 497 个接口扫描过两轮（50 请求/秒），结论如下。

### 第一轮：默认参数

| 结果 | 数量 |
| --- | --- |
| 成功返回并解析 | 33 |
| 参数校验失败（400） | 392 |
| 接口已下线（404 page not found） | 25 |
| 无权限（403） | 23 |
| 限流（429） | 4 |

### 第二轮：填充真实 ID

先从可用接口采集 `description_category_id`、`type_id`、`warehouse_id` 等真实值，
再扫描一遍，成功数从 33 提升到 **52**。

### 结论

1. **SDK 结构正确**：451 个接口路径可达、请求格式正确、错误可正确解析
2. **392 个参数错是测试数据不足**：错误信息全是 `XxxId: value is required`，
   而该测试店铺 `total: 0`（无商品/订单/供应链），无法构造合法值
3. **25 个接口服务端已下线**，生成器已自动加 `@deprecated` 并注明替代版本
   （见 `DeadEndpoints`，共标注 25 个方法）
4. **`/v1/warehouse/list` 等老版本在 Ozon 官方域名同样 404**，属于文档滞后而非 SDK 问题

### 限流阈值实测

用 `sellerInfo` 逐个压测，得到 LOTMI 的并发上限：

| 并发 | 总量 | 结果 |
| --- | --- | --- |
| 10 | 100 | 全部 200（约 10 req/s） |
| 20 | 100 | 全部 200（约 **20 req/s**，安全上限） |
| 40 | 200 | 133 个 200 + **67 个 429**（超标） |

**结论：安全速率约 20 req/s。** 之前按 50 req/s 扫描会导致 4-20 个请求被限流，
降速到 20 req/s 后 429 从 20 个降到 3 个。

### 接口级独立配额

有 2 个接口即使**单独调用、间隔 60 秒**也持续返回 429：

```
/v1/notification/list          → 429 {"code":8,"message":"You have reached request rate limit per second"}
/v1/product/info/subscription  → 429 {"code":8,...}
```

同一时刻 `/v1/seller/info` 返回 200，说明这不是全局限流，
而是这两个接口在该账户上**单独的配额限制**（可能因账户等级或接口特性）。
SDK 侧处理方式：这两个方法会抛 `OzonErrorException`（`code=8`、HTTP 429），
调用方需自行降频或联系 Ozon 提升配额。

### 复现方式

扫描程序是临时脚本，未入库。复现需要：
- 真实凭据（`sandbox.properties`）
- 反射遍历 `OzonClient` 的 58 个服务方法
- 限速 50/s（Ozon 仍有 429，建议生产环境开 `maxRetries`）
