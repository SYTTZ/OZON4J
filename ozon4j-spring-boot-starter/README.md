# ozon4j-spring-boot-starter

Ozon Seller API 的 Spring Boot 自动配置，基于 `ozon4j-core`。

## 引入

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-spring-boot-starter</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

## 配置

```yaml
ozon:
  client-id: "123456"          # 必填，请求头 Client-Id
  api-key: "xxxxxxxx-xxxx"     # 必填，请求头 Api-Key

  # 以下均可选
  base-url: https://api-seller.ozon.ru   # 默认值
  call-timeout: 60s                      # 单次调用超时
  max-retries: 0                         # 429/5xx/网络错误重试次数，0 = 不重试
  retry-base-millis: 500                 # 指数退避基数
  http-client: JDK_HTTP                  # JDK_HTTP（默认）| OK_HTTP
  enabled: true                          # false = 不自动装配 OzonClient
```

## 使用

```java
@Service
public class SellerService {

    private final OzonClient client;

    public SellerService(OzonClient client) {
        this.client = client;
    }

    public V1SellerInfoResponse info() throws OzonErrorException {
        return client.sellerInfoApi().sellerInfo();
    }
}
```

方法是**同步**的，失败抛受检异常 `OzonErrorException`（与 WxJava 一致），
通过 `e.getError()` 拿到 `httpStatus` / `code` / `message` / `details`。

## HTTP 实现切换

| 值 | 依赖 | 说明 |
| --- | --- | --- |
| `JDK_HTTP`（默认） | 无，JDK 17 自带 | 零第三方依赖，不引入 kotlin-stdlib |
| `OK_HTTP` | 需自行引入 `com.squareup.okhttp3:okhttp` | 复用企业已有的代理 / 拦截器 / 连接池 |

OkHttp 是通过反射加载的：未选择 `OK_HTTP` 时不会触发类加载，因此不引入 okhttp 也能正常使用。

## 覆盖默认行为

自动配置全部使用 `@ConditionalOnMissingBean`，自己声明同类型 bean 即可接管：

```java
@Bean
OzonClient ozonClient(OzonProperties props) {
    // 自定义 HttpClient / 代理 / 拦截器
    return new OzonClientImpl(OzonClientConfig.builder()
            .clientId(props.getClientId())
            .apiKey(props.getApiKey())
            .build());
}
```
