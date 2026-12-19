# ozon4j

**Ozon Seller API 的非官方 Java SDK**，Spring Boot 开箱即用。

[![GitHub](https://img.shields.io/badge/GitHub-SYTTZ%2FOZON4J-181717?logo=github)](https://github.com/SYTTZ/OZON4J)
[![Gitee](https://img.shields.io/badge/Gitee-SYTTZ%2Fozon4j-c71d23?logo=gitee)](https://gitee.com/SYTTZ/ozon4j)
[![Maven Central](https://img.shields.io/badge/Maven%20Central-0.2.4-success?logo=apachemaven&logoColor=white)](https://repo.maven.apache.org/maven2/io/github/syttz/)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

覆盖官方 OpenAPI 文档的全部 **497 个接口**，自动生成 **2422 个强类型模型**。
同步调用、受检异常、门面 + 子 Service 分层；内置 5 种限流算法、4 种 HTTP 实现；
已在真实 LOTMI 生产环境验证。

另带 **Performance API（营销/广告）** 支持：已合并到同一个 `OzonClient` 门面下，
通过 `client.performance()` 子类型访问（OAuth2 令牌自动刷新，48 个广告接口）。
详见 [常见用法](docs/usage.md#performance-api营销广告)。

## 快速开始

**1. 加依赖**

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-spring-boot-starter</artifactId>
    <version>0.2.4</version>
</dependency>
```

**2. 配置凭据**（在 [Ozon 卖家后台](https://seller.ozon.ru) → 设置 → API 密钥 创建）

```yaml
ozon:
  seller:                          # Seller API
    client-id: "你的 Client-Id"
    api-key: "你的 Api-Key"
  # performance:                   # Performance API（可选）
  #   client-id: "你的 performance client_id"
  #   client-secret: "你的 performance client_secret"
```

配置分为两个平级子部分：`ozon.seller.*` 与 `ozon.performance.*`。

**3. 注入使用**

```java
@Service
@RequiredArgsConstructor
public class SellerService {

    private final OzonClient client;

    public String companyName() throws OzonErrorException {
        return client.seller().sellerInfoApi().sellerInfo().getCompany().getName();
    }
}
```

没有 `@Bean` 要写，没有 client 要手动构造。

## 核心概念

```java
OzonClient client;                    // 门面，注入即可用
client.seller().sellerInfoApi()                // 58 个子 Service 之一
      .sellerInfo()                   // 强类型方法
      .getCompany().getName();        // 强类型模型
```

所有方法抛受检异常，编译器强制处理：

```java
try {
    client.seller().productAPIApi().importProductsV3(request);
} catch (OzonErrorException e) {
    if (e.getError().getErrorCode().isRetryable()) {
        // 限流/超时/服务不可用，可重试
    }
    log.error("调用失败: {} {}", e.getHttpStatus(), e.getError().getMessage());
}
```

## 配置

| 配置 | 默认值 | 说明 |
| --- | --- | --- |
| **公共设置** | | |
| `ozon.http-client` | `JDK_HTTP` | 见下方 HTTP 实现 |
| `ozon.call-timeout` | `60s` | 单次请求超时 |
| `ozon.rate-limit-per-second` | `0` | 每秒请求上限，0 = 不限；实测 LOTMI 安全值 **20** |
| `ozon.rate-limit-algorithm` | `TOKEN_BUCKET` | 5 种算法，见 [限流](docs/error-handling.md#客户端限流) |
| `ozon.rate-limit-burst` | `1` | 令牌桶可突发放行数量 |
| `ozon.max-retries` | `0` | 429/5xx 自动重试次数 |
| `ozon.retry-base-millis` | `500` | 重试退避基数 |
| **`ozon.seller.*`（Seller API）** | | |
| `ozon.seller.client-id` | — | Client-Id |
| `ozon.seller.api-key` | — | Api-Key |
| `ozon.seller.environment` | `OZON` | `OZON` / **`LOTMI`**（中国跨境）/ `SANDBOX` |
| `ozon.seller.base-url` | `https://api-seller.ozon.ru` | 服务地址 |
| **`ozon.performance.*`（Performance API）** | | |
| `ozon.performance.client-id` | — | Performance client_id |
| `ozon.performance.client-secret` | — | Performance client_secret |
| `ozon.performance.environment` | `OZON` | `OZON` / `LOTMI` |
| `ozon.performance.token-call-timeout` | `30s` | 申请令牌请求的超时 |
| `ozon.performance.token-refresh-margin` | `60s` | 令牌过期前提前刷新 |

### LOTMI 中国跨境

**LOTMI** 是 Ozon 面向中国的跨境平台（`api-seller.lotmi.cn`），接口契约与全球站
完全一致，**凭据也通用**。切换只需一行：

```yaml
ozon:
  seller:
    environment: LOTMI
```

## HTTP 实现

| 值 | 依赖 | 说明 |
| --- | --- | --- |
| `JDK_HTTP`（默认） | 无 | 零第三方依赖 |
| `JODD_HTTP` | `jodd-http` | 轻量 |
| `OK_HTTP` | `okhttp` | 生态最广（会带进 kotlin-stdlib） |
| `APACHE_HTTP` | `httpclient5` | Apache HC5 |

除 `JDK_HTTP` 外需自行引入依赖。

## 模块结构

| 模块 | 内容 | 文档 |
| --- | --- | --- |
| **ozon4j-spring-boot-starter** | Spring Boot 自动配置 · **大多数场景只需要它** | [README](ozon4j-spring-boot-starter/README.md) |
| ozon4j-core | 门面 + 58 个 Service + 错误类型 + 限流 + HTTP 抽象 | [README](ozon4j-core/README.md) |
| ozon4j-model | 2422 个 POJO + 371 个枚举，58 个包 | [README](ozon4j-model/README.md) |
| ozon4j-test | 真实环境测试 + 全接口扫描 | [README](ozon4j-test/README.md) |
| ozon4j-generator | OpenAPI → Java 代码生成器（工具） | [README](ozon4j-generator/README.md) |
| tools/translate | 俄文 → 中文翻译工具 | [README](tools/translate/README.md) |

## 文档

| 文档 | 内容 |
| --- | --- |
| [接口文档](docs/api/README.md) | **497 个接口**的详细说明与可运行代码 |
| [Spring Boot 集成](docs/spring-boot.md) | 完整配置、自定义 Bean、环境切换 |
| [错误处理与重试](docs/error-handling.md) | 异常体系、18 个错误码、限流、重试 |
| [常见用法](docs/usage.md) | 时间处理、分页、兜底、特殊接口 |
| [HTTP 实现与测试](docs/http-and-testing.md) | 4 种 HTTP 实现、真实环境测试 |
| [开发与代码生成](docs/development.md) | 类型映射、重新生成、翻译 |
| [发布到 Maven Central](docs/publishing.md) | GPG 签名、发布流程 |

## 凭据安全

**永远不要把凭据提交到仓库。**

```yaml
ozon:
  client-id: ${OZON_CLIENT_ID}          # 从环境变量读取
  api-key: ${OZON_API_KEY}
```

`.gitignore` 已覆盖常见凭据文件（`sandbox.properties`、`.env`、`*.asc`/`*.gpg` 等）。
不慎泄露：立刻到卖家后台重置密钥；已 push 的需 `git filter-repo` 重写历史。

## 环境要求与限制

| 项 | 说明 |
| --- | --- |
| JDK | **17+** |
| Spring Boot | 3.x（用 starter 时） |
| 分页 | 无自动遍历，列表接口需自行翻页 |
| 中文 Javadoc | 机器翻译，关键描述请对照[官方文档](https://docs.ozon.ru/api/seller/) |
| 验证状态 | 28 个真实用例覆盖卖家/类目/商品/仓库/订单/财务 |

## 贡献

欢迎提 Issue 和 PR。修改生成器后请重新生成并提交产物：

```bash
mvn clean install
./ozon4j-generator/generate.sh --clean
```

## License

[MIT](LICENSE) © 2026 粉墨白伶
