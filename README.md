# ozon4j

**Ozon Seller API 的非官方 Java SDK**，Spring Boot 开箱即用。

覆盖 Ozon 官方 OpenAPI 文档的全部 **497 个接口**，自动生成 **2422 个强类型模型**。
设计上对齐 [WxJava](https://github.com/binarywang/WxJava)：同步调用、受检异常、门面 + 子 Service 分层。

```java
@Service
@RequiredArgsConstructor
public class SellerService {
    private final OzonClient client;

    public String companyName() throws OzonErrorException {
        return client.sellerInfoApi().sellerInfo().getCompany().getName();
    }
}
```

---

## 快速开始

### 1. 加依赖

```xml
<dependency>
    <groupId>com.syt</groupId>
    <artifactId>ozon4j-spring-boot-starter</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

> 尚未发布到 Maven 仓库，需先 `mvn install` 到本地。

### 2. 配置凭据

```yaml
ozon:
  client-id: "你的 Client-Id"
  api-key: "你的 Api-Key"
```

凭据在 [Ozon 卖家后台](https://seller.ozon.ru) → 设置 → API 密钥 里创建。

### 3. 注入使用

```java
@Service
@RequiredArgsConstructor
public class PostingService {

    private final OzonClient client;

    /** 查询未处理的 FBS 发货单 */
    public List<V3FbsPosting> listUnfulfilled() throws OzonErrorException {
        var request = Postingv3GetFbsPostingUnfulfilledListRequest.builder()
                .filter(Postingv3GetFbsPostingUnfulfilledListRequestFilter.builder()
                        .cutoffFrom(OffsetDateTime.now(ZoneOffset.UTC).minusDays(7))
                        .build())
                .limit(100L)
                .build();

        return client.fbsApi().getFbsPostingUnfulfilledList(request).getResult().getPostings();
    }
}
```

**搞定。** 没有 `@Bean` 要写，没有 client 要手动构造。

---

## Spring Boot 配置项

| 配置 | 默认值 | 说明 |
| --- | --- | --- |
| `ozon.client-id` | — | **必填**，Client-Id |
| `ozon.api-key` | — | **必填**，Api-Key |
| `ozon.base-url` | `https://api-seller.ozon.ru` | 服务地址 |
| `ozon.enabled` | `true` | 设为 `false` 关闭自动配置 |
| `ozon.http-client` | `JDK_HTTP` | `JDK_HTTP` / `JODD_HTTP` / `APACHE_HTTP` / `OK_HTTP` / `HTTP_COMPONENTS` |
| `ozon.call-timeout` | `60s` | 单次请求超时 |
| `ozon.max-retries` | `0` | 429/5xx 自动重试次数 |
| `ozon.retry-base-millis` | `500` | 重试退避基数（毫秒） |

完整示例：

```yaml
ozon:
  client-id: "123456"
  api-key: "xxxx-xxxx-xxxx"
  http-client: OK_HTTP
  max-retries: 2
  retry-base-millis: 500
```

### 自定义 OzonClient

自动配置带 `@ConditionalOnMissingBean`，自己声明即可完全接管：

```java
@Configuration
public class OzonConfig {

    @Bean
    public OzonClient ozonClient(OzonProperties props) {
        return new OzonClientImpl(OzonClientConfig.builder()
                .clientId(props.getClientId())
                .apiKey(props.getApiKey())
                .httpClientKind(HttpClientKind.OK_HTTP)
                .okHttpClient(mySharedOkHttpClient)   // 复用企业连接池/代理
                .build());
    }
}
```

---

## 错误处理

所有方法抛受检异常 `OzonErrorException`（部分底层 IO 错误会以 `IOException` 抛出，
`AbstractOzonHttpClient` 已把绝大多数 IO 异常包装成 `OzonErrorException`）：

```java
try {
    client.productApiApi().importProducts(request);
} catch (OzonErrorException e) {
    int status = e.getHttpStatus();              // HTTP 状态码
    OzonErrorCode code = e.getError().getErrorCode();  // 语义化错误码

    if (code == OzonErrorCode.RESOURCE_EXHAUSTED) {
        // 触发限流，稍后重试
    } else if (e.getError().isTransportError()) {
        // 网络层错误，非业务错误
    }
}
```

`OzonErrorCode` 是 Ozon 使用的 gRPC 标准码（`code` 字段可能是数字 `3`，也可能是字符串 `"INVALID_ARGUMENT"`，SDK 两种都能识别）：

| 错误码 | code | 说明 | `isRetryable()` |
| --- | ---: | --- | :---: |
| `INVALID_ARGUMENT` | 3 | 参数错误 | ✗ |
| `NOT_FOUND` | 5 | 资源不存在 | ✗ |
| `PERMISSION_DENIED` | 7 | 无权限（Api-Key 没有该方法的权限） | ✗ |
| **`RESOURCE_EXHAUSTED`** | 8 | **限流** | **✓** |
| `FAILED_PRECONDITION` | 9 | 当前状态不满足操作条件 | ✗ |
| `ABORTED` | 10 | 并发冲突 | **✓** |
| `INTERNAL` | 13 | 服务端内部错误 | ✗ |
| **`UNAVAILABLE`** | 14 | 服务暂不可用 | **✓** |
| `UNAUTHENTICATED` | 16 | Client-Id 或 Api-Key 无效 | ✗ |
| **`DEADLINE_EXCEEDED`** | 4 | 请求超时 | **✓** |

```java
if (e.getError().getErrorCode().isRetryable()) {
    // 可安全重试
}
```

> HTTP 状态码用 `e.getHttpStatus()`；业务错误码用 `e.getError().getErrorCode()`。两者是独立的。

---

## 服务一览

57 个子 Service 通过 `OzonClient` 的访问器获取：

| 访问器 | 中文名 | 接口数 | 文档 |
| --- | --- | ---: | --- |
| `deliveryFBSApi()` | FBS 发货单 | 29 | [doc](docs/api/deliveryfbs.md) |
| `betaMethodApi()` | 其他方法 | 28 | [doc](docs/api/betamethod.md) |
| `fboSupplyRequestApi()` | FBO 供货申请 | 27 | [doc](docs/api/fbosupplyrequest.md) |
| `fbsApi()` | FBS / rFBS 订单处理 | 25 | [doc](docs/api/fbs.md) |
| `productAPIApi()` | 商品上传与更新 | 20 | [doc](docs/api/productapi.md) |
| `certificationAPIApi()` | 商品质量证书 | 19 | [doc](docs/api/certificationapi.md) |
| `sellerActionsApi()` | 卖家活动 | 18 | [doc](docs/api/selleractions.md) |
| `sellerInfoApi()` | 卖家信息 | 2 | [doc](docs/api/sellerinfo.md) |
| ... | 共 57 个 | 497 | [完整列表](docs/api/README.md) |

**完整接口文档在 [docs/api/](docs/api/README.md)**，每个接口都带可直接运行的 Java 调用代码、参数表、错误码。

---

## 常见用法

### 时间字段

Ozon 所有时间都是 **UTC**（`Z` 结尾）。模型字段是 `OffsetDateTime`：

```java
// 直接构造 UTC
OffsetDateTime t = OffsetDateTime.parse("2026-01-15T10:00:00Z");

// 从北京时间转换
OffsetDateTime t = OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8))
        .withOffsetSameInstant(ZoneOffset.UTC);   // -> 2026-01-15T10:00Z

// 转回本地时间展示
ZonedDateTime local = t.atZoneSameInstant(ZoneId.of("Asia/Shanghai"));
```

纯日期字段（如证书有效期）是 `LocalDate`。

### 列表分页

Ozon 的列表接口用 `limit` + `offset` 分页，SDK **不自动遍历**，需自行翻页：

```java
long offset = 0;
long pageSize = 1000;

while (true) {
    var response = client.fbsApi().getFbsPostingUnfulfilledList(
            Postingv3GetFbsPostingUnfulfilledListRequest.builder()
                    .filter(Postingv3GetFbsPostingUnfulfilledListRequestFilter.builder()
                            .cutoffFrom(OffsetDateTime.now(ZoneOffset.UTC).minusDays(30))
                            .build())
                    .limit(pageSize)
                    .offset(offset)
                    .build());

    var result = response.getResult();
    process(result.getPostings());

    offset += pageSize;
    if (offset >= result.getCount()) {
        break;
    }
}
```

> 部分接口用 `cursor` 分页（如 `/v4/posting/fbs/unfulfilled/list`），以各接口的请求字段为准，
> 详见 [接口文档](docs/api/README.md)。

### 重试

429/5xx 可自动重试，默认关闭：

```yaml
ozon:
  max-retries: 3              # 最多重试 3 次
  retry-base-millis: 1000     # 退避 1s, 2s, 4s
```

运行时调整：

```java
client.setMaxRetryTimes(3);
client.setRetrySleepMillis(1000);
```

### 回调处理响应

```java
client.fbsApi().getFbsPostingUnfulfilledList(request, response -> {
    response.getResult().getPostings().forEach(this::save);
    return null;
});
```

### 通用兜底

新接口还没生成时，可以直接调用：

```java
// 强类型
MyResponse r = client.post("/v1/some/new/api", request, MyResponse.class);

// 原始 JSON
String json = client.postRaw("/v1/some/new/api", request);
```

---

## HTTP 实现

| 值 | 依赖 | 说明 |
| --- | --- | --- |
| `JDK_HTTP`（默认） | 无 | JDK 17 自带，零第三方依赖 |
| `JODD_HTTP` | `org.jodd:jodd-http` | 轻量 |
| `APACHE_HTTP` | `org.apache.httpcomponents:httpclient` | Apache HC4 |
| `OK_HTTP` | `com.squareup.okhttp3:okhttp` | 生态最广 |
| `HTTP_COMPONENTS` | `org.apache.httpcomponents.client5:httpclient5` | Apache HC5 |

除 `JDK_HTTP` 外都需自行引入依赖（SDK 里是 `provided` 作用域）：

```xml
<dependency>
    <groupId>com.squareup.okhttp3</groupId>
    <artifactId>okhttp</artifactId>
    <version>4.12.0</version>
</dependency>
```

> 注意：OkHttp 会引入 `kotlin-stdlib`。不想引入 Kotlin 就用 `JDK_HTTP` 或 `JODD_HTTP`。

---

## 在测试中模拟 Ozon

引入 `ozon4j-test`（测试作用域），内置假服务器，**零第三方依赖**：

```xml
<dependency>
    <groupId>com.syt</groupId>
    <artifactId>ozon4j-test</artifactId>
    <version>0.0.1-SNAPSHOT</version>
    <scope>test</scope>
</dependency>
```

```java
@Test
void sellerInfoIsParsed() throws Exception {
    try (OzonTestServer server = OzonTestServer.start()) {
        server.on("/v1/seller/info", 200, OzonResponses.sellerInfo());

        OzonClient client = server.client();
        assertEquals("ACME", client.sellerInfoApi().sellerInfo().getCompany().getName());

        // 断言请求头
        assertEquals("test-client-id", server.lastRequest().header("Client-Id"));
    }
}
```

详见 [ozon4j-test/README.md](ozon4j-test/README.md)。

---

## 环境要求

| 项 | 版本 |
| --- | --- |
| JDK | **17+** |
| Spring Boot | 3.x（用 starter 时） |
| Maven | 3.6.3+ |

---

## 模块结构

```
ozon4j-parent
├── ozon4j-spring-boot-starter   Spring Boot 自动配置  ← 大多数场景只需要它
├── ozon4j-core                  门面 + 子 Service + 错误类型 + HTTP 抽象
├── ozon4j-model                 2422 个 POJO / 枚举，57 个包
├── ozon4j-test                  测试支持：假 Ozon 服务器（零依赖）
├── ozon4j-generator             OpenAPI → Java 代码生成器（工具，不发布）
└── tools/translate              俄文 → 中文翻译工具
```

依赖：`starter → core → model`；`test → core`。

不用 Spring Boot 也可以直接依赖 `ozon4j-core`：

```java
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("...").apiKey("...").build());
```

---

## 与 WxJava 的对应关系

| WxJava | ozon4j |
| --- | --- |
| `WxMpService`（门面） | `OzonClient` |
| `WxMpUserService` 等子 Service | `SellerInfoApi`、`FbsApi` 等 57 个 |
| `WxErrorException` / `WxError` | `OzonErrorException` / `OzonError` |
| `WxMpErrorMsgEnum` | `OzonErrorCode` |
| `RequestExecutor<T,E>` / `ResponseHandler<T>` | 同名同义 |
| `RequestHttp<H,P>` | 同名同义（5 种实现都实现了） |
| `HttpClientType`（4 种） | `HttpClientKind`（5 种，多一个 `JDK_HTTP`） |
| `setMaxRetryTimes` / `setRetrySleepMillis` | 同名方法 |
| 同步阻塞，无异步 API | 同 |

---

## 开发

### 构建

```bash
mvn clean install
```

### 重新生成代码

模型与 client 全部由 `swagger.json` 生成：

```bash
./ozon4j-generator/generate.sh --clean          # 模型 + client
./ozon4j-generator/generate.sh --models-only    # 只生成模型
./ozon4j-generator/generate.sh --dry-run        # 只看统计
```

### 生成接口文档

```bash
java -cp ... com.syt.ozon4j.generator.GeneratorMain \
     --input ozon4j-generator/src/main/resources/swagger.zh-CN.json \
     --output ozon4j-model/src/main/java \
     --models-only --doc-output docs/api
```

### 翻译俄文文档

Ozon 文档 99% 是俄文。仓库内置翻译工具（本地 NLLB 模型，无配额限制），
已把 4512 条描述译成中文并缓存在 `translations/zh-CN.json`：

```bash
# 增量翻译（已翻过的跳过）
java -cp ... com.syt.ozon4j.generator.translate.TranslateMain --engine local --model /tmp/nllb
```

详见 [tools/translate/README.md](tools/translate/README.md)。

---

## 限制

- **未在真实 Ozon 环境验证**：测试基于模拟服务器。首次接入请先调用 `sellerInfoApi().sellerInfo()` 冒烟。
- **2 个 multipart 接口**不支持直接调用，需用兜底自行构造请求。
- **二进制响应**返回 Base64 字符串，而非 `byte[]` / `InputStream`。
- **无分页自动遍历**，列表接口需自行翻页。
- **无异步 API**（与 WxJava 一致）。
- **未发布**到 Maven 中央或私有仓库，需 `mvn install` 到本地。
- 中文 Javadoc 由机器翻译，**关键描述（错误码、金额单位）建议对照官方文档**。

---

## 贡献

欢迎提 Issue 和 PR。修改生成器后请重新生成并提交产物：

```bash
mvn clean install
./ozon4j-generator/generate.sh --clean
```

## License

[MIT](LICENSE) © 2026 粉墨白伶
