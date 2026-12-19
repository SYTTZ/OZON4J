# Spring Boot 集成

## 依赖

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-spring-boot-starter</artifactId>
    <version>0.2.4</version>
</dependency>
```

## 配置项

配置分为两个平级子部分：`ozon.seller.*`（Seller API）与 `ozon.performance.*`（Performance API）。

### 公共设置

| 配置 | 默认值 | 说明 |
| --- | --- | --- |
| `ozon.enabled` | `true` | 设为 `false` 关闭自动配置 |
| `ozon.http-client` | `JDK_HTTP` | `JDK_HTTP` / `JODD_HTTP` / `OK_HTTP` / `APACHE_HTTP` |
| `ozon.call-timeout` | `60s` | 单次请求超时 |
| `ozon.rate-limit-per-second` | `0`（不限） | 每秒请求上限；实测 LOTMI 安全值约 20 |
| `ozon.rate-limit-algorithm` | `TOKEN_BUCKET` | `TOKEN_BUCKET` / `FIXED_WINDOW` / `SLIDING_WINDOW` / `LEAKY_BUCKET` / `CONCURRENCY` |
| `ozon.rate-limit-burst` | `1` | 令牌桶可突发放行的数量 |
| `ozon.max-retries` | `0` | 429/5xx 自动重试次数 |
| `ozon.retry-base-millis` | `500` | 重试退避基数（毫秒） |

### `ozon.seller.*`（Seller API）

| 配置 | 默认值 | 说明 |
| --- | --- | --- |
| `ozon.seller.client-id` | — | Client-Id（Seller） |
| `ozon.seller.api-key` | — | Api-Key（Seller） |
| `ozon.seller.environment` | — | `OZON`（默认）/ `LOTMI` / `SANDBOX` |
| `ozon.seller.base-url` | `https://api-seller.ozon.ru` | 服务地址（`environment` 优先） |

### `ozon.performance.*`（Performance API）

| 配置 | 默认值 | 说明 |
| --- | --- | --- |
| `ozon.performance.client-id` | — | Performance 的 client_id |
| `ozon.performance.client-secret` | — | Performance 的 client_secret |
| `ozon.performance.environment` | `OZON` | `OZON`（默认）/ `LOTMI` |
| `ozon.performance.base-url` | 按 environment | 服务地址 |
| `ozon.performance.http-timeout` | `30s` | 单请求超时 |
| `ozon.performance.token-refresh-margin` | `60s` | 令牌过期前提前刷新 |
| `ozon.performance.enabled` | `true` | 设为 `false` 不合并 Performance 凭据 |

```yaml
ozon:
  # 公共（可选）
  http-client: JDK_HTTP
  call-timeout: 30s
  max-retries: 2
  retry-base-millis: 500

  seller:                          # Seller API
    client-id: "123456"
    api-key: "xxxx-xxxx-xxxx"
    environment: LOTMI

  performance:                     # Performance API（营销/广告）
    client-id: "XYZ@advertising.performance.ozon.ru"
    client-secret: "..."
    environment: LOTMI
```

两个子部分可以只配其中一个，也可以同时配。缺凭据时启动会直接报错并提示，不会静默失败。

## 环境切换（含 LOTMI 中国跨境）

Ozon 有三套 API 端点，**接口契约完全一致**（同样的路径、`Client-Id` + `Api-Key` 认证头、
同样的 `{"code":N,...}` 错误体），所以切换环境只需换地址。

| 环境 | 地址 | 用途 |
| --- | --- | --- |
| `OZON`（默认） | `https://api-seller.ozon.ru` | Ozon 全球站 |
| **`LOTMI`** | `https://api-seller.lotmi.cn` | **Ozon 面向中国的跨境平台** |
| `SANDBOX` | `https://api-seller-sandbox.ozon.ru` | 全球站沙箱 |

### Spring Boot 配置

```yaml
ozon:
  environment: LOTMI                 # 一行切换到中国跨境
  client-id: "你的 LOTMI Client-Id"
  api-key: "你的 LOTMI Api-Key"
```

也可继续用 `base-url` 自定义地址：

```yaml
ozon:
  base-url: https://api-seller.lotmi.cn
```

### 代码方式

```java
OzonClientConfig config = OzonClientConfig.builder()
        .environment(OzonEnvironment.LOTMI)      // 等价于 .baseUrl("https://api-seller.lotmi.cn")
        .clientId("...")
        .apiKey("...")
        .build();
```

### 凭据通用

**同一组 Client-Id / Api-Key 在两个域名上都可用**（已实测：同一中国卖家账户
在两个环境返回相同的公司信息）。LOTMI 只是面向中国跨境卖家的入口域名，
背后是同一套账户体系。

## 注入使用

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

`OzonClient` 线程安全，可以注入到任意多个 bean 中复用。

## 自定义 OzonClient

自动配置带 `@ConditionalOnMissingBean`，自己声明即可完全接管：

```java
@Configuration
public class OzonConfig {

    @Bean
    public OzonClient ozonClient(OzonProperties props, OkHttpClient shared) {
        return new OzonClientImpl(OzonClientConfig.builder()
                .clientId(props.getClientId())
                .apiKey(props.getApiKey())
                .httpClientKind(HttpClientKind.OK_HTTP)
                .okHttpClient(shared)          // 复用企业连接池/代理/拦截器
                .build());
    }
}
```

## 不用 Spring Boot

直接依赖 `ozon4j-core`，手动构造：

```java
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("...")
        .apiKey("...")
        .httpClientKind(HttpClientKind.JDK_HTTP)
        .build());
```

用完关闭（释放连接池）：

```java
client.close();
```

## 在测试中替换

```java
@SpringBootTest
class SellerServiceTest {

    @TestConfiguration
    static class Config {
        @Bean
        OzonClient mockClient() {
            // 返回自定义配置的 client
        }
    }
}
```

更简单的做法是 `ozon.enabled=false` 后用 `@MockBean`，见 [HTTP 实现与测试](http-and-testing.md)。
