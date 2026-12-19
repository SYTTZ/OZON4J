# ReviewAPI（商品评价）

> 商品评价：该服务共 **12** 个接口。
> Java 访问器：`client.seller().reviewAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/review/comment/create`](#留言评论) | 留言评论 |
| `POST` | [`/v1/review/comment/delete`](#删除评论评论) | 删除评论评论 |
| `POST` | [`/v2/review/comment/delete`](#删除评论评论) | 删除评论评论 |
| `POST` | [`/v1/review/comment/list`](#获取评论列表) | 获取评论列表 |
| `POST` | [`/v1/review/change-status`](#修改回复的状态) | 修改回复的状态 |
| `POST` | [`/v2/review/change-status`](#修改回复的状态) | 修改回复的状态 |
| `POST` | [`/v1/review/count`](#评价的数量) | 评价的数量 |
| `POST` | [`/v2/review/count`](#获取状态回复数量) | 获取状态回复数量 |
| `POST` | [`/v1/review/info`](#获取回复信息) | 获取回复信息 |
| `POST` | [`/v2/review/info`](#获取回复信息) | 获取回复信息 |
| `POST` | [`/v1/review/list`](#获取回复列表) | 获取回复列表 |
| `POST` | [`/v2/review/list`](#获取回复列表) | 获取回复列表 |

---

## 留言评论

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/comment/create` |
| OperationId | `ReviewAPI_CommentCreate` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapi.V1CommentCreateRequest request = io.github.syttz.ozon4j.model.reviewapi.V1CommentCreateRequest.builder()
        .mark_review_as_processed(true)
        .parent_comment_id("示例值")
        .review_id("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapi.V1CommentCreateResponse response = client.seller().reviewAPIApi().commentCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapi.V1CommentCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `mark_review_as_processed` | `mark_review_as_processed` | Boolean |  | 评论更新: - `true` 状态将变为 `Processed`. - `false` 状态将不会变. |
| `parent_comment_id` | `parent_comment_id` | String |  | 您回答的父母评论的身份标识符. |
| `review_id` | `review_id` | String | 是 | 报名证. |
| `text` | `text` | String | 是 | 评论的文字. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapi.V1CommentCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除评论评论

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/comment/delete` |
| OperationId | `ReviewAPI_CommentDelete` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapi.V1CommentDeleteRequest request = io.github.syttz.ozon4j.model.reviewapi.V1CommentDeleteRequest.builder()
        .comment_id("示例值")
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().reviewAPIApi().commentDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapi.V1CommentDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `comment_id` | `comment_id` | String | 是 | 评论标识符. |

### 响应

返回类型：`OzonHttpClient.Empty`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除评论评论

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/review/comment/delete` |
| OperationId | `ReviewCommentDeleteV2` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewCommentDeleteV2Request request = io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewCommentDeleteV2Request.builder()
        .comment_id("示例值")
        .sku(123L)
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().reviewAPIApi().reviewCommentDeleteV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewCommentDeleteV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `comment_id` | `comment_id` | String | 是 | 评论标识符. |
| `sku` | `sku` | Long | 是 | 在 Ozon  SKU 系统中的商品标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取评论列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/comment/list` |
| OperationId | `ReviewAPI_CommentList` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapi.V1CommentListRequest request = io.github.syttz.ozon4j.model.reviewapi.V1CommentListRequest.builder()
        .filter(Reviewv1CommentListRequestFilter.builder().build())
        .limit(123L)
        .offset(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapi.V1CommentListResponse response = client.seller().reviewAPIApi().commentList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapi.V1CommentListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.reviewapi.Reviewv1CommentListRequestFilter |  |  |
| `limit` | `limit` | Integer | 是 | 答案中的值限制. 最低20. 最高100. |
| `offset` | `offset` | Integer |  | 答案中将被遗漏的元素数量.例如,如果是`offset = 10`,答案将从找到的元素第11个开始. |
| `review_id` | `review_id` | String |  | 报名证. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.reviewapi.V1CommentSort |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapi.V1CommentListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 修改回复的状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/change-status` |
| OperationId | `ReviewAPI_ReviewChangeStatus` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapi.V1ReviewChangeStatusRequest request = io.github.syttz.ozon4j.model.reviewapi.V1ReviewChangeStatusRequest.builder()
        .review_ids(List.of())
        .status("示例值")
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().reviewAPIApi().reviewChangeStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapi.V1ReviewChangeStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `review_ids` | `review_ids` | List<String> | 是 | 复习识别符的数组,从1到100. |
| `status` | `status` | String | 是 | 退回状态: - `PROCESSED` 加工, - `UNPROCESSED` 未加工. |

### 响应

返回类型：`OzonHttpClient.Empty`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 修改回复的状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/review/change-status` |
| OperationId | `ReviewChangeStatusV2` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewChangeStatusV2Request request = io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewChangeStatusV2Request.builder()
        .review_ids(List.of())
        .status(Reviewv2ReviewChangeStatusV2RequestStatusEnum.builder().build())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().reviewAPIApi().reviewChangeStatusV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewChangeStatusV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `review_ids` | `review_ids` | List<String> |  | 评论标识符的列表. |
| `status` | `status` | io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewChangeStatusV2RequestStatusEnum |  |  |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 评价的数量

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/count` |
| OperationId | `ReviewAPI_ReviewCount` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.reviewapi.V1ReviewCountResponse response = client.seller().reviewAPIApi().reviewCount();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapi.V1ReviewCountResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取状态回复数量

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/review/count` |
| OperationId | `ReviewCountV2` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewCountV2Response response = client.seller().reviewAPIApi().reviewCountV2();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewCountV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取回复信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/info` |
| OperationId | `ReviewAPI_ReviewInfo` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapi.V1ReviewInfoRequest request = io.github.syttz.ozon4j.model.reviewapi.V1ReviewInfoRequest.builder()
        .review_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapi.V1ReviewInfoResponse response = client.seller().reviewAPIApi().reviewInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapi.V1ReviewInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `review_id` | `review_id` | String | 是 | 报名证. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapi.V1ReviewInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取回复信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/review/info` |
| OperationId | `ReviewInfoV2` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewInfoV2Request request = io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewInfoV2Request.builder()
        .review_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewInfoV2Response response = client.seller().reviewAPIApi().reviewInfoV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewInfoV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `review_id` | `review_id` | String | 是 | 报名证. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewInfoV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取回复列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/list` |
| OperationId | `ReviewAPI_ReviewList` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapi.V1ReviewListRequest request = io.github.syttz.ozon4j.model.reviewapi.V1ReviewListRequest.builder()
        .last_id("示例值")
        .limit(123L)
        .sort_dir("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapi.V1ReviewListResponse response = client.seller().reviewAPIApi().reviewList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapi.V1ReviewListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `last_id` | `last_id` | String |  | 页面上最后回复的标识符. |
| `limit` | `limit` | Integer | 是 | 答案的回复数量:最少是20,最多是100. |
| `sort_dir` | `sort_dir` | String |  | 排序方向: - 随着增长的`ASC`,随着减少的`DESC`. |
| `status` | `status` | String |  | 评论状态: - `ALL` 所有, - `UNPROCESSED` 未经处理, - `PROCESSED` 未经处理. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapi.V1ReviewListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取回复列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/review/list` |
| OperationId | `ReviewListV2` |
| 服务 | `ReviewAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewListV2Request request = io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewListV2Request.builder()
        .filters(Reviewv2ReviewListV2RequestFilters.builder().build())
        .last_id("示例值")
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewListV2Response response = client.seller().reviewAPIApi().reviewListV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewListV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filters` | `filters` | io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewListV2RequestFilters |  |  |
| `last_id` | `last_id` | String |  | 答复的最后回复的标识符. |
| `limit` | `limit` | Integer | 是 | 答案的回复数量. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewListV2RequestSortDirEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewListV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

