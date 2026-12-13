# ozon4j-test

Ozon SDK 的**测试支持模块**，提供两个互补的能力：

| 能力 | 类 | 用途 |
| --- | --- | --- |
| **假 Ozon 服务器** | `OzonTestServer` | 单元测试：确定性强、零网络、可断言请求 |
| **真实环境连接** | `OzonSandbox` | 集成测试：读取凭据，连沙箱/生产/LOTMI |
| **全接口扫描** | `OzonApiSweeper` | 黑盒探测：反射调用全部 497 个方法并归类结果 |

`OzonTestServer` 的特点：

- **零第三方依赖**：基于 JDK 自带 `com.sun.net.httpserver.HttpServer`，不引入 OkHttp / MockWebServer（因此不会带进 `kotlin-stdlib`）
- 内置**真实 Ozon 响应样本**（成功 / 400 / 429 / 500 / 各种错误体形态）
- 支持预置多条响应，验证重试逻辑
- 记录收到的请求，便于断言请求头与请求体

## 引入

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-test</artifactId>
    <version>0.2.1</version>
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

## 连真实 Ozon 沙箱

`OzonTestServer` 是假的。如果要验证「SDK 与真实 Ozon 是否兼容」，用 `OzonSandbox` 连官方沙箱。

### ⚠️ 凭据安全

**不要把 Client ID / Secret 写进代码或提交到仓库。** 泄露后请立刻到
[Ozon 卖家后台](https://seller.ozon.ru) 重置。

### 配置凭据

在**本模块目录**创建 `sandbox.properties`（即 `ozon4j-test/sandbox.properties`）：

```properties
client.id=your-client-id
client.secret=your-client-secret
# 可选，默认就是官方沙箱
# base.url=https://api-seller-sandbox.ozon.ru
```

该文件已被 `.gitignore` 忽略（规则 `**/sandbox.properties`），不会进入版本库。

> 也支持环境变量 `OZON_SANDBOX_CLIENT_ID` / `OZON_SANDBOX_CLIENT_SECRET`（CI 用），
> 但本地开发优先用上面这个文件。

### 用法

```java
import io.github.syttz.ozon4j.test.OzonSandbox;

try (OzonSandbox sandbox = OzonSandbox.open()) {   // 自动读取 sandbox.properties
    OzonClient client = sandbox.client();
    var info = client.sellerInfoApi().sellerInfo();
    System.out.println(info.getCompany().getName());
}
```

指定 HTTP 实现：

```java
try (OzonSandbox sandbox = OzonSandbox.open(HttpClientKind.OK_HTTP)) {
    ...
}
```

### 凭据加载顺序

1. `sandbox.properties`（依次找：当前目录 → `ozon4j-test/` → 上一级）
2. 环境变量 `OZON_SANDBOX_CLIENT_ID` + `OZON_SANDBOX_CLIENT_SECRET`

都没有时 `open()` 会抛出带指引的异常。

### OAuth 换取令牌

沙箱走 OAuth2 client_credentials，`OzonSandbox` 内部会调用：

```
POST https://api-seller-sandbox.ozon.ru/oauth/token
Content-Type: application/x-www-form-urlencoded

grant_type=client_credentials&client_id=...&client_secret=...
```

拿到 `access_token` 后用 `Authorization: Bearer <token>` 访问 API。
SDK 侧通过 `OzonClientConfig.accessToken(...)` 支持这种鉴权。

### 集成测试

`OzonSandboxIT` 是本模块的集成测试：

```bash
mvn test -Dtest=OzonSandboxIT
```

- 类名以 `IT` 结尾，`mvn test` 默认**不会**执行
- 未配置凭据时整类跳过
- 覆盖：凭据加载、OAuth 令牌获取、`sellerInfo` 端到端、错误令牌、4 种 HTTP 实现

### 已知限制

| 项 | 说明 |
| --- | --- |
| **人机校验** | 沙箱前置 `__rr` 反爬，非浏览器客户端可能收到 **307** 而非 API 响应 |
| 网络依赖 | 需要能访问 `api-seller-sandbox.ozon.ru` |
| 数据不稳定 | 沙箱数据会变，不适合做确定性断言 |

遇到 307 时 `OzonSandbox` 会抛 `IllegalStateException` 并说明原因，不会静默失败。
这种情况下请换网络环境重试，或改用 `OzonTestServer` 做单元测试。

## 全接口扫描

`OzonApiSweeper` 反射遍历 `OzonClient` 的 58 个服务、497 个方法，逐个真实调用一次，
并按结果归类。适合在不写几百个测试的前提下，一次性摸清 SDK 与服务端的兼容情况。

### 用法

```java
var creds = OzonSandbox.loadCredentials().orElseThrow();

SweepResult result = OzonApiSweeper.of(OzonApiSweeper.builder()
        .credentials(creds.clientId(), creds.clientSecret())
        .baseUrl("https://api-seller.lotmi.cn")
        .ratePerSecond(20)                       // 实测安全上限
        .listener((done, total, label, category) -> { })   // 可选进度回调
        .build())
        .sweep();

System.out.println(result.summary());
result.byCategory("GONE_404").forEach(System.out::println);   // 已下线的接口
```

### 结果分类

| 分类 | 含义 |
| --- | --- |
| `OK` | 2xx 且响应被正确反序列化 |
| `PARAM_400` | 参数校验失败。**请求已正确到达服务端**，只是缺业务数据（如不存在的 SupplyId） |
| `GONE_404` | 服务端已下线（HTTP 层 `404 page not found`） |
| `NOTFOUND_404` | 资源不存在（gRPC 层 not found，接口本身还在） |
| `AUTH_403` | 该账户无此接口权限 |
| `RATE_429` | 限流；默认退避 2 秒重试一次 |

### 限速

**默认 20 req/s**，这是实测的安全上限：

| 并发 | 总量 | 结果 |
| --- | --- | --- |
| 10 | 100 | 全部 200 |
| 20 | 100 | 全部 200 |
| 40 | 200 | 133 个 200 + 67 个 429 |

### 安全提醒

扫描会**真实调用所有接口，包括写操作**。请只用测试店铺。
若店铺没有商品/订单/供应链数据，大量接口会返回 `PARAM_400`——
这属于测试数据不足，不是 SDK 缺陷。

### 实测结论（497 个方法）

```
OK              50   真实返回并解析
PARAM_400      390   缺业务数据（空店铺）
GONE_404        25   官方已下线，生成器已加 @deprecated
AUTH_403        23   该账户无权限
RATE_429         5   接口级独立配额
NOTFOUND_404     2
HTTP_500         1
```

## 说明

本模块**不替代**各模块自己的单元测试。它与 `ozon4j-core` 是单向依赖（`test → core`），
core 自身的测试仍使用 MockWebServer，以保证 core 的测试不依赖任何其他模块。
