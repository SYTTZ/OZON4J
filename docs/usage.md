# 常见用法

## 时间字段

Ozon 所有时间都是 **UTC**（以 `Z` 结尾）。模型字段类型是 `OffsetDateTime`，纯日期是 `LocalDate`。

```java
// 直接构造 UTC
OffsetDateTime t = OffsetDateTime.parse("2026-01-15T10:00:00Z");

// 从北京时间转换
OffsetDateTime t = OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8))
        .withOffsetSameInstant(ZoneOffset.UTC);        // -> 2026-01-15T10:00Z

// 转回本地展示
ZonedDateTime local = t.atZoneSameInstant(ZoneId.of("Asia/Shanghai"));

// 纯日期
LocalDate d = LocalDate.parse("2026-01-15");
```

`number` 类型的日期都会自动按 UTC 处理，生成的 Javadoc 里每个时间字段都有构造示例。

## 列表分页

不同接口的分页方式不同，**SDK 不自动遍历**。

### offset 分页

```java
long offset = 0;
long pageSize = 1000;

while (true) {
    var response = client.seller().fbsApi().getFbsPostingUnfulfilledList(
            Postingv3GetFbsPostingUnfulfilledListRequest.builder()
                    .filter(Postingv3GetFbsPostingUnfulfilledListRequestFilter.builder()
                            .cutoffFrom(OffsetDateTime.now(ZoneOffset.UTC).minusDays(30))
                            .build())
                    .limit(pageSize)
                    .offset(offset)
                    .build());

    var result = response.getResult();
    process(result.getPostings());

    offset += pageSize;
    if (offset >= result.getCount()) {
        break;
    }
}
```

### cursor 分页

```java
String cursor = null;
do {
    var response = client.seller().fbsApi().postingFbsUnfulfilledList(
            Postingv4PostingFbsUnfulfilledListRequest.builder()
                    .filter(filter)
                    .limit(1000L)
                    .cursor(cursor)            // 第一页传 null
                    .build());

    process(response.getPostings());           // V4 的字段直接在顶层，没有 getResult()
    cursor = response.getCursor();
} while (Boolean.TRUE.equals(response.getHasNext()));
```

具体用哪种以接口的请求字段为准，见 [接口文档](api/README.md)。

## 通用兜底

新接口还没生成时直接调用：

```java
// 强类型（自己定义响应类）
MyResponse r = client.post("/v1/some/new/api", request, MyResponse.class);

// 原始 JSON
String json = client.postRaw("/v1/some/new/api", request);

// 无响应体
client.post("/v1/some/action", request);
```

## 获取子 Service

```java
FbsApi fbs = client.seller().fbsApi();        // 57 个访问器之一
// client.seller().sellerInfoApi()、client.seller().productAPIApi()、client.seller().deliveryFBSApi() ...
```

完整列表见 [接口文档索引](api/README.md)。

## 特殊接口

| 情况 | 说明 |
| --- | --- |
| 2 个 multipart 上传接口 | 用 `MultipartBody` 组装文件与文本分片 |
| 二进制响应（PDF/PNG） | 直接返回 `byte[]`，原样写文件即可 |
| 无响应体的接口 | 返回 `OzonHttpClient.Empty` |
| 无请求参数的 POST | 自动发送 `{}` |

## multipart 上传

Ozon 有 2 个接口需要 `multipart/form-data`（上传证书、上传收据），
用 `MultipartBody` 组装：

```java
byte[] pdf = Files.readAllBytes(Path.of("cert.pdf"));

MultipartBody form = MultipartBody.builder()
        .text("name", "产品合格证")
        .text("number", "CERT-001")
        .text("type_code", "QUALITY")
        .file("files", "cert.pdf", pdf)          // Content-Type 按扩展名推断
        .build();

client.seller().certificationAPIApi().productCertificateCreate(form);
```

多个文件用 `addFile`：

```java
MultipartBody.builder()
        .text("receipt_number", "R-001")
        .file("content", "receipt.pdf", receiptBytes, "application/pdf")
        .build();
```

> 不要自己设置 `Content-Type` 头：boundary 由 `MultipartBody` 生成，SDK 会带上正确的值。

## 二进制下载

