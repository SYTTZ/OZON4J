# ozon4j-core

Ozon Seller API 的客户端核心：门面 + 58 个子 Service + 4 种 HTTP 实现。

`OzonClient` 的 58 个 Service 类与 497 个方法是**由 `ozon4j-generator` 从 swagger 生成**的
（见 `api/` 目录），本模块手写的是传输、错误、配置与重试这一层。

## 引入

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-core</artifactId>
    <version>0.2.4</version>
</dependency>
```

若用 Spring Boot，建议直接引入 `ozon4j-spring-boot-starter`，省去手动装配。

## 快速开始

```java
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("123456")          // 请求头 Client-Id
        .apiKey("xxxxxxxx-xxxx-...")  // 请求头 Api-Key
        .build());

try {
    var info = client.sellerInfoApi().sellerInfo();
    System.out.println(info.getCompany().getName());
} catch (OzonErrorException e) {
    log.warn("{} {} {}", e.getHttpStatus(), e.getCode(), e.getError().getMessage());
} finally {
    client.close();
}
```

方法都是**同步**的，失败抛受检异常：

| 异常 | 场景 |
| --- | --- |
| `OzonErrorException` | 服务端返回错误：`getHttpStatus()` / `getCode()` / `getError()` |
| `IOException` | 网络层问题（连接失败、超时、TLS） |

## 环境切换

| 枚举 | 地址 | 用途 |
| --- | --- | --- |
| `OzonEnvironment.OZON`（默认） | `api-seller.ozon.ru` | Ozon 全球站 |
| `OzonEnvironment.LOTMI` | `api-seller.lotmi.cn` | **Ozon 面向中国的跨境平台** |
| `OzonEnvironment.SANDBOX` | `api-seller-sandbox.ozon.ru` | 测试沙箱 |

```java
OzonClientConfig.builder()
        .environment(OzonEnvironment.LOTMI)
        .clientId("...").apiKey("...")
        .build();
```

三套环境**接口契约完全一致**，LOTMI 与全球站的**凭据也通用**（同一账户体系）。

## HTTP 实现

命名统一为「库名 + `_HTTP`」：

| `HttpClientKind` | 依赖 | 说明 |
| --- | --- | --- |
| `JDK_HTTP`（默认） | 无 | `java.net.http`，零第三方依赖 |
| `JODD_HTTP` | `org.jodd:jodd-http` | 轻量 |
| `OK_HTTP` | `com.squareup.okhttp3:okhttp` | 生态成熟，可复用拦截器/连接池 |
| `APACHE_HTTP` | `org.apache.httpcomponents.client5:httpclient5` | Apache HC5 |

除 `JDK_HTTP` 外均为 `optional` 依赖，通过**反射加载**：不引入就不会触发类加载。

```java
OzonClientConfig.builder()
        .httpClientKind(HttpClientKind.OK_HTTP)   // 需自行引入 okhttp
        ...
```

## 直接使用 `OzonHttpClient`

不需要门面时，可以只用底层传输层：

```java
try (OzonHttpClient http = OzonHttpClients.create(config)) {
    String json = http.postRaw("/v1/seller/info", Map.of());   // 返回原始 JSON 文本
}
```

具体实现类（如 `JdkOzonHttpClient`）还提供强类型的 `post(path, body, ResponseType.class)`。
这一层与具体 HTTP 库无关，底层响应用 `OzonHttpResponse(int status, byte[] body)` 保留原始字节。

## 二进制与 multipart

- **二进制响应**：PDF/PNG 等直接返回 `byte[]`，不做 Base64（避免非 UTF-8 字节损坏）
- **multipart 上传**：用 `MultipartBody` 组装

```java
MultipartBody form = MultipartBody.builder()
        .text("name", "产品合格证")
        .file("files", "cert.pdf", pdfBytes)     // Content-Type 按扩展名推断
        .build();

client.certificationAPIApi().productCertificateCreate(form);
```

## 错误处理

```java
try {
    client.productAPIApi().getProductList(request);
} catch (OzonErrorException e) {
    if (e.getCode() == 8) {                     // RESOURCE_EXHAUSTED
        // 限流
    }
    var err = e.getError();                     // httpStatus / code / codeName / message / details
}
```

`OzonErrorCode` 提供 `isRetryable()` 判断是否值得重试。

## 限流

Ozon 有限流（429），实测 LOTMI 安全速率约 **20 req/s**。五种算法可选：

```java
OzonClientConfig.builder()
        .rateLimit(RateLimit.tokens(20))               // 令牌桶（推荐）
        .build();

// 或指定算法
.rateLimit(RateLimit.of(RateLimitAlgorithm.SLIDING_WINDOW, 20))
// 或限制突发
.rateLimit(RateLimit.tokens(20, 60))
```

| 算法 | 说明 |
| --- | --- |
| `TOKEN_BUCKET` | 允许突发，平均受限（推荐） |
| `FIXED_WINDOW` | 固定时间片计数 |
| `SLIDING_WINDOW` | 精确滑动窗口 |
| `LEAKY_BUCKET` | 匀速流出 |
| `CONCURRENCY` | 限制并发数 |

不设置则不限流。

## 重试

```java
OzonClientConfig.builder()
        .maxRetries(2)              // 默认 0（不重试）
        .retryBaseMillis(500)       // 指数退避基数
        ...
```

只对 429 / 5xx / 网络错误生效。

> 实测 LOTMI 的安全速率约 **20 req/s**，超过会有大量 429。生产环境建议开启 `maxRetries`。

## OAuth 鉴权

沙箱与私密应用走 OAuth2，可用令牌替代 Client-Id/Api-Key：

```java
OzonClientConfig.builder()
        .baseUrl("https://api-seller-sandbox.ozon.ru")
        .accessToken(token)         // 非空时发 Authorization: Bearer
        .build();
```

## 兜底调用

Ozon 新增但还没生成方法的接口：

```java
String json = client.postRaw("/v1/brand/new-endpoint", Map.of("q", "x"));
```

## 依赖

- Java 17+
- Jackson 2.17（`jackson-databind`、`jackson-datatype-jsr310`）
- SLF4J 2.0（可选实现）
- Lombok 仅编译期（`provided`，使用者无需引入）

## 测试

```bash
mvn -pl ozon4j-core test
```

59 个测试：4 种 HTTP 实现 × 12 个场景的参数化用例（错误解析、重试、multipart、
二进制、超时），以及错误码映射、配置校验。

## 相关

- [ozon4j-model](../ozon4j-model/) —— 2422 个生成的 POJO
- [ozon4j-generator](../ozon4j-generator/) —— 生成上述 client 与模型
- [ozon4j-test](../ozon4j-test/) —— 真实环境测试与全接口扫描
- [接口文档](../docs/api/) —— 497 个接口的中文说明
