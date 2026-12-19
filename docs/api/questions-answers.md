# Questions&Answers（商品问答）

> 商品问答：该服务共 **8** 个接口。
> Java 访问器：`client.seller().questionsAnswersApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/question/answer/create`](#创建一个答案) | 创建一个答案 |
| `POST` | [`/v1/question/answer/delete`](#删除问题答案) | 删除问题答案 |
| `POST` | [`/v1/question/answer/list`](#答案列表) | 答案列表 |
| `POST` | [`/v1/question/change-status`](#修改问题状态) | 修改问题状态 |
| `POST` | [`/v1/question/count`](#身份问题数量) | 身份问题数量 |
| `POST` | [`/v1/question/info`](#问题信息) | 问题信息 |
| `POST` | [`/v1/question/list`](#问题列表) | 问题列表 |
| `POST` | [`/v1/question/top-sku`](#问题最多的商品) | 问题最多的商品 |

---

## 创建一个答案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/question/answer/create` |
| OperationId | `QuestionAnswer_Create` |
| 服务 | `Questions&Answers` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerCreateRequest request = io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerCreateRequest.builder()
        .question_id("示例值")
        .sku(123L)
        .text("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerCreateResponse response = client.seller().questionsAnswersApi().create(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `question_id` | `question_id` | String | 是 | 问题标识符. |
| `sku` | `sku` | Long | 是 | 在 Ozon  SKU 系统中的商品标识符. |
| `text` | `text` | String | 是 | 答案文本的容量从2到3000个字符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除问题答案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/question/answer/delete` |
| OperationId | `QuestionAnswer_Delete` |
| 服务 | `Questions&Answers` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerDeleteRequest request = io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerDeleteRequest.builder()
        .answer_id("示例值")
        .sku(123L)
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().questionsAnswersApi().delete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `answer_id` | `answer_id` | String | 是 | 答案的标识符. |
| `sku` | `sku` | Long | 是 | 在 Ozon  SKU 系统中的商品标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 答案列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/question/answer/list` |
| OperationId | `QuestionAnswer_List` |
| 服务 | `Questions&Answers` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerListRequest request = io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerListRequest.builder()
        .last_id("示例值")
        .question_id("示例值")
        .sku(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerListResponse response = client.seller().questionsAnswersApi().list(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `last_id` | `last_id` | Object |  | 如果是第一个,则将字段空置. 给下列字符输入前一个字符中的`last_id`. |
| `question_id` | `question_id` | String | 是 | 问题标识符. |
| `sku` | `sku` | Long | 是 | 在 Ozon  SKU 系统中的商品标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 修改问题状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/question/change-status` |
| OperationId | `Question_ChangeStatus` |
| 服务 | `Questions&Answers` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionChangeStatusRequest request = io.github.syttz.ozon4j.model.questionsanswers.V1QuestionChangeStatusRequest.builder()
        .question_ids("示例值")
        .status("示例值")
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().questionsAnswersApi().changeStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionChangeStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `question_ids` | `question_ids` | List<String> | 是 | 问题标识符. |
| `status` | `status` | String | 是 | 问题状态: - `NEW` 新, - `VIEWED` 查看, - `PROCESSED` 处理. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 身份问题数量

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/question/count` |
| OperationId | `Question_Count` |
| 服务 | `Questions&Answers` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionCountResponse response = client.seller().questionsAnswersApi().count();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionCountResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 问题信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/question/info` |
| OperationId | `Question_Info` |
| 服务 | `Questions&Answers` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionInfoRequest request = io.github.syttz.ozon4j.model.questionsanswers.V1QuestionInfoRequest.builder()
        .question_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionInfoResponse response = client.seller().questionsAnswersApi().info(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `question_id` | `question_id` | String | 是 | 问题标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 问题列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/question/list` |
| OperationId | `Question_List` |
| 服务 | `Questions&Answers` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionListRequest request = io.github.syttz.ozon4j.model.questionsanswers.V1QuestionListRequest.builder()
        .filter(V1QuestionListRequestFilter.builder().build())
        .last_id("示例值")
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionListResponse response = client.seller().questionsAnswersApi().list(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.questionsanswers.V1QuestionListRequestFilter |  |  |
| `last_id` | `last_id` | String |  | 页面上最后值标识符. 完成第一个查询时,请将这个字段空置. |
| `limit` | `limit` | Long |  | 答案中的数值. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.questionsanswers.Questionv1GetQuestionListRequestSortDirEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 问题最多的商品

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/question/top-sku` |
| OperationId | `Question_TopSku` |
| 服务 | `Questions&Answers` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionTopSkuRequest request = io.github.syttz.ozon4j.model.questionsanswers.V1QuestionTopSkuRequest.builder()
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.questionsanswers.V1QuestionTopSkuResponse response = client.seller().questionsAnswersApi().topSku(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionTopSkuRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `limit` | `limit` | Long | 是 | 答案中的数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.questionsanswers.V1QuestionTopSkuResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

