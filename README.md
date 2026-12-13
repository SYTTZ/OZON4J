# ozon4j

**Ozon Seller API 的非官方 Java SDK**，Spring Boot 开箱即用。

[![GitHub](https://img.shields.io/badge/GitHub-SYTTZ%2FOZON4J-181717?logo=github)](https://github.com/SYTTZ/OZON4J)
[![Gitee](https://img.shields.io/badge/Gitee-SYTTZ%2Fozon4j-c71d23?logo=gitee)](https://gitee.com/SYTTZ/ozon4j)
[![Maven Central](https://img.shields.io/badge/Maven%20Central-0.2.1-success?logo=apachemaven&logoColor=white)](https://repo.maven.apache.org/maven2/io/github/syttz/)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

覆盖官方 OpenAPI 文档的全部 **497 个接口**，自动生成 **2422 个强类型模型**。
设计对齐 [WxJava](https://github.com/binarywang/WxJava)：同步调用、受检异常、门面 + 子 Service 分层。

> 已发布到 Maven Central：`io.github.syttz:ozon4j-spring-boot-starter:0.2.0`
>
> 仓库双活：[GitHub](https://github.com/SYTTZ/OZON4J) 与 [Gitee](https://gitee.com/SYTTZ/ozon4j) 内容同步。

---

## 快速开始

### 1. 加依赖

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-spring-boot-starter</artifactId>
    <version>0.2.1</version>
</dependency>
```

> 已在 Maven Central 发布，无需配置额外仓库。

### 2. 配置凭据

```yaml
ozon:
  client-id: "你的 Client-Id"
  api-key: "你的 Api-Key"
```

凭据在 [Ozon 卖家后台](https://seller.ozon.ru) → 设置 → API 密钥 创建。

### 3. 注入使用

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

没有 `@Bean` 要写，没有 client 要手动构造。

---

## 核心概念

```java
OzonClient client;                    // 门面，注入即可用
client.sellerInfoApi()                // 57 个子 Service 之一
      .sellerInfo()                   // 强类型方法
      .getCompany().getName();        // 强类型模型
```

所有方法抛受检异常，编译器强制处理：

```java
try {
    client.productApiApi().importProducts(request);
} catch (OzonErrorException e) {
    if (e.getError().getErrorCode().isRetryable()) {
        // 限流/超时/服务不可用，可重试
    }
    log.error("调用失败: {} {}", e.getHttpStatus(), e.getError().getMessage());
}
```

---

## 配置

| 配置 | 默认值 | 说明 |
| --- | --- | --- |
| `ozon.client-id` | — | **必填** |
| `ozon.api-key` | — | **必填** |
| `ozon.environment` | — | 预置环境：`PRODUCTION` / **`LOTMI`**（中国跨境）/ `SANDBOX` |
| `ozon.base-url` | `https://api-seller.ozon.ru` | 服务地址 |
| `ozon.enabled` | `true` | 关闭自动配置 |
| `ozon.http-client` | `JDK_HTTP` | 见下方 HTTP 实现 |
| `ozon.call-timeout` | `60s` | 单次请求超时 |
| `ozon.max-retries` | `0` | 429/5xx 自动重试次数 |
| `ozon.retry-base-millis` | `500` | 重试退避基数 |

---

## LOTMI 中国跨境

**LOTMI** 是 Ozon 面向中国的跨境平台，API 在 `api-seller.lotmi.cn`。
接口契约与全球站**完全一致**，切换只需一行配置：

```yaml
ozon:
  environment: LOTMI
  client-id: "你的 LOTMI Client-Id"
  api-key: "你的 LOTMI Api-Key"
```

> 同一组 Client-Id / Api-Key 在两个域名上**通用**（实测同一卖家账户返回相同数据）。
> 详见 [Spring Boot 集成](docs/spring-boot.md#环境切换含-lotmi-中国跨境)。

## 服务一览

57 个子 Service，完整列表见 [接口文档索引](docs/api/README.md)：

| 访问器 | 中文名 | 接口数 |
| --- | --- | ---: |
| `deliveryFBSApi()` | FBS 发货单 | 29 |
| `betaMethodApi()` | 其他方法 | 28 |
| `fboSupplyRequestApi()` | FBO 供货申请 | 27 |
| `fbsApi()` | FBS / rFBS 订单处理 | 25 |
| `productAPIApi()` | 商品上传与更新 | 20 |
| `sellerInfoApi()` | 卖家信息 | 2 |
| ... | 共 57 个，497 个接口 | |

**[→ 完整接口文档](docs/api/README.md)**：每个接口都带可直接运行的 Java 代码、参数表、错误码。

---

## 环境要求

| 项 | 版本 |
| --- | --- |
| JDK | **17+** |
| Spring Boot | 3.x（用 starter 时） |

---

## HTTP 实现

| 值 | 依赖 | 说明 |
| --- | --- | --- |
| `JDK_HTTP`（默认） | 无 | 零第三方依赖 |
| `JODD_HTTP` | `jodd-http` | 轻量 |
| `OK_HTTP` | `okhttp` | 生态最广 |
| `HTTP_COMPONENTS` | `httpclient5` | Apache HC5 |

除 `JDK_HTTP` 外需自行引入依赖。OkHttp 会带进 `kotlin-stdlib`。

---

## 模块结构

| 模块 | 内容 | 文档 |
| --- | --- | --- |
| **ozon4j-spring-boot-starter** | Spring Boot 自动配置 · **大多数场景只需要它** | [README](ozon4j-spring-boot-starter/README.md) |
| ozon4j-core | 门面 + 58 个子 Service + 错误类型 + 4 种 HTTP 实现 | [README](ozon4j-core/README.md) |
| ozon4j-model | 2422 个 POJO + 371 个枚举，58 个包 | [README](ozon4j-model/README.md) |
| ozon4j-test | 假 Ozon 服务器 + 真实环境连接 + 全接口扫描 | [README](ozon4j-test/README.md) |
| ozon4j-generator | OpenAPI → Java 代码生成器（工具） | [README](ozon4j-generator/README.md) |
| tools/translate | 俄文 → 中文翻译工具 | [README](tools/translate/README.md) |

---

## 更多文档

| 文档 | 内容 |
| --- | --- |
| [接口文档](docs/api/README.md) | 497 个接口的详细说明与可运行代码 |
| [Spring Boot 集成](docs/spring-boot.md) | 完整配置、自定义 Bean、脱离 Spring 使用 |
| [错误处理与重试](docs/error-handling.md) | 异常体系、18 个错误码、自动/手动重试 |
| [常见用法](docs/usage.md) | 时间处理、分页、回调、兜底、特殊接口 |
| [HTTP 实现与测试](docs/http-and-testing.md) | 4 种 HTTP 实现、在测试中模拟 Ozon |
| [开发与代码生成](docs/development.md) | 类型映射、重新生成、翻译、测试 |
| [发布到 Maven Central](docs/publishing.md) | namespace 验证、GPG 签名、发布流程 |
| [GPG 密钥备份](docs/gpg-key-backup.md) | 签名密钥的备份、恢复与吊销 |

---

## 与 WxJava 的对应关系

| WxJava | ozon4j |
| --- | --- |
| `WxMpService`（门面） | `OzonClient` |
| `WxMpUserService` 等子 Service | `SellerInfoApi`、`FbsApi` 等 57 个 |
| `WxErrorException` / `WxError` | `OzonErrorException` / `OzonError` |
| `WxMpErrorMsgEnum` | `OzonErrorCode` |
| `RequestExecutor<T,E>`（内部执行器） | 同名同义，业务方法只返回结果 |
| `RequestHttp<H,P>` | 同名同义（4 种实现都实现了） |
| `HttpClientType`（4 种） | `HttpClientKind`（4 种：多 `JDK_HTTP`，少 `APACHE_HTTP`） |
| `setMaxRetryTimes` / `setRetrySleepMillis` | 同名方法 |
| 同步阻塞，无异步 API | 同 |

---

## 凭据安全

**永远不要把凭据提交到仓库。**

### Spring Boot 项目

优先用环境变量或配置中心，不要写进 `application.yml` 后提交：

```yaml
ozon:
  client-id: ${OZON_CLIENT_ID}          # 从环境变量读取
  api-key: ${OZON_API_KEY}
```

### 沙箱集成测试

配置方式、OAuth 流程与已知限制见 **[ozon4j-test/README.md](ozon4j-test/README.md#连真实-ozon-沙箱)**。

凭据放在 `ozon4j-test/sandbox.properties`（已忽略），或 CI secrets 注入环境变量：

```bash
export OZON_SANDBOX_CLIENT_ID="${{ secrets.OZON_SANDBOX_CLIENT_ID }}"
export OZON_SANDBOX_CLIENT_SECRET="${{ secrets.OZON_SANDBOX_CLIENT_SECRET }}"
```

### 已忽略的文件

`.gitignore` 覆盖了常见的凭据载体：

```
sandbox.properties      *.asc / *.rev / *.gpg    GPG 私钥
.env / .env.*           *.key / *.pem
secrets/                application-local.yml
```

### 如果不慎泄露

1. 立刻到 [Ozon 卖家后台](https://seller.ozon.ru) 重置 API 密钥 / Client Secret
2. 如果已 `push`，仅删除文件**不够** —— Git 历史里仍有记录，需要
   `git filter-repo` 重写历史并强制推送，同时通知协作者重新克隆
3. Maven Central 的 GPG 私钥泄露需吊销密钥（见 [gpg-key-backup.md](docs/gpg-key-backup.md)）

---

## 限制

- **未在真实 Ozon 生产环境验证**：测试基于模拟服务器；可用 [官方沙箱](docs/http-and-testing.md#连真实-ozon-沙箱可选) 做集成验证（需自备凭据）。
- **无分页自动遍历**，列表接口需自行翻页。
- 中文 Javadoc 由机器翻译，**关键描述建议对照官方文档**。

---

## 贡献

欢迎提 Issue 和 PR。修改生成器后请重新生成并提交产物：

```bash
mvn clean install
./ozon4j-generator/generate.sh --clean
```

## License

[MIT](LICENSE) © 2026 粉墨白伶
