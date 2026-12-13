# ozon4j-spring-boot-starter

Ozon Seller API 的 Spring Boot 自动配置，基于 `ozon4j-core`。

## 引入

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-spring-boot-starter</artifactId>
    <version>0.2.1</version>
</dependency>
```

## 配置

```yaml
ozon:
  client-id: "123456"          # 必填，请求头 Client-Id
  api-key: "xxxxxxxx-xxxx"     # 必填，请求头 Api-Key

  # 环境二选一：environment 更直观，base-url 更灵活
  environment: LOTMI                     # PRODUCTION | LOTMI | SANDBOX
  base-url: https://api-seller.ozon.ru   # 默认值；设置 environment 时以它为准

  # 以下均可选
  call-timeout: 60s                      # 单次调用超时
  max-retries: 0                         # 429/5xx/网络错误重试次数，0 = 不重试
  retry-base-millis: 500                 # 指数退避基数
  http-client: JDK_HTTP                  # 见下方「HTTP 实现切换」
  enabled: true                          # false = 不自动装配 OzonClient
```

### 环境切换

| `ozon.environment` | 地址 | 用途 |
| --- | --- | --- |
| `PRODUCTION` | `https://api-seller.ozon.ru` | Ozon 全球站（默认） |
| `LOTMI` | `https://api-seller.lotmi.cn` | **Ozon 面向中国的跨境平台** |
| `SANDBOX` | `https://api-seller-sandbox.ozon.ru` | 测试用沙箱 |

接口契约三家完全一致，**凭据也通用**（LOTMI 与全球站是同一账户体系）。
换环境只需改这一行。

## 使用

```java
@Service
public class SellerService {

    private final OzonClient client;

    public SellerService(OzonClient client) {
        this.client = client;
    }

    public V1SellerInfoResponse info() throws OzonErrorException, IOException {
        return client.sellerInfoApi().sellerInfo();
    }
}
```

方法是**同步**的，失败抛受检异常 `OzonErrorException`（与 WxJava 一致），
通过 `e.getError()` 拿到 `httpStatus` / `code` / `message` / `details`；
网络层问题抛 `IOException`，因此两个都要声明。

## HTTP 实现切换

| 值 | 依赖 | 说明 |
| --- | --- | --- |
| `JDK_HTTP`（默认） | 无，JDK 17 自带 | 零第三方依赖，不引入 kotlin-stdlib |
| `JODD_HTTP` | 需自行引入 `org.jodd:jodd-http` | 轻量，API 简洁 |
| `OK_HTTP` | 需自行引入 `com.squareup.okhttp3:okhttp` | 复用企业已有的代理 / 拦截器 / 连接池 |
| `HTTP_COMPONENTS` | 需自行引入 `org.apache.httpcomponents.client5:httpclient5` | Apache HC5，适合已有 Apache 生态的项目 |

除 `JDK_HTTP` 外的实现都通过**反射加载**：未选择它时不会触发类加载，
所以不引入对应依赖也能正常使用。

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
