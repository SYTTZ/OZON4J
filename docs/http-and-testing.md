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

`ozon4j-test` 提供 `OzonSandbox`，用于验证「SDK 与真实 Ozon 是否兼容」：

```java
try (OzonSandbox sandbox = OzonSandbox.open()) {     // 自动读 ozon4j-test/sandbox.properties
    OzonClient client = sandbox.client();
    System.out.println(client.sellerInfoApi().sellerInfo().getCompany().getName());
}
```

凭据放在 `ozon4j-test/sandbox.properties`（已 `.gitignore`），或环境变量
`OZON_SANDBOX_CLIENT_ID` / `OZON_SANDBOX_CLIENT_SECRET`。

完整说明（OAuth 流程、加载顺序、307 反爬限制）见
**[ozon4j-test/README.md](../ozon4j-test/README.md#连真实-ozon-沙箱)**。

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
