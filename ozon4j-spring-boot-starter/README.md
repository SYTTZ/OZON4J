# ozon4j-spring-boot-starter

Ozon Seller API 的 Spring Boot 自动配置，基于 `ozon4j-core`。

## 引入

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-spring-boot-starter</artifactId>
    <version>0.2.4</version>
</dependency>
```

## 配置

配置统一分为两个平级子部分：`ozon.seller.*` 与 `ozon.performance.*`。

```yaml
ozon:
  # 公共设置（可选）
  call-timeout: 60s
  max-retries: 0
  retry-base-millis: 500
  http-client: JDK_HTTP
  rate-limit-per-second: 0        # 0 = 不限流

  seller:                          # Seller API 子部分
    client-id: "123456"            # 必填，请求头 Client-Id
    api-key: "xxxxxxxx-xxxx"       # 必填，请求头 Api-Key
    environment: LOTMI             # OZON | LOTMI | SANDBOX
    base-url: https://api-seller.ozon.ru

  performance:                     # Performance API 子部分
    client-id: "XYZ@advertising.performance.ozon.ru"   # 必填
    client-secret: "..."                               # 必填
    environment: OZON              # OZON | LOTMI
    http-timeout: 30s
    token-refresh-margin: 60s
```

两个子部分可以只配一个，也可以同时配（同一个 `OzonClient` 上通过 `client.seller()` / `client.performance()` 访问）。

### 环境切换

| `ozon.environment` | 地址 | 用途 |
| --- | --- | --- |
| `OZON`（默认） | `https://api-seller.ozon.ru` | Ozon 全球站 |
| `LOTMI` | `https://api-seller.lotmi.cn` | **Ozon 面向中国的跨境平台** |
| `SANDBOX` | `https://api-seller-sandbox.ozon.ru` | 测试用沙箱 |

接口契约三家完全一致，**凭据也通用**（LOTMI 与全球站是同一账户体系）。
换环境只需改这一行。

## Performance API（营销/广告）

Performance 已**合并到同一个 `OzonClient`** 下，通过子类型 `client.performance()` 访问。
配置前缀仍是 **`ozon.performance`**：

```yaml
ozon:
  client-id: "seller-client-id"     # Seller
  api-key: "seller-api-key"
  performance:
    client-id: "XYZ@advertising.performance.ozon.ru"   # 必填
    client-secret: "..."                               # 必填
    environment: OZON        # OZON（默认）| LOTMI
    http-timeout: 30s
    token-refresh-margin: 60s
    enabled: true             # false = 不合并 Performance 凭据
```

> **凭据与 Seller 不是同一套**：Performance 用 `client_id` / `client_secret`
> （卖家后台 → 设置 → API 密钥 → **Performance** 页签），
> Seller 用 `Client-Id` / `Api-Key`。

注入使用：

```java
@Service
public class AdsService {
    private final OzonClient client;

    public AdsService(OzonClient client) {
        this.client = client;
    }

    public void list() throws OzonErrorException, IOException {
        var campaigns = client.performance().campaignApi().listCampaigns(null, null, null, 1L, 20L);
    }
}
```

**令牌自动管理**：`client.performance()` 内部会调 `POST /api/client/token`
换 Bearer 令牌并自动刷新，无需手动处理。

Seller 子类型同样可用：`client.seller().sellerInfoApi().sellerInfo()`。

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

方法是**同步**的，失败抛受检异常 `OzonErrorException`，
通过 `e.getError()` 拿到 `httpStatus` / `code` / `message` / `details`；
网络层问题抛 `IOException`，因此两个都要声明。

## HTTP 实现切换

命名统一为「库名 + `_HTTP`」：

| 值 | 依赖 | 说明 |
| --- | --- | --- |
| `JDK_HTTP`（默认） | 无，JDK 17 自带 | 零第三方依赖，不引入 kotlin-stdlib |
| `JODD_HTTP` | 需自行引入 `org.jodd:jodd-http` | 轻量，API 简洁 |
| `OK_HTTP` | 需自行引入 `com.squareup.okhttp3:okhttp` | 复用企业已有的代理 / 拦截器 / 连接池 |
| `APACHE_HTTP` | 需自行引入 `org.apache.httpcomponents.client5:httpclient5` | Apache HC5，适合已有 Apache 生态的项目 |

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
