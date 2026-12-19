# ReviewAPIBeta（商品评价（Beta））

> 商品评价（Beta）：该服务共 **8** 个接口。
> Java 访问器：`client.seller().reviewAPIBetaApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/review/first-reviews-collection/planned-product/activate`](#启动计划的回复收集) | 启动计划的回复收集 |
| `POST` | [`/v1/review/first-reviews-collection/product/add`](#添加商品到回复集中) | 添加商品到回复集中 |
| `POST` | [`/v1/review/first-reviews-collection/product/delete`](#从回顾集中删除) | 从回顾集中删除 |
| `POST` | [`/v1/review/first-reviews-collection/product/list`](#获取参与回复收集的商品列表) | 获取参与回复收集的商品列表 |
| `POST` | [`/v1/review/first-reviews-collection/product/list-detailed`](#在回顾收集中获取有关商品的信息) | 在回顾收集中获取有关商品的信息 |
| `POST` | [`/v1/review/first-reviews-collection/product/repeat`](#复制回复收集) | 复制回复收集 |
| `POST` | [`/v1/review/first-reviews-collection/product/toggle`](#停止或继续收集反) | 停止或继续收集反 |
| `POST` | [`/v1/review/first-reviews-collection/product/update-target`](#改变评论的目标) | 改变评论的目标 |

---

## 启动计划的回复收集

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/first-reviews-collection/planned-product/activate` |
| OperationId | `ReviewFirstReviewsCollectionPlannedProductActivate` |
| 服务 | `ReviewAPIBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateRequest request = io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateRequest.builder()
        .skus(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponse response = client.seller().reviewAPIBetaApi().reviewFirstReviewsCollectionPlannedProductActivate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 在Ozon系统中的商品标识符 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 添加商品到回复集中

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/first-reviews-collection/product/add` |
| OperationId | `ReviewFirstReviewsCollectionProductAdd` |
| 服务 | `ReviewAPIBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductAddRequest request = io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductAddRequest.builder()
        .skus(List.of())
        .target(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductAddResponse response = client.seller().reviewAPIBetaApi().reviewFirstReviewsCollectionProductAdd(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductAddRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 在Ozon系统中的商品标识符 |
| `target` | `target` | Integer | 是 | 每个商品的评价目标. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductAddResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 从回顾集中删除

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/first-reviews-collection/product/delete` |
| OperationId | `ReviewFirstReviewsCollectionProductDelete` |
| 服务 | `ReviewAPIBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductDeleteRequest request = io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductDeleteRequest.builder()
        .skus(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductDeleteResponse response = client.seller().reviewAPIBetaApi().reviewFirstReviewsCollectionProductDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 在Ozon系统中的商品标识符 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductDeleteResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取参与回复收集的商品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/first-reviews-collection/product/list` |
| OperationId | `ReviewFirstReviewsCollectionProductList` |
| 服务 | `ReviewAPIBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListRequest request = io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListRequest.builder()
        .limit(123L)
        .offset(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListResponse response = client.seller().reviewAPIBetaApi().reviewFirstReviewsCollectionProductList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `limit` | `limit` | Integer |  | 应对货物数量. |
| `offset` | `offset` | Integer |  | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 在回顾收集中获取有关商品的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/first-reviews-collection/product/list-detailed` |
| OperationId | `ReviewFirstReviewsCollectionProductListDetailed` |
| 服务 | `ReviewAPIBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequest request = io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequest.builder()
        .last_id(123L)
        .limit(123L)
        .status(Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequestStatusEnum.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponse response = client.seller().reviewAPIBetaApi().reviewFirstReviewsCollectionProductListDetailed(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `last_id` | `last_id` | Long |  | 页面上最后值的识别符. 在第一个查询时,请空置这个字段. |
| `limit` | `limit` | Integer |  | 页面上的值数量. |
| `status` | `status` | io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequestStatusEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 复制回复收集

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/first-reviews-collection/product/repeat` |
| OperationId | `ReviewFirstReviewsCollectionProductRepeat` |
| 服务 | `ReviewAPIBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductRepeatRequest request = io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductRepeatRequest.builder()
        .skus(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductRepeatResponse response = client.seller().reviewAPIBetaApi().reviewFirstReviewsCollectionProductRepeat(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductRepeatRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 在Ozon系统中的商品标识符 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductRepeatResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 停止或继续收集反

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/first-reviews-collection/product/toggle` |
| OperationId | `ReviewFirstReviewsCollectionProductToggle` |
| 服务 | `ReviewAPIBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductToggleRequest request = io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductToggleRequest.builder()
        .skus(List.of())
        .toggle(Reviewv1ReviewFirstReviewsCollectionProductToggleRequestToggleEnum.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductToggleResponse response = client.seller().reviewAPIBetaApi().reviewFirstReviewsCollectionProductToggle(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductToggleRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 在Ozon系统中的商品标识符 |
| `toggle` | `toggle` | io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductToggleRequestToggleEnum | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductToggleResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 改变评论的目标

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/review/first-reviews-collection/product/update-target` |
| OperationId | `ReviewFirstReviewsCollectionProductUpdateTarget` |
| 服务 | `ReviewAPIBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetRequest request = io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetRequest.builder()
        .skus(List.of())
        .target(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponse response = client.seller().reviewAPIBetaApi().reviewFirstReviewsCollectionProductUpdateTarget(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<Long> | 是 | 在Ozon系统中的商品标识符 |
| `target` | `target` | Integer | 是 | 每个商品的评价目标. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

