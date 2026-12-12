# HTTP 实现与测试支持

## HTTP 实现

| 值 | 类 | 依赖 | 说明 |
| --- | --- | --- | --- |
| `JDK_HTTP`（默认） | `JdkOzonHttpClient` | 无 | JDK 17 自带，**零第三方依赖** |
| `JODD_HTTP` | `JoddOzonHttpClient` | `org.jodd:jodd-http` | 轻量 |
| `OK_HTTP` | `OkHttpOzonHttpClient` | `com.squareup.okhttp3:okhttp` | 生态最广 |
| `HTTP_COMPONENTS` | `ApacheHttpClient5OzonHttpClient` | `org.apache.httpcomponents.client5:httpclient5` | Apache HC5 |

除 `JDK_HTTP` 外都需自行引入依赖（SDK 里声明为 `provided`）：

```xml
<!-- OkHttp -->
<dependency>
    <groupId>com.squareup.okhttp3</groupId>
    <artifactId>okhttp</artifactId>
    <version>4.12.0</version>
</dependency>

<!-- Apache HC5 -->
<dependency>
    <groupId>org.apache.httpcomponents.client5</groupId>
    <artifactId>httpclient5</artifactId>
    <version>5.3.1</version>
</dependency>
```

> OkHttp 会间接引入 `kotlin-stdlib`。不想引入 Kotlin 就用 `JDK_HTTP` 或 `JODD_HTTP`。

### 为什么没有 Apache HC4

WxJava 同时提供 `APACHE_HTTP`（HC4）和 `HTTP_COMPONENTS`（HC5），是因为它需要照顾
2016 年以来的存量用户 —— HC4 到 HC5 不是平滑升级，包名和 API 都变了。

ozon4j 是新项目（JDK 17+），没有存量包袱，因此只保留 HC5。
如果确实需要 HC4，可以用 `JDK_HTTP` 或自行实现 `AbstractOzonHttpClient`。

未引入对应依赖却选了该实现，会得到明确报错（提示应添加哪个 artifact）。

### 取出底层客户端

每种实现都实现 `RequestHttp<H, P>`，可以取出底层客户端做额外配置：

```java
OkHttpOzonHttpClient c = ...;
OkHttpClient raw = c.getRequestHttpClient();
HttpClientKind type = c.getRequestType();
```

---

## 连真实 Ozon 沙箱（可选）

`OzonTestServer` 是进程内的假服务器。如果要验证「SDK 与真实 Ozon 是否兼容」，
可以用 `ozon4j-test` 提供的 `OzonSandbox` 连官方沙箱。

### 准备凭据（任选一种）

**方式一：项目根目录 `sandbox.properties`**（推荐，已加入 .gitignore）

```properties
client.id=你的 Client ID
client.secret=你的 Client Secret
```

**方式二：环境变量**（CI 用）

```bash
export OZON_SANDBOX_CLIENT_ID=...
export OZON_SANDBOX_CLIENT_SECRET=...
```

**方式三：代码里直接给**

```java
OzonSandbox sandbox = OzonSandbox.withCredentials("你的 Client ID", "你的 Client Secret");
```

### 用法

```java
try (OzonSandbox sandbox = OzonSandbox.open()) {     // 自动读 sandbox.properties 或环境变量
    OzonClient client = sandbox.client();
    var info = client.sellerInfoApi().sellerInfo();
    System.out.println(info.getCompany().getName());
}
```

### 关于 OAuth 令牌

SDK 支持两种鉴权方式，`accessToken` 优先：

```java
// 常规：Client-Id + Api-Key
OzonClientConfig.builder().clientId("...").apiKey("...").build();

// OAuth：Bearer 令牌（沙箱 / 私密应用）
OzonClientConfig.builder()
        .baseUrl("https://api-seller-sandbox.ozon.ru")
        .accessToken("从 /oauth/token 拿到的令牌")
        .build();
```

### 已知限制

