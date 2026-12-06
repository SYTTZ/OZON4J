# ozon4j

**Ozon Seller API 的非官方 Java SDK。**

从 Ozon 官方 OpenAPI 文档（`swagger.json`，约 3.9 MB）自动生成全部请求/响应模型与 client 代码。
设计上**对齐 [WxJava](https://github.com/binarywang/WxJava)**：同步阻塞调用、受检异常、门面 + 子 Service 分层、
错误码枚举、可插拔 HTTP 实现、运行时可调重试。

| 指标 | 数值 |
| --- | --- |
| 覆盖接口 | **497** 个（文档内全部 operation） |
| 模型类 | **2422** 个，按业务领域分 **57** 个包 |
| 子 Service | **57** 个接口 + 57 个实现 |
| 错误码 | **18** 个 gRPC 标准码 |
| HTTP 实现 | 5 种：JDK 内置（默认）/ Jodd / Apache HC4 / OkHttp / Apache HC5，与 WxJava 的 `HttpClientType` 对齐 |

---

## 目录

- [特性](#特性)
- [模块结构](#模块结构)
- [环境要求](#环境要求)
- [快速开始](#快速开始)
- [使用方式](#使用方式)
  - [基本调用](#基本调用)
  - [错误处理](#错误处理)
  - [错误码枚举](#错误码枚举)
  - [获取子 Service](#获取子-service)
  - [通用兜底](#通用兜底)
  - [回调处理响应](#回调处理响应)
- [配置](#配置)
- [HTTP 实现](#http-实现)
- [重试](#重试)
- [Spring Boot](#spring-boot)
- [与 WxJava 的对应关系](#与-wxjava-的对应关系)
- [代码生成](#代码生成)
- [特殊接口](#特殊接口)
- [设计说明](#设计说明)
- [开发测试](#开发测试)
- [常见问题](#常见问题)
- [限制](#限制)

---

## 特性

| 能力 | 说明 |
| --- | --- |
| 全量模型 | 文档内 2373 个 schema + 内联对象，共 2422 个 Java 类，字段级 Javadoc |
| 类型化 client | 497 个操作全部生成强类型方法，不用裸 `Map` |
| 同步 + 受检异常 | `T method() throws OzonErrorException`，失败必须处理，编译器兜底 |
| 错误码枚举 | `OzonErrorCode.RESOURCE_EXHAUSTED` 可直接 `switch`，带中文说明和 `isRetryable()` |
| 多 HTTP 实现 | JDK 内置（零第三方依赖）或 OkHttp（复用企业代理/拦截器） |
| 运行时调重试 | `setMaxRetryTimes` / `setRetrySleepMillis`，与 WxJava 同名同义 |
| 容错生成 | 文档里 7 类不规范写法已归一化，2422 个类 0 编译错误 |
| 可重生成 | Ozon 更新文档后一条命令重新生成模型与 client |
| Spring Boot | `ozon.client-id` / `ozon.api-key` 即可注入 `OzonClient` |
| 测试支持 | `ozon4j-test` 内置假 Ozon 服务器与真实响应样本，零第三方依赖 |
| 中文化 | 内置翻译工具，可把 4512 条俄文描述译成中文，再生成中文 Javadoc |
| 接口文档 | `--doc-output` 生成 Markdown 文档，每条接口都带**可直接运行的 Java 调用代码** |

---

## 模块结构

```
ozon4j-parent
├── ozon4j-model                 生成的 POJO + Enum（2422 个类，57 个包）
├── ozon4j-core                  门面 + 子 Service + 错误类型 + HTTP 抽象（13 个手写类 + 116 个生成类）
├── ozon4j-generator             OpenAPI → Java 代码生成器（工具，不进运行时依赖）
└── ozon4j-spring-boot-starter   Spring Boot 自动配置
```

依赖：`core → model`；`starter → core`；`test → core`；`generator` 独立。

关键包：

```
com.syt.ozon4j.core
├── api.OzonClient                       门面接口
├── api.impl.OzonClientImpl              门面实现
├── api.<tag>.XxxApi                     子 Service（57 个）
├── api.<tag>.impl.XxxApiImpl            子 Service 实现
├── error.OzonErrorException             受检异常（对应 WxErrorException）
├── result.OzonError                     错误数据（对应 WxError）
├── result.OzonErrorCode                 错误码枚举（对应 WxMpErrorMsgEnum）
├── config.OzonClientConfig              配置
└── http
    ├── OzonHttpClient                   执行器抽象
    ├── AbstractOzonHttpClient           公共逻辑：序列化/鉴权/错误解析/重试
    ├── JdkOzonHttpClient                默认实现
    ├── OkHttpOzonHttpClient             可选实现
    ├── OzonHttpClients                  工厂
    ├── HttpClientKind                   实现类型枚举
    ├── RequestExecutor<T,E>             单次执行器（对应 WxJava 同名接口）
    └── ResponseHandler<T>               响应回调（对应 WxJava 同名接口）
```

---

## 环境要求

| 项 | 版本 |
| --- | --- |
| JDK | **17+** |
| Maven | 3.6.3+ |

依赖版本：Jackson 2.17.1、Lombok 1.18.38、SLF4J 2.0.13、OkHttp 4.12.0（可选）、Spring Boot 3.5.x（仅 starter）。

---

## 快速开始

```xml
<dependency>
    <groupId>com.syt</groupId>
    <artifactId>ozon4j-core</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

```java
import com.syt.ozon4j.core.api.OzonClient;
import com.syt.ozon4j.core.api.impl.OzonClientImpl;
import com.syt.ozon4j.core.config.OzonClientConfig;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.result.OzonErrorCode;
import com.syt.ozon4j.model.sellerinfo.V1SellerInfoResponse;

OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId(System.getenv("OZON_CLIENT_ID"))
        .apiKey(System.getenv("OZON_API_KEY"))
        .build());

try {
    V1SellerInfoResponse info = client.sellerInfoApi().sellerInfo();
    System.out.println(info.getCompany().getName());
} catch (OzonErrorException e) {
    OzonErrorCode code = e.getError().getErrorCode();
    if (code == OzonErrorCode.UNAUTHENTICATED) {
        System.err.println("凭据无效");
    } else {
        System.err.printf("失败 HTTP=%d code=%d %s%n", e.getHttpStatus(), e.getCode(), e.getError().getMessage());
    }
} finally {
    client.close();   // 释放连接池
}
```

---

## 使用方式

### 基本调用

所有子 Service 方法都是**同步阻塞**、**返回强类型对象**、**失败抛 `OzonErrorException`**：

```java
// 带请求体
Postingv4PostingFbsListResponse resp = client.fbsApi().postingFbsList(request);

// 无请求体（SDK 自动发送 {}，Ozon 有 30 个接口如此）
PostingCancelReasonListResponse reasons = client.fbsApi().getPostingFbsCancelReasonList();

// GET 接口（Ozon 只有 5 个，例如 /v1/actions 在 Promos 下）
SellerapiGetSellerActionsV1Response actions = client.promosApi().promos();
```

### 错误处理

```java
try {
    client.reportApi().reportList(request);
} catch (OzonErrorException e) {
    if (e.isTransportError()) {
        // 网络层：连接失败、超时、响应体非法
    } else {
        // 业务层：Ozon 返回了错误体
        System.out.println(e.getHttpStatus());        // 400 / 429 / 500 ...
        System.out.println(e.getCode());              // 3 / 8 / 14
        System.out.println(e.getError().getMessage()); // 原始错误描述
    }
}
```

### 错误码枚举

```java
try {
    client.fbsApi().postingFbsList(request);
} catch (OzonErrorException e) {
    switch (e.getError().getErrorCode()) {
        case RESOURCE_EXHAUSTED -> retryLater();      // 8：限流
        case PERMISSION_DENIED  -> checkApiKey();     // 7：无权限
        case INVALID_ARGUMENT   -> badRequest(e);     // 3：参数错误
        default                 -> throw e;
    }
}
```

常用错误码：

| 常量 | code | 含义 |
| --- | --- | --- |
| `INVALID_ARGUMENT` | 3 | 参数错误 |
| `NOT_FOUND` | 5 | 资源不存在 |
| `PERMISSION_DENIED` | 7 | Api-Key 无该方法权限 |
| `RESOURCE_EXHAUSTED` | 8 | 超出配额/限流 |
| `UNAVAILABLE` | 14 | 服务暂不可用 |
| `UNAUTHENTICATED` | 16 | Client-Id 或 Api-Key 无效 |

`isRetryable()` 可判断是否值得重试；`fromCode(8)` / `fromCodeName("RESOURCE_EXHAUSTED")` 支持双向查找
（Ozon 部分接口返回字符串错误码）。

### 获取子 Service

57 个 tag → 57 个子 Service，门面负责获取：

| tag | 访问器 |
| --- | --- |
| `SellerInfo` | `client.sellerInfoApi()` |
| `FBS` | `client.fbsApi()` |
| `FBO` | `client.fboApi()` |
| `DeliveryFBS` | `client.deliveryFBSApi()` |
| `ProductAPI` | `client.productAPIApi()` |
| `Prices&StocksAPI` | `client.pricesStocksAPIApi()` |
| `Promos` | `client.promosApi()` |
| `WarehouseAPI` | `client.warehouseAPIApi()` |
| `APIkey` | `client.apIkeyApi()` |

> `apIkeyApi` 是已知的命名瑕疵（`API` + `key` 粘连被切成 `AP` + `Ikey`），仅影响这一个访问器。
> IDE 中输入 `client.` 会自动补全全部 57 个访问器。

### 通用兜底

Ozon 文档更新频繁，新接口可能在重新生成前就要用：

```java
// 已知返回类型
MyResponse r = client.post("/v1/new/endpoint", Map.of("q", "x"), MyResponse.class);

// 只关心成功/失败（响应结构未建模）
client.post("/v1/some/endpoint", body);

// 原始文本
String raw = client.postRaw("/v1/raw", "{\"id\":1}");
```

### 回调处理响应

需要“解析完立刻处理”而不是拿回对象时，用执行器层的 `ResponseHandler`：

```java
OzonHttpClient executor = OzonHttpClients.create(config);
executor.execute("/v1/posting/fbs/list", request, PostingListResponse.class,
        resp -> log.info("拿到 {} 条", resp.getResult().getPostings().size()));
```

---

## 配置

### 代码内

```java
OzonClientConfig.builder()
        .clientId("123")                              // 必填，请求头 Client-Id
        .apiKey("xxx")                                // 必填，请求头 Api-Key
        .baseUrl(OzonClientConfig.DEFAULT_BASE_URL)   // 默认 https://api-seller.ozon.ru
        .callTimeout(Duration.ofSeconds(60))          // 默认 60s
        .maxRetries(0)                                // 默认不重试
        .retryBaseMillis(500)                         // 退避基数
        .httpClientKind(HttpClientKind.JDK_HTTP)      // 默认 JDK_HTTP
        .okHttpClient(existing)                       // 传入后自动切到 OK_HTTP
        .build();
```

### Spring Boot（`ozon.*`）

| 配置项 | 默认值 | 说明 |
| --- | --- | --- |
| `ozon.client-id` | — | **必填** |
| `ozon.api-key` | — | **必填** |
| `ozon.base-url` | `https://api-seller.ozon.ru` | 网关地址 |
| `ozon.call-timeout` | `60s` | 单次调用超时 |
| `ozon.max-retries` | `0` | 重试次数 |
| `ozon.retry-base-millis` | `500` | 退避基数 |
| `ozon.http-client` | `JDK_HTTP` | `JDK_HTTP` / `JODD_HTTP` / `APACHE_HTTP` / `OK_HTTP` / `HTTP_COMPONENTS` |
| `ozon.enabled` | `true` | `false` 关闭自动装配 |

缺失凭据时启动直接报错并提示需要配置的键名。

---

## HTTP 实现

| `HttpClientKind` | 类 | 依赖 | 说明 |
| --- | --- | --- | --- |
| `JDK_HTTP`（默认） | `JdkOzonHttpClient` | 无（JDK 17 自带） | ozon4j 额外提供，零依赖 |
| `JODD_HTTP` | `JoddOzonHttpClient` | `org.jodd:jodd-http`（`provided`） | 对应 WxJava `JODD_HTTP` |
| `APACHE_HTTP` | `ApacheHttpClient4OzonHttpClient` | `org.apache.httpcomponents:httpclient`（`provided`） | 对应 WxJava `APACHE_HTTP` |
| `OK_HTTP` | `OkHttpOzonHttpClient` | `com.squareup.okhttp3:okhttp`（`provided`） | 对应 WxJava `OK_HTTP` |
| `HTTP_COMPONENTS` | `ApacheHttpClient5OzonHttpClient` | `org.apache.httpcomponents.client5:httpclient5`（`provided`） | 对应 WxJava `HTTP_COMPONENTS` |

```java
// 切换
OzonClientConfig.builder().httpClientKind(HttpClientKind.OK_HTTP)...
// 或复用已有客户端
OzonClientConfig.builder().okHttpClient(existingOkHttpClient)...
OzonClientConfig.builder().httpClientKind(HttpClientKind.HTTP_COMPONENTS)...
```

> Apache HC4/HC5 实现内部已关闭自带重试（`disableAutomaticRetries`），避免与 SDK 的重试叠加。
> Jodd 把连接错误抛成未受检的 `HttpException`，实现里已转成 `IOException`，确保重试逻辑生效。

每种实现同时实现 `RequestHttp<H, P>`，可以取出底层客户端做额外配置：

```java
OkHttpOzonHttpClient c = ...;
OkHttpClient raw = c.getRequestHttpClient();
HttpClientKind type = c.getRequestType();
```

OkHttp 实现通过反射加载：选 `JDK_HTTP` 时不会触碰 okhttp 类；误选 `OK_HTTP` 又未引入依赖会得到明确报错。
两套实现共享 `AbstractOzonHttpClient` 的重试/解析/错误分类逻辑，行为一致。

---

## 重试

| 场景 | 是否重试 |
| --- | --- |
| 429（限流）、5xx | 是 |
| 网络错误、超时 | 是 |
| SSL/证书错误 | 否 |
| 4xx 客户端错误 | 否 |

第 n 次重试等待 `retryBaseMillis × 2^n`。可运行时调整（对后续调用生效）：

```java
client.setMaxRetryTimes(3);
client.setRetrySleepMillis(500);
```

---

## Spring Boot

```xml
<dependency>
    <groupId>com.syt</groupId>
    <artifactId>ozon4j-spring-boot-starter</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

```yaml
ozon:
  client-id: "123456"
  api-key: "xxxx-xxxx"
```

```java
@Service
public class SellerService {
    private final OzonClient client;

    public SellerService(OzonClient client) { this.client = client; }

    public String companyName() throws OzonErrorException {
        return client.sellerInfoApi().sellerInfo().getCompany().getName();
    }
}
```

自动配置使用 `@ConditionalOnMissingBean`，自己声明 `OzonClient` bean 即可接管。

---

## 与 WxJava 的对应关系

| WxJava | ozon4j |
| --- | --- |
| `WxMpService`（门面） | `OzonClient` |
| `WxMpUserService` 等子 Service | `SellerInfoApi`、`FbsApi` 等 57 个 |
| `WxMpUserService.userInfo(...) throws WxErrorException` | `SellerInfoApi.sellerInfo() throws OzonErrorException` |
| `WxErrorException` / `WxError` | `OzonErrorException` / `OzonError` |
| `WxMpErrorMsgEnum` 错误码枚举 | `OzonErrorCode` |
| `RequestExecutor<T,E>` | `RequestExecutor<T,E>` |
| `ResponseHandler<T>` | `ResponseHandler<T>` |
| `HttpClientType`（4 种：JODD_HTTP / APACHE_HTTP / OK_HTTP / HTTP_COMPONENTS） | `HttpClientKind`（5 种，多一个 JDK_HTTP） |
| `RequestHttp<H,P>`（getRequestHttpClient / getRequestHttpProxy / getRequestType） | 每种实现都实现 `RequestHttp<H,P>` |
| `setMaxRetryTimes` / `setRetrySleepMillis` | 同名方法 |
| 同步阻塞，无异步 API | 同 |

差异：WxJava 的 `WxService.post(url, json)` 返回 `String`；ozon4j 在门面上额外提供了类型化兜底
`<T> T post(path, body, Class<T>)`。

---

## 代码生成

模型与 client 全部由 `ozon4j-generator` 从 `ozon4j-generator/src/main/resources/swagger.json` 生成。
（`swagger.json` 是生成器的输入资源，不属于模型模块，因此不会被打进 `ozon4j-model` 的 jar。）

```bash
# 重新生成模型 + client
./ozon4j-generator/generate.sh --clean

# 只生成模型
./ozon4j-generator/generate.sh --models-only --clean

# 只看统计
./ozon4j-generator/generate.sh --dry-run
```

脚本自动定位 Maven（可用 `MVN=/path/to/mvn` 指定）。参数：

| 参数 | 说明 |
| --- | --- |
| `--input <path>` | OpenAPI/Swagger JSON（必填） |
| `--output <dir>` | 模型输出根目录（必填） |
| `--package <pkg>` | 模型包名，默认 `com.syt.ozon4j.model` |
| `--client-output <dir>` | client 输出根目录 |
| `--client-package <pkg>` | client 包名，默认 `com.syt.ozon4j.core` |
| `--models-only` | 只生成模型 |
| `--shared-package <name>` | 未被引用的类型放哪个子包，默认 `shared` |
| `--clean` | 生成前删除旧的生成文件 |
| `--dry-run` | 只统计不写文件 |

---

## 中文化（俄文 → 中文）

Ozon 文档 99% 的 description 是俄文（4512 条唯一文本，约 115 万字符），生成的 Javadoc 也是俄文。
仓库内置一个翻译工具，把描述译成中文后再生成代码。

```bash
# 1. 统计待翻译量
java -cp ... com.syt.ozon4j.generator.translate.TranslateMain --scan

# 2. 翻译（本地 NLLB 模型，无配额限制）
java -cp ... com.syt.ozon4j.generator.translate.TranslateMain \
     --engine local --model /tmp/nllb

# 3. 用中文版 swagger 重新生成代码
java -cp ... com.syt.ozon4j.generator.GeneratorMain \
     --input ozon4j-generator/src/main/resources/swagger.zh-CN.json \
     --output ozon4j-model/src/main/java
```

特性：

| 能力 | 说明 |
| --- | --- |
| 只翻文档字段 | 只处理 `description` / `summary` / `x-displayName`；字段名、枚举值、`example` 不翻译 |
| 结构保护 | HTML 标签、`` `code` ``、URL、`{变量}` 翻译前转占位符，翻译后还原 |
| 术语修正 | `Glossary` 把「装运单→发货单」「销售员→卖家」「库存→仓库」等错译统一 |
| 缓存续传 | 译文存 `translations/zh-CN.json`，中断后重跑只翻剩余部分 |
| 引擎可切换 | `--engine local`（NLLB 直译）、`mymemory`（免费 API）、`echo`（测试） |

详见 [`tools/translate/README.md`](tools/translate/README.md)。

> 机器翻译质量有限，关键描述（错误码、金额单位）建议人工抽查。

## 接口文档

用 `--doc-output` 生成 Markdown 接口文档，与 SDK 代码一一对应：

```bash
java -cp ... com.syt.ozon4j.generator.GeneratorMain \
     --input ozon4j-generator/src/main/resources/swagger.zh-CN.json \
     --output ozon4j-model/src/main/java \
     --models-only \
     --doc-output docs/api
```

产物（已提交在仓库里）：

```
docs/api/
├── README.md          57 个服务、497 个接口的索引 + 通用约定
├── fbs.md             FBS 服务的 25 个接口
└── ...                每个 tag 一个文件
```

每条接口包含：

| 内容 | 说明 |
| --- | --- |
| **服务中文名** | 如 `Promos` → `促销活动`（人工校对，见 `ServiceDisplayNames`） |
| 接口路径 | `POST /v4/posting/fbs/unfulfilled/list` |
| **可直接运行的 Java 调用** | 含 client 构造、请求构造（`@Builder`）、调用与异常处理 |
| 请求参数表 | 字段名、类型（含全限定名）、是否必填、中文说明 |
| 响应与错误码 | 返回类型、错误状态码含义 |

例如 [docs/api/fbs.md](docs/api/fbs.md) 里的 `获取未经处理的发送列表`：

```java
com.syt.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListRequest request =
        com.syt.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListRequest.builder()
        .cursor("示例值")
        .filter(Postingv4PostingFbsUnfulfilledListRequestFilter.builder().build())
        .limit(123L)
        .build();

com.syt.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListResponse response =
        client.fbsApi().postingFbsUnfulfilledList(request);
```

> 文档里的访问器名、方法名、类型名全部由生成器从同一份 swagger 推导，
> 与 `ozon4j-core` 的 client 代码严格一致，不会出现"文档写的和代码不一样"。

## 特殊接口

| 情况 | 数量 | 处理 |
| --- | --- | --- |
| 成功响应未建模 | 37 | 返回 `OzonHttpClient.Empty` |
| 二进制响应（PDF/PNG） | 10 | 返回 `String`（Base64） |
| 无请求体的 POST | 30 | 自动发送 `{}` |
| 请求体是 multipart | 2 | 抛"暂不支持"，请用兜底 |
| 请求体引用了响应类型（文档笔误） | 若干 | 生成无参方法 |

---

## 设计说明

### 为什么不拆「请求 / 响应」包

- 80% 的类名已带 `Request` / `Response`，分包重复信息；
- 有 7 个 schema 同时被当作请求体与响应体（如 `v1Empty`），硬拆必须复制类型；
- 枚举本质是字符串常量，请求与响应共用同一类型才正确。

### 为什么跨包引用用全限定名

2422 个类存在大量「同名不同包」（57 个包各自都有 `V1Empty` 之类）。全限定名避免 import 冲突。

### 文档不规范写法的归一化

| 文档写法 | 处理 |
| --- | --- |
| `"type": "array of strings"` / `"timestamp"` / `"bool"` / `"int"` | 归一化 |
| `"format": " YYYY-MM-DD"`（带空格） | trim 后识别为 `LocalDate` |
| `"integer"/"uint64"`、`"string"/"int64"` | 统一 `Long` |
| `"enum": null` | 按普通类型处理 |
| 字段名 `@type` | `atType` + `@JsonProperty("@type")` |
| `required` 声明但 `properties` 不存在 | 忽略并写进注释 |
| 类名冲突（`money.Money` vs `moneyMoney`、仅大小写不同） | 稳定别名 + 大小写不敏感去重 |

### 错误体为什么要独立建模

文档里同一个 `code` 字段有两种形态：`rpcStatus` 里是数字（`3`），而 429 的官方示例是字符串
（`"RESOURCE_EXHAUSTED"`）；还有接口只返回 `message`。所以 `OzonError` 自己宽松解析，同时保留
`code` 与 `codeName`，与生成的模型解耦。

---

## 开发测试

```bash
mvn clean install -DskipTests   # 编译
mvn test                        # 测试
```

| 模块 | 测试数 | 覆盖 |
| --- | --- | --- |
| `ozon4j-generator` | 65 | 命名、schema 归一化、分包、Javadoc 转义、真实文档生成结果校验 |
| `ozon4j-core` | 60 | MockWebServer 集成，参数化跑两套实现 |
| `ozon4j-spring-boot-starter` | 6 | 自动装配、属性绑定、缺省凭据报错、`enabled=false`、自定义 bean |
| `ozon4j-test` | 13 | 假服务器自身的响应、错误体、重试序列、请求记录 |

core 覆盖的行为：成功解析、数字/字符串错误码、只有 message 的错误体、429 重试、4xx 不重试、
网络错误、非法 JSON、兜底 `post`/`postRaw`、`ResponseHandler` 回调、运行时修改重试、错误码枚举解析。

---

## 常见问题

**Q：怎么并发调用？**
SDK 与 WxJava 一致，只提供同步 API。用 `CompletableFuture.supplyAsync` 或 `ExecutorService.submit` 包一层自己的线程池。

**Q：每次调用都会新建连接吗？**
不会，`OzonClientImpl` 内部持有连接池，应作为单例复用（Spring 中自动单例），用完 `close()`。

**Q：`getValue` 之类的判断还有吗？**
没有，已改为 WxJava 风格的受检异常，直接用 `try/catch`。

**Q：返回对象可能是 null 吗？**
可能是。部分接口成功响应为空（`Empty`），JSON 中显式为 `null` 的字段也会得到 `null`。

**Q：能只用 `ozon4j-model` 吗？**
可以，模型模块独立，不依赖 core。

**Q：怎么在自己的测试里模拟 Ozon 接口？**
引入 `ozon4j-test`（`test` scope），用 `OzonTestServer` + `OzonResponses`：

```java
try (OzonTestServer server = OzonTestServer.start()) {
    server.on("/v1/seller/info", 200, OzonResponses.sellerInfo());
    OzonClient client = server.client();
    assertEquals("ACME", client.sellerInfoApi().sellerInfo().getCompany().getName());
}
```

**Q：`swagger.json` 更新了怎么办？**
替换后执行 `./ozon4j-generator/generate.sh --clean`。

**Q：不想引入 Kotlin 怎么办？**
默认的 `JDK_HTTP` 实现不依赖 OkHttp，因此不会带进 `kotlin-stdlib`。

**Q：公司统一用 Apache HttpClient 怎么办？**
HC4 用 `APACHE_HTTP`（引 `httpclient` + `commons-logging`），HC5 用 `HTTP_COMPONENTS`（引 `httpclient5`）。
另外还支持 `JODD_HTTP` 与 `OK_HTTP`。

---

## 限制

- **未在真实 Ozon 环境验证**：测试基于 MockWebServer。首次接入请先用 `sellerInfoApi().sellerInfo()` 冒烟。
- **2 个 multipart 接口**不支持直接调用，需用兜底自行构造请求。
- **二进制响应**返回 Base64 字符串，而非 `byte[]` / `InputStream`。
- **无分页自动遍历**，列表接口需自行翻页。
- **无异步 API**（与 WxJava 一致）。
- **未发布**到 Maven 中央或私有仓库，需 `mvn install` 到本地。

---

## 贡献

欢迎提 Issue 和 Pull Request。提交前请确保：

```bash
# 编译 + 测试
mvn clean install
```

如果修改了生成器，记得重新生成并提交产物：

```bash
# 重新生成模型与接口文档
java -cp ... com.syt.ozon4j.generator.GeneratorMain \
     --input ozon4j-generator/src/main/resources/swagger.zh-CN.json \
     --output ozon4j-model/src/main/java \
     --models-only --doc-output docs/api
```

## License

[MIT](LICENSE) © 2026 粉墨白伶
