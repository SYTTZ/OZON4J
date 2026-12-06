# ozon4j-test

Ozon SDK 的**测试支持模块**：提供一个假的 Ozon 服务器，用于在自己的单元测试里模拟接口响应。

- **零第三方依赖**：基于 JDK 自带 `com.sun.net.httpserver.HttpServer`，不引入 OkHttp / MockWebServer（因此不会带进 `kotlin-stdlib`）
- 内置**真实 Ozon 响应样本**（成功 / 400 / 429 / 500 / 各种错误体形态）
- 支持预置多条响应，验证重试逻辑
- 记录收到的请求，便于断言请求头与请求体

## 引入

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-test</artifactId>
    <version>0.0.1-SNAPSHOT</version>
    <scope>test</scope>
</dependency>
```

## 基本用法

```java
import io.github.syttz.ozon4j.test.OzonTestServer;
import io.github.syttz.ozon4j.test.OzonResponses;

@Test
void sellerInfoIsParsed() throws Exception {
    try (OzonTestServer server = OzonTestServer.start()) {
        server.on("/v1/seller/info", 200, OzonResponses.sellerInfo());

        OzonClient client = server.client();
        V1SellerInfoResponse resp = client.sellerInfoApi().sellerInfo();

        assertEquals("ACME", resp.getCompany().getName());

        // 断言 SDK 实际发出了什么请求
        OzonTestServer.RecordedRequest req = server.lastRequest();
        assertEquals("POST", req.method());
        assertEquals("/v1/seller/info", req.path());
        assertEquals("test-client-id", req.header("Client-Id"));
        assertEquals("test-api-key", req.header("Api-Key"));
    }
}
```

## 固定端口

默认 `start()` 绑定 `127.0.0.1` 的**随机端口**，适合绝大多数测试（并行安全、不会和本机服务冲突）。
如果被测代码里写死了地址，用固定端口：

```java
try (OzonTestServer server = OzonTestServer.start(18080)) {
    assertEquals("http://127.0.0.1:18080", server.baseUrl());

    // 被测代码里配置的 baseUrl 写死为 http://127.0.0.1:18080
    server.on("/v1/seller/info", 200, OzonResponses.sellerInfo());
}
```

注意：

- 端口被占用时会抛 `IOException`，消息里包含具体端口和"已被占用"提示，不会静默失败
- 固定端口**不能并行**跑多个测试，`parallel` 模式下请用 `start()`
- 只绑定 `127.0.0.1`（回环地址），不会暴露到局域网
- 可用 `OzonTestServer.isPortAvailable(18080)` 先做检测

## 模拟错误

```java
// 400 + rpcStatus（数字 code）
server.on("/v1/product/import", 400, OzonResponses.invalidArgument("offer_id 不能为空"));

// 429 + 字符串 code（官方示例的真实形态）
server.on("/v1/posting/fbs/list", 429, OzonResponses.rateLimited());

// 只有 message 的错误体
server.on("/v1/report", 400, OzonResponses.messageOnly("report too large"));

OzonErrorException e = assertThrows(OzonErrorException.class,
        () -> client.productApiApi().importProducts(request));
assertEquals(OzonErrorCode.INVALID_ARGUMENT, e.getError().getErrorCode());
```

## 测试重试

同一路径预置多条响应，按顺序消费：

```java
server.on("/v1/posting/fbs/list",
        OzonStub.json(429, OzonResponses.rateLimitedNumeric()),
        OzonStub.ok("{\"result\":{\"postings\":[]}}"));

OzonClient client = server.client(OzonClientConfig.builder()
        .baseUrl(server.baseUrl()).clientId("c").apiKey("k")
        .maxRetries(1).retryBaseMillis(0).build());

Postingv4PostingFbsListResponse resp = client.fbsApi().postingFbsList(request);  // 第二次成功
assertEquals(2, server.requestCount("/v1/posting/fbs/list"));
```

## 切换 HTTP 实现

校验你的代码在三种实现下行为一致（排查 HC5 自动重试这类问题很有用）：

```java
@ParameterizedTest
@EnumSource(HttpClientKind.class)
void worksWithEveryHttpClient(HttpClientKind kind) throws Exception {
    try (OzonTestServer server = OzonTestServer.start()) {
        server.on("/v1/seller/info", 200, OzonResponses.sellerInfo());
        OzonClient client = server.client();
        assertEquals("ACME", client.sellerInfoApi().sellerInfo().getCompany().getName());
    }
}
```

## API 速查

### `OzonTestServer`

| 方法 | 说明 |
| --- | --- |
| `start()` | 启动，**端口由系统分配**（推荐，避免并行测试抢端口） |
| `start(int port)` | 启动并**固定端口**，适合被测代码写死了 `127.0.0.1:端口` 的场景 |
| `isPortAvailable(int port)` | 端口是否可用（提前检测） |
| `on(path, stub)` / `on(path, status, json)` / `on(path, stub...)` | 预置响应 |
| `client()` / `client(kind)` / `client(config)` | 创建指向本服务器的 `OzonClient` |
| `lastRequest()` / `getRequests()` / `requestCount(path)` | 断言请求 |
| `baseUrl()` / `port()` | 服务器地址 |
| `reset()` | 清空预置与记录 |
| `close()` | 停止（try-with-resources） |

未预置的路径返回 **404 + Ozon 风格错误体**，方便发现漏掉的桩。

### `OzonResponses`

| 方法 | 内容 |
| --- | --- |
| `sellerInfo()` | `/v1/seller/info` 成功响应 |
| `empty()` | `{}` |
| `invalidArgument(msg)` | `{"code":3,...}` |
| `notFound(what)` | `{"code":5,...}` |
| `rateLimited()` | 429 官方示例（`code` 为**字符串**） |
| `rateLimitedNumeric()` | `{"code":8,...}` |
| `messageOnly(msg)` | 只有 `message` |
| `internal(msg)` | `{"code":13,...}` |
| `withInlineDetails()` | 带 `@type` 内联详情 |
| `notJson()` | 合法状态码 + 非 JSON（测解析失败） |

### `OzonStub`

`OzonStub.ok(json)` / `json(status, json)` / `text(body)` / `text(status, body)`

## 说明

本模块**不替代**各模块自己的单元测试。它与 `ozon4j-core` 是单向依赖（`test → core`），
core 自身的测试仍使用 MockWebServer，以保证 core 的测试不依赖任何其他模块。
