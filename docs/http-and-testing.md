# HTTP 实现与测试支持

## HTTP 实现

| 值 | 类 | 依赖 | 说明 |
| --- | --- | --- | --- |
| `JDK_HTTP`（默认） | `JdkOzonHttpClient` | 无 | JDK 17 自带，**零第三方依赖** |
| `JODD_HTTP` | `JoddOzonHttpClient` | `org.jodd:jodd-http` | 轻量 |
| `OK_HTTP` | `OkHttpOzonHttpClient` | `com.squareup.okhttp3:okhttp` | 生态最广 |
| `APACHE_HTTP` | `ApacheHttpClient5OzonHttpClient` | `org.apache.httpcomponents.client5:httpclient5` | Apache HC5 |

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

HC4 与 HC5 之间不是平滑升级，包名和 API 都变了，同时维护两套成本很高。
本项目面向 JDK 17+，没有历史包袱，因此只保留 HC5。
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
    System.out.println(client.seller().sellerInfoApi().sellerInfo().getCompany().getName());
}
```

凭据放在 `ozon4j-test/sandbox.properties`（已 `.gitignore`），或环境变量
`OZON_SANDBOX_CLIENT_ID` / `OZON_SANDBOX_CLIENT_SECRET`。

完整说明（OAuth 流程、加载顺序、307 反爬限制）见
**[ozon4j-test/README.md](../ozon4j-test/README.md#连真实-ozon-沙箱)**。

## 在测试中验证真实接口

`ozon4j-test` 不含假服务器，直接连真实环境验证业务链路：

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-test</artifactId>
    <version>0.2.4</version>
    <scope>test</scope>
</dependency>
```

按业务域划分的测试类覆盖卖家、类目、商品、仓库、订单、财务：

```java
class MyCategoryTest extends RealApiTestBase {

    @Test
    void categoryTree() throws Exception {
        var tree = client.seller().categoryAPIApi().getTree(
                V1GetTreeRequest.builder().build());
        assertFalse(tree.getResult().isEmpty());
    }
}
```

凭据放在 `ozon4j-test/sandbox.properties`，未配置时整类跳过。
详见 [ozon4j-test/README.md](../ozon4j-test/README.md#业务域测试)。

> `ozon4j-core` 自己的单元测试用 MockWebServer——那是第三方库的 HTTP 桩，
> 与本模块无关，保证 core 测试零网络。

