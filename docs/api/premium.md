# Premium（Premium 高级方法）

> Premium 高级方法：该服务共 **10** 个接口。
> Java 访问器：`client.seller().premiumApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/chat/send/message`](#发送消息) | 发送消息 |
| `POST` | [`/v1/chat/start`](#创建新的聊天) | 创建新的聊天 |
| `POST` | [`/v2/chat/read`](#标记消息为已读) | 标记消息为已读 |
| `POST` | [`/v1/analytics/data`](#分析数据) | 分析数据 |
| `POST` | [`/v1/analytics/product-queries`](#获取有关我商品的请求信息) | 获取有关我商品的请求信息 |
| `POST` | [`/v1/analytics/product-queries/details`](#获取商品查询的详细信息) | 获取商品查询的详细信息 |
| `POST` | [`/v1/finance/realization/by-day`](#销售商品的日期报表) | 销售商品的日期报表 |
| `POST` | [`/v1/search-queries/text`](#获取文本搜索列表) | 获取文本搜索列表 |
| `POST` | [`/v1/search-queries/top`](#获取流行搜索查询列表) | 获取流行搜索查询列表 |
| `POST` | [`/v1/product/prices/details`](#获取有关商品价格的详细信息) | 获取有关商品价格的详细信息 |

---

## 发送消息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/chat/send/message` |
| OperationId | `ChatAPI_ChatSendMessage` |
| 服务 | `Premium` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.premium.ChatChatSendMessageRequest request = io.github.syttz.ozon4j.model.premium.ChatChatSendMessageRequest.builder()
        .chat_id("示例值")
        .text("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.premium.ChatChatSendMessageResponse response = client.seller().premiumApi().chatSendMessage(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.premium.ChatChatSendMessageRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `chat_id` | `chat_id` | String | 是 | 聊天的标识符. |
| `text` | `text` | String | 是 | 简体文本格式的信息文本,从1到1000个字符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.premium.ChatChatSendMessageResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 创建新的聊天

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/chat/start` |
| OperationId | `ChatAPI_ChatStart` |
| 服务 | `Premium` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.premium.ChatChatStartRequest request = io.github.syttz.ozon4j.model.premium.ChatChatStartRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.premium.ChatChatStartResponse response = client.seller().premiumApi().chatStart(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.premium.ChatChatStartRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发射标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.premium.ChatChatStartResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 标记消息为已读

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/chat/read` |
| OperationId | `ChatAPI_ChatReadV2` |
| 服务 | `Premium` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.premium.ChatRead request = io.github.syttz.ozon4j.model.premium.ChatRead.builder()
        .chat_id("示例值")
        .from_message_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.premium.V2ChatReadResponse response = client.seller().premiumApi().chatReadV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.premium.ChatRead`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `chat_id` | `chat_id` | String | 是 | 聊天的标识符. |
| `from_message_id` | `from_message_id` | Long |  | 信息的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.premium.V2ChatReadResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 分析数据

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/analytics/data` |
| OperationId | `AnalyticsAPI_AnalyticsGetData` |
| 服务 | `Premium` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.premium.AnalyticsAnalyticsGetDataRequest request = io.github.syttz.ozon4j.model.premium.AnalyticsAnalyticsGetDataRequest.builder()
        .date_from("示例值")
        .date_to("示例值")
        .dimension(List.of())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.premium.AnalyticsAnalyticsGetDataResponse response = client.seller().premiumApi().analyticsGetData(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.premium.AnalyticsAnalyticsGetDataRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_from` | `date_from` | String | 是 | 如果您没有Premium订阅,请输入过去三个月的日期. |
| `date_to` | `date_to` | String | 是 | 报表的数据日期. |
| `dimension` | `dimension` | List<io.github.syttz.ozon4j.model.premium.SellerserviceanalyticsDimension> | 是 | 团队数据. 团队方式,所有卖家可用: - `unknownDimension` 未知尺寸; - `sku` 商品标识符; - `spu` 商品标识符 联合卡; - `day` 日; - `week` 周; - `month` 月. 团... |
| `filters` | `filters` | List<io.github.syttz.ozon4j.model.premium.AnalyticsFilter> |  | 光器. |
| `limit` | `limit` | Long | 是 | 答案中的值数: - 最多1000, - 最少1. |
| `metrics` | `metrics` | List<io.github.syttz.ozon4j.model.premium.AnalyticsMetric> | 是 | 如果有更多的,你会得到一个错误的`InvalidArgument`. 列表的米,第二个将形成一个报表. 列表可供所有卖家使用: - `revenue` 订单, - `ordered_units` 订单商品. 列表仅供注册的卖家使用 [... |
| `offset` | `offset` | Long |  | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |
| `sort` | `sort` | List<io.github.syttz.ozon4j.model.premium.AnalyticsSorting> |  | 报表的排序设置. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.premium.AnalyticsAnalyticsGetDataResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取有关我商品的请求信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/analytics/product-queries` |
| OperationId | `AnalyticsAPI_AnalyticsProductQueries` |
| 服务 | `Premium` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesRequest request = io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesRequest.builder()
        .date_from(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .date_to(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .page(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesResponse response = client.seller().premiumApi().analyticsProductQueries(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_from` | `date_from` | OffsetDateTime | 是 | 分析开始形成的日期. |
| `date_to` | `date_to` | OffsetDateTime |  | 分析的形成结束日期. |
| `page` | `page` | Integer |  | 索引返回的页面. |
| `page_size` | `page_size` | Integer | 是 | 页面上的元素数量. |
| `skus` | `skus` | List<Long> | 是 | 产品标识符的 SKU 列表, Ozon 系统中的产品标识符. |
| `sort_by` | `sort_by` | io.github.syttz.ozon4j.model.premium.AnalyticsProductQueriesRequestSortBy |  |  |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.premium.AnalyticsProductQueriesRequestSortDir |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取商品查询的详细信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/analytics/product-queries/details` |
| OperationId | `AnalyticsAPI_AnalyticsProductQueriesDetails` |
| 服务 | `Premium` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsRequest request = io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsRequest.builder()
        .date_from(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .date_to(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .limit_by_sku(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsResponse response = client.seller().premiumApi().analyticsProductQueriesDetails(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_from` | `date_from` | OffsetDateTime | 是 | 分析开始形成的日期. |
| `date_to` | `date_to` | OffsetDateTime |  | 分析的形成结束日期. |
| `limit_by_sku` | `limit_by_sku` | Integer | 是 | 要求的限量为一个 SKU. 最多是15个请求. |
| `page` | `page` | Integer |  | 返回请求的页面号码. |
| `page_size` | `page_size` | Integer | 是 | 页面上的元素数量. |
| `skus` | `skus` | List<Long> | 是 | 产品标识符的 SKU 列表, Ozon 系统中的产品标识符. |
| `sort_by` | `sort_by` | io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsRequestSortBy |  |  |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsRequestSortDir |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 销售商品的日期报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/finance/realization/by-day` |
| OperationId | `FinanceAPI_GetRealizationByDayReportV1` |
| 服务 | `Premium` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.premium.V1GetRealizationReportByDayRequest request = io.github.syttz.ozon4j.model.premium.V1GetRealizationReportByDayRequest.builder()
        .day(123L)
        .month(123L)
        .year(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.premium.GetRealizationReportByDayResponse response = client.seller().premiumApi().getRealizationByDayReportV1(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.premium.V1GetRealizationReportByDayRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `day` | `day` | Integer | 是 | 现在是个天. |
| `month` | `month` | Integer | 是 | 一个月. |
| `year` | `year` | Integer | 是 | 一年. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.premium.GetRealizationReportByDayResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取文本搜索列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/search-queries/text` |
| OperationId | `SearchQueriesAPI_SearchQueriesText` |
| 服务 | `Premium` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.premium.V1SearchQueriesTextRequest request = io.github.syttz.ozon4j.model.premium.V1SearchQueriesTextRequest.builder()
        .limit("示例值")
        .offset("示例值")
        .sort_by(SearchQueriesTextRequestSortBy.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.premium.V1SearchQueriesTextResponse response = client.seller().premiumApi().searchQueriesText(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.premium.V1SearchQueriesTextRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `limit` | `limit` | Long | 是 | 页面上的值数量. |
| `offset` | `offset` | Long | 是 | 答案中被遗漏的元素数量. |
| `sort_by` | `sort_by` | io.github.syttz.ozon4j.model.premium.SearchQueriesTextRequestSortBy |  |  |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.premium.SearchQueriesTextRequestSortDir |  |  |
| `text` | `text` | String | 是 | 通过文字搜索. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.premium.V1SearchQueriesTextResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取流行搜索查询列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/search-queries/top` |
| OperationId | `SearchQueriesAPI_SearchQueriesTop` |
| 服务 | `Premium` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.premium.V1SearchQueriesTopRequest request = io.github.syttz.ozon4j.model.premium.V1SearchQueriesTopRequest.builder()
        .limit("示例值")
        .offset("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.premium.V1SearchQueriesTopResponse response = client.seller().premiumApi().searchQueriesTop(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.premium.V1SearchQueriesTopRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `limit` | `limit` | Long | 是 | 页面上的值数量. |
| `offset` | `offset` | Long | 是 | 答案中被遗漏的元素数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.premium.V1SearchQueriesTopResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取有关商品价格的详细信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/prices/details` |
| OperationId | `ProductPricesDetails` |
| 服务 | `Premium` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.premium.V1ProductPricesDetailsRequest request = io.github.syttz.ozon4j.model.premium.V1ProductPricesDetailsRequest.builder()
        .skus(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.premium.V1ProductPricesDetailsResponse response = client.seller().premiumApi().productPricesDetails(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.premium.V1ProductPricesDetailsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 标签名单. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.premium.V1ProductPricesDetailsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

