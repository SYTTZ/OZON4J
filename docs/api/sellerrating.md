# SellerRating（卖家评级）

> 卖家评级：该服务共 **4** 个接口。
> Java 访问器：`client.seller().sellerRatingApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/rating/summary`](#获取卖家当前的评级信息) | 获取卖家当前的评级信息 |
| `POST` | [`/v1/rating/history`](#获取该期的卖家评级信息) | 获取该期的卖家评级信息 |
| `POST` | [`/v1/rating/index/fbs/info`](#获取fbs和rfbs错误指数) | 获取FBS和rFBS错误指数 |
| `POST` | [`/v1/rating/index/fbs/posting/list`](#影响了fbs和rfbs错误指数的发送列表) | 影响了FBS和rFBS错误指数的发送列表 |

---

## 获取卖家当前的评级信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/rating/summary` |
| OperationId | `RatingAPI_RatingSummaryV1` |
| 服务 | `SellerRating` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.sellerrating.V1RatingSummaryV1Response response = client.seller().sellerRatingApi().ratingSummaryV1();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.sellerrating.V1RatingSummaryV1Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取该期的卖家评级信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/rating/history` |
| OperationId | `RatingAPI_RatingHistoryV1` |
| 服务 | `SellerRating` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.sellerrating.V1RatingHistoryV1Request request = io.github.syttz.ozon4j.model.sellerrating.V1RatingHistoryV1Request.builder()
        .date_from(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .date_to(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .ratings("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.sellerrating.V1RatingHistoryV1Response response = client.seller().sellerRatingApi().ratingHistoryV1(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.sellerrating.V1RatingHistoryV1Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_from` | `date_from` | OffsetDateTime | 是 | 时间开始. |
| `date_to` | `date_to` | OffsetDateTime | 是 | 时间结束. |
| `ratings` | `ratings` | List<String> | 是 | 评级过器. 需要在该期间的评级中获得值: - `rating_on_time`  过去30天的订单的百分比. - `rating_review_avg_score_total`  平均对所有商品的评价. - `rating_ssl` ... |
| `with_premium_scores` | `with_premium_scores` | Boolean |  | 标志是,答案需要在Premium程序中返回罚款分数信息. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.sellerrating.V1RatingHistoryV1Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取FBS和rFBS错误指数

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/rating/index/fbs/info` |
| OperationId | `RatingAPI_GetFBSRatingIndexInfoV1` |
| 服务 | `SellerRating` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.sellerrating.V1GetFBSRatingIndexInfoV1Response response = client.seller().sellerRatingApi().getFBSRatingIndexInfoV1();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.sellerrating.V1GetFBSRatingIndexInfoV1Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 影响了FBS和rFBS错误指数的发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/rating/index/fbs/posting/list` |
| OperationId | `RatingAPI_ListFBSRatingIndexPostingsV1` |
| 服务 | `SellerRating` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.sellerrating.V1ListFBSRatingIndexPostingsV1Request request = io.github.syttz.ozon4j.model.sellerrating.V1ListFBSRatingIndexPostingsV1Request.builder()
        .cursor("示例值")
        .filter(ListFBSRatingIndexPostingsV1RequestFilter.builder().build())
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.sellerrating.V1ListFBSRatingIndexPostingsV1Response response = client.seller().sellerRatingApi().listFBSRatingIndexPostingsV1(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.sellerrating.V1ListFBSRatingIndexPostingsV1Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.sellerrating.ListFBSRatingIndexPostingsV1RequestFilter | 是 |  |
| `limit` | `limit` | Long | 是 | 答案中的数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.sellerrating.V1ListFBSRatingIndexPostingsV1Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