Ozon 有 10 个接口直接返回 PDF / PNG 二进制流。生成的方法是 `byte[]` 返回类型，
拿到就是原始字节，直接写文件：

```java
byte[] label = client.seller().fbsApi().postingFBSPackageLabel(
        PostingPostingFBSPackageLabelRequest.builder()
                .postingNumber(List.of("12345-0001-1"))
                .build());

Files.write(Path.of("label.pdf"), label);
```

> 底层 `OzonHttpResponse.body` 是 `byte[]` 而非 `String`，
> 避免非 UTF-8 字节和 NUL 在字符串转换时损坏。

## Performance API（营销/广告）

2026-12 起支持 Ozon Performance API（广告投放、统计报表）。
它与 Seller API **是两套独立服务**（不同地址、不同认证），但已**合并到同一个
`OzonClient` 门面**下，通过子类型 `performance()` 访问：

| | Seller API | Performance API |
| --- | --- | --- |
| 访问方式 | `OzonClient`（直接方法） | `client.performance()` 子类型 |
| 地址 | `api-seller.ozon.ru` | `api-performance.ozon.ru` |
| 认证 | `Client-Id` + `Api-Key` | `client_id` + `client_secret` 换 **Bearer token** |
| 参数 | 大多在 JSON body | 大多在 URL **query** |

### 快速开始

凭据在 Ozon 卖家后台 → 设置 → API 密钥 → **Performance** 页签创建
（与 Seller 的 Client-Id / Api-Key **不是同一套**）。

```java
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("seller-client-id").apiKey("seller-api-key")     // Seller 带凭据
        .performanceClientId("XYZ@advertising.performance.ozon.ru") // Performance 凭据
        .performanceClientSecret("b1u5XXDQW3wEqQ7dG...")
        .build());

// 广告活动列表（参数全可选，传 null 表示不过滤）
var campaigns = client.performance().campaignApi().listCampaigns(null, null, null, 1L, 20L);

// 某个活动的推广对象
var objects = client.performance().campaignApi().listCampaignObjects("123456");

// 推广工具限额
var limits = client.performance().campaignApi().getLimitsList();
```

> Performance 的所有子 Service 都挂在 `client.performance()` 下：
> `campaignApi()`、`statisticsApi()`、`adApi()`、`productApi()`、
> `searchPromoApi()`、`vendorApi()`。

### Seller 子类型

Seller 领域 Service 通过 `client.seller()` 子类型访问（门面上不再直接暴露这些方法）：

```java
client.seller().sellerInfoApi().sellerInfo();
```

### 令牌自动管理

`client.performance()` 会自动调用 `POST /api/client/token` 换取令牌（约 30 分钟有效），
并在快过期前自动刷新（默认提前 60 秒），无需手动处理。

### LOTMI 中国跨境

```java
OzonClientConfig.builder()
        ...
        .performanceClientId("...").performanceClientSecret("...")
        .performanceEnvironment(OzonEnvironment.LOTMI)   // api-performance.lotmi.cn
        .build();
```

### 可用的 Service

| 访问器 | 内容 |
| --- | --- |
| `campaignApi()` | 广告活动列表、启停、对象查询（5 个接口） |
| `statisticsApi()` | 统计报表、按日/按商品/按活动（17 个接口） |
| `adApi()` | 广告位与创意（5 个接口） |
| `productApi()` | 推广商品、竞价（5 个接口） |
| `searchPromoApi()` | 搜索推广（按订单付费）（12 个接口） |
| `vendorApi()` | 供应商统计（4 个接口） |

共 48 个方法，覆盖 `docs.ozon.ru/api/performance/` 的全部端点。

### 限流

Performance API 有每日 100,000 次限额与活动级配额（见文档中的 Limits 标签）。
用 `rateLimit` 配置客户端限流：

```java
OzonClientConfig.builder()
        .performanceClientId("...").performanceClientSecret("...")
        .rateLimit(RateLimit.tokens(10))     // 10 req/s
        .build();
```

> 注：0.2.3 的独立 `io.github.syttz.ozon4j.performance.PerformanceClient` 仍保留为
> `@Deprecated` 兼容包装；新代码请用 `client.performance()`。
