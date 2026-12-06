# Spring Boot 集成

## 依赖

```xml
<dependency>
    <groupId>com.syt</groupId>
    <artifactId>ozon4j-spring-boot-starter</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

## 配置项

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

```yaml
ozon:
  client-id: "123456"
  api-key: "xxxx-xxxx-xxxx"
  http-client: OK_HTTP
  call-timeout: 30s
  max-retries: 2
  retry-base-millis: 500
```

缺少 `client-id` 或 `api-key` 时启动会直接报错并提示，不会静默失败。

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
            // 返回一个指向 OzonTestServer 的 client
        }
    }
}
```

更简单的做法是 `ozon.enabled=false` 后用 `@MockBean`，见 [HTTP 实现与测试](http-and-testing.md)。
