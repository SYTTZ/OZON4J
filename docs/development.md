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
