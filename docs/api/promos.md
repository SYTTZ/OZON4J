# Promos（促销活动）

> 促销活动：该服务共 **16** 个接口。
> Java 访问器：`client.seller().promosApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `GET` | [`/v1/actions`](#股票列表) | 股票列表 |
| `POST` | [`/v1/actions/candidates`](#股票可用商品的列表) | 股票可用商品的列表 |
| `POST` | [`/v2/actions/candidates`](#获取可以参与股票的商品列表) | 获取可以参与股票的商品列表 |
| `POST` | [`/v1/actions/products`](#股票参与者名单) | 股票参与者名单 |
| `POST` | [`/v2/actions/products`](#获取参与该股的商品列表) | 获取参与该股的商品列表 |
| `POST` | [`/v1/actions/products/activate`](#加入商品到股) | 加入商品到股 |
| `POST` | [`/v1/actions/products/update`](#加入或更新商品) | 加入或更新商品 |
| `POST` | [`/v1/actions/products/deactivate`](#删除商品) | 删除商品 |
| `POST` | [`/v2/actions/products/deactivate`](#删除产品从-促销代码-活动中) | 删除产品从"促销代码"活动中 |
| `POST` | [`/v1/actions/discounts-task/list`](#折扣申请列表) | 折扣申请列表 |
| `POST` | [`/v1/actions/discounts-task/approve`](#批准优惠申请) | 批准优惠申请 |
| `POST` | [`/v1/actions/discounts-task/decline`](#拒绝使用折扣) | 拒绝使用折扣 |
| `POST` | [`/v2/actions/auto-add/products/list`](#从汽车添加到股票中获取商品清单) | 从汽车添加到股票中获取商品清单 |
| `POST` | [`/v2/actions/auto-add/products/candidates`](#获取可用商品列表-以添加汽车到股票) | 获取可用商品列表,以添加汽车到股票 |
| `POST` | [`/v2/actions/auto-add/products/delete`](#从汽车补充到股份中删除货物) | 从汽车补充到股份中删除货物 |
| `POST` | [`/v2/actions/auto-add/products/update`](#加入或更新汽车添加到股票中的商品) | 加入或更新汽车添加到股票中的商品 |

---

## 股票列表

| 项 | 值 |
| --- | --- |
| 接口 | `GET /v1/actions` |
| OperationId | `Promos` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.promos.SellerapiGetSellerActionsV1Response response = client.seller().promosApi().promos();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.SellerapiGetSellerActionsV1Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 股票可用商品的列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/actions/candidates` |
| OperationId | `PromosCandidates` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Request request = io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Request.builder()
        .action_id(0.0)
        .limit(0.0)
        .last_id(0.0)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Response response = client.seller().promosApi().promosCandidates(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Double | 是 | 通过 [/v1/actions](#operation/Promos) 获取股票标识符. |
| `limit` | `limit` | Double |  | 页面上的答案数量. |
| `last_id` | `last_id` | Double |  | 页面上最后值的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取可以参与股票的商品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/actions/candidates` |
| OperationId | `ActionsCandidates` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsCandidatesRequest request = io.github.syttz.ozon4j.model.promos.Actionsv2ActionsCandidatesRequest.builder()
        .action_id(123L)
        .last_id("示例值")
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsCandidatesResponse response = client.seller().promosApi().actionsCandidates(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsCandidatesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long |  | 通过 [/v1/actions]#operation/Promos来获取. |
| `last_id` | `last_id` | String |  | 在页面上最后一个值的标识符. |
| `limit` | `limit` | Long |  | 页面上的值数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsCandidatesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 股票参与者名单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/actions/products` |
| OperationId | `PromosProducts` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Request request = io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Request.builder()
        .action_id(0.0)
        .limit(0.0)
        .last_id(0.0)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Response response = client.seller().promosApi().promosProducts(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Double | 是 | 通过 [/v1/actions](#operation/Promos) 获取股票标识符. |
| `limit` | `limit` | Double |  | 页面上的答案数量. |
| `last_id` | `last_id` | Double |  | 页面上最后值的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取参与该股的商品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/actions/products` |
| OperationId | `ActionsProducts` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsRequest request = io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsRequest.builder()
        .action_id(123L)
        .last_id("示例值")
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsResponse response = client.seller().promosApi().actionsProducts(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 通过 [/v1/actions]#operation/Promos来获取. |
| `last_id` | `last_id` | String |  | 在页面上最后一个值的标识符. |
| `limit` | `limit` | Long | 是 | 页面上的值数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 加入商品到股

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/actions/products/activate` |
| OperationId | `PromosProductsActivate` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.SellerapiActivateProductV1Request request = io.github.syttz.ozon4j.model.promos.SellerapiActivateProductV1Request.builder()
        .action_id(0.0)
        .products(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.SellerapiProductV1Response response = client.seller().promosApi().promosProductsActivate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.SellerapiActivateProductV1Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Double | 是 | 通过 [/v1/actions](#operation/Promos) 获取股票标识符. |
| `products` | `products` | List<io.github.syttz.ozon4j.model.promos.SellerapiProductPrice> | 是 | 商品列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.SellerapiProductV1Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 加入或更新商品

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/actions/products/update` |
| OperationId | `ActionsProductsUpdate` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.Actionsv1ActionsProductsUpdateRequest request = io.github.syttz.ozon4j.model.promos.Actionsv1ActionsProductsUpdateRequest.builder()
        .action_id(123L)
        .products(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.Actionsv1ActionsProductsUpdateResponse response = client.seller().promosApi().actionsProductsUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.Actionsv1ActionsProductsUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 通过 [/v1/actions]#operation/Promos来获取. |
| `products` | `products` | List<io.github.syttz.ozon4j.model.promos.Actionsv1ActionsProductsUpdateRequestProduct> | 是 | 商品列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.Actionsv1ActionsProductsUpdateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 删除商品

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/actions/products/deactivate` |
| OperationId | `PromosProductsDeactivate` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.SellerapiProductIDsV1Request request = io.github.syttz.ozon4j.model.promos.SellerapiProductIDsV1Request.builder()
        .action_id(0.0)
        .product_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.SellerapiProductV1ResponseDeactivate response = client.seller().promosApi().promosProductsDeactivate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.SellerapiProductIDsV1Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Double | 是 | 通过 [/v1/actions](#operation/Promos) 获取股票标识符. |
| `product_ids` | `product_ids` | List<Double> | 是 | 标识符名单在 Ozon 系统中的商品标识符名单 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.SellerapiProductV1ResponseDeactivate`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除产品从"促销代码"活动中

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/actions/products/deactivate` |
| OperationId | `ActionsProductsDeactivate` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsDeactivateRequest request = io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsDeactivateRequest.builder()
        .action_id(123L)
        .product_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsDeactivateResponse response = client.seller().promosApi().actionsProductsDeactivate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsDeactivateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 通过 [/v1/actions]#operation/Promos来获取. |
| `product_ids` | `product_ids` | List<Long> | 是 | 标识符名单在 Ozon 系统中的商品标识符名单 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsDeactivateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 折扣申请列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/actions/discounts-task/list` |
| OperationId | `promos_task_list` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.V1GetDiscountTaskListRequest request = io.github.syttz.ozon4j.model.promos.V1GetDiscountTaskListRequest.builder()
        .status(V1DiscountTaskStatus.builder().build())
        .page(123L)
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.V1GetDiscountTaskListResponse response = client.seller().promosApi().task_list(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.V1GetDiscountTaskListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `status` | `status` | io.github.syttz.ozon4j.model.promos.V1DiscountTaskStatus | 是 |  |
| `page` | `page` | Long | 是 | 页面,需要下载优惠申请名单. |
| `limit` | `limit` | Long | 是 | 页面上最多的申请数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.V1GetDiscountTaskListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 批准优惠申请

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/actions/discounts-task/approve` |
| OperationId | `promos_task_approve` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.V1ApproveDiscountTasksRequest request = io.github.syttz.ozon4j.model.promos.V1ApproveDiscountTasksRequest.builder()
        .tasks(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.V1ApproveDeclineDiscountTasksResponse response = client.seller().promosApi().task_approve(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.V1ApproveDiscountTasksRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `tasks` | `tasks` | List<io.github.syttz.ozon4j.model.promos.V1ApproveDiscountTasksRequestTask> | 是 | 申请名单. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.V1ApproveDeclineDiscountTasksResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 拒绝使用折扣

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/actions/discounts-task/decline` |
| OperationId | `promos_task_decline` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.V1DeclineDiscountTasksRequest request = io.github.syttz.ozon4j.model.promos.V1DeclineDiscountTasksRequest.builder()
        .tasks(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.V1ApproveDeclineDiscountTasksResponse response = client.seller().promosApi().task_decline(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.V1DeclineDiscountTasksRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `tasks` | `tasks` | List<io.github.syttz.ozon4j.model.promos.V1DeclineDiscountTasksRequestTask> | 是 | 申请名单. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.V1ApproveDeclineDiscountTasksResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 从汽车添加到股票中获取商品清单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/actions/auto-add/products/list` |
| OperationId | `ActionsAutoAddProductsListV2` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsListRequest request = io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsListRequest.builder()
        .action_id(123L)
        .auto_add_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsListResponse response = client.seller().promosApi().actionsAutoAddProductsListV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 股票的标识符. |
| `auto_add_date` | `auto_add_date` | OffsetDateTime | 是 | 根据`result.auto_add_dates`参数,自动添加货物到股票的日期和时间,应对方法 [/v1/actions](#operation/Promos). |
| `limit` | `limit` | Long | 是 | 答案中的数值. |
| `offset` | `offset` | Long |  | 答案中被遗漏的元素数量.例如,如果是`offset = 10`,答案将从找到的第11个元素开始. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取可用商品列表,以添加汽车到股票

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/actions/auto-add/products/candidates` |
| OperationId | `ActionsAutoAddProductsCandidatesV2` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsCandidatesRequest request = io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsCandidatesRequest.builder()
        .action_id(123L)
        .auto_add_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsCandidatesResponse response = client.seller().promosApi().actionsAutoAddProductsCandidatesV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsCandidatesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 股票的标识符. |
| `auto_add_date` | `auto_add_date` | OffsetDateTime | 是 | 根据`result.auto_add_dates`参数,自动添加货物到股票的日期和时间,应对方法 [/v1/actions](#operation/Promos). |
| `limit` | `limit` | Long | 是 | 答案中的数值. |
| `offset` | `offset` | Long |  | 答案中被遗漏的元素数量.例如,如果是`offset = 10`,答案将从找到的第11个元素开始. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsCandidatesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 从汽车补充到股份中删除货物

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/actions/auto-add/products/delete` |
| OperationId | `ActionsAutoAddProductsDeleteV2` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsDeleteRequest request = io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsDeleteRequest.builder()
        .action_id(123L)
        .auto_add_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .product_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsDeleteResponse response = client.seller().promosApi().actionsAutoAddProductsDeleteV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 股票的标识符. |
| `auto_add_date` | `auto_add_date` | OffsetDateTime | 是 | 根据`result.auto_add_dates`参数,自动添加货物到股票的日期和时间,应对方法 [/v1/actions](#operation/Promos). |
| `product_ids` | `product_ids` | List<Long> | 是 | zon系统中的商品标识符  `product_id`. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsDeleteResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 加入或更新汽车添加到股票中的商品

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/actions/auto-add/products/update` |
| OperationId | `ActionsAutoAddProductsUpdateV2` |
| 服务 | `Promos` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsUpdateRequest request = io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsUpdateRequest.builder()
        .action_id(123L)
        .auto_add_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .products(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsUpdateResponse response = client.seller().promosApi().actionsAutoAddProductsUpdateV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 股票的标识符. |
| `auto_add_date` | `auto_add_date` | OffsetDateTime | 是 | 根据`result.auto_add_dates`参数,自动添加货物到股票的日期和时间,应对方法 [/v1/actions](#operation/Promos). |
| `products` | `products` | List<io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsUpdateRequestProductToActivate> | 是 | 需要添加或更新的商品列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsUpdateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