| 项 | 说明 |
| --- | --- |
| **人机校验** | 沙箱前置 `__rr` 反爬，非浏览器客户端可能收到 307 而非 API 响应 |
| 网络依赖 | 需要能访问 `api-seller-sandbox.ozon.ru` |
| 数据不稳定 | 沙箱数据会变，不适合做确定性断言 |

遇到 307 时 `OzonSandbox` 会抛出带说明的 `IllegalStateException`，不会静默失败。

因此它是**可选的集成测试**：`OzonSandboxIT` 只在设置了 `OZON_SANDBOX_CLIENT_ID`
环境变量时才运行，否则自动跳过，不影响常规构建。

```bash
mvn test -Dtest=OzonSandboxIT     # 只跑沙箱集成测试（类名 IT 结尾，常规 mvn test 不含）
```

无凭据时整类跳过，不影响 `mvn test`。

## 在测试中模拟 Ozon

引入 `ozon4j-test`（测试作用域），内置假 Ozon 服务器，**零第三方依赖**（基于 JDK `HttpServer`，不引入 Kotlin）：

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-test</artifactId>
    <version>0.2.1</version>
    <scope>test</scope>
</dependency>
```

### 基本用法

```java
@Test
void sellerInfoIsParsed() throws Exception {
    try (OzonTestServer server = OzonTestServer.start()) {
        server.on("/v1/seller/info", 200, OzonResponses.sellerInfo());

        OzonClient client = server.client();
        assertEquals("ACME", client.sellerInfoApi().sellerInfo().getCompany().getName());

        // 断言发出的请求
        assertEquals("POST", server.lastRequest().method());
        assertEquals("test-client-id", server.lastRequest().header("Client-Id"));
    }
}
```

### 模拟错误

```java
server.on("/v1/product/import", 400, OzonResponses.invalidArgument("offer_id 不能为空"));
server.on("/v1/posting/fbs/list", 429, OzonResponses.rateLimited());
server.on("/v1/report", 400, OzonResponses.messageOnly("report too large"));

OzonErrorException e = assertThrows(OzonErrorException.class,
        () -> client.productApiApi().importProducts(request));
assertEquals(OzonErrorCode.INVALID_ARGUMENT, e.getError().getErrorCode());
```

### 测试重试

同一路径预置多条响应，按顺序消费：

```java
server.on("/v1/x",
        OzonStub.json(429, OzonResponses.rateLimitedNumeric()),
        OzonStub.ok("{\"result\":{}}"));

// 第一次 429 失败，第二次成功
assertEquals(2, server.requestCount("/v1/x"));
```

### 固定端口

被测代码里写死了地址时：

```java
try (OzonTestServer server = OzonTestServer.start(18080)) {
    assertEquals("http://127.0.0.1:18080", server.baseUrl());
}
```

固定端口不能并行跑测试；默认的 `start()` 用随机端口，并行安全。

### 验证所有 HTTP 实现

```java
@ParameterizedTest
@EnumSource(HttpClientKind.class)
void worksWithEveryHttpClient(HttpClientKind kind) throws Exception {
    try (OzonTestServer server = OzonTestServer.start()) {
        server.on("/v1/seller/info", 200, OzonResponses.sellerInfo());
        assertEquals("ACME", server.client(kind).sellerInfoApi().sellerInfo()
                .getCompany().getName());
    }
}
```

### API 速查

| `OzonTestServer` | 说明 |
| --- | --- |
| `start()` / `start(int port)` | 启动（随机端口 / 固定端口） |
| `on(path, stub)` / `on(path, status, json)` / `on(path, stub...)` | 预置响应 |
| `client()` / `client(kind)` / `client(config)` | 创建指向本服务器的 client |
| `lastRequest()` / `getRequests()` / `requestCount(path)` | 断言请求 |
| `baseUrl()` / `port()` / `reset()` | 地址 / 端口 / 清空 |

未预置的路径返回 404 + Ozon 风格错误体，便于发现漏掉的桩。

详见 [ozon4j-test/README.md](../ozon4j-test/README.md)。
