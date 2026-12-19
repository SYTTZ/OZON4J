# PromosBeta（促销活动（Beta））

> 促销活动（Beta）：该服务共 **4** 个接口。
> Java 访问器：`client.seller().promosBetaApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/actions/auto-add/products/list`](#从汽车添加到股票中获取商品清单) | 从汽车添加到股票中获取商品清单 |
| `POST` | [`/v1/actions/auto-add/products/candidates`](#获取可用商品列表-以添加汽车到股票) | 获取可用商品列表,以添加汽车到股票 |
| `POST` | [`/v1/actions/auto-add/products/delete`](#从汽车补充到股份中删除货物) | 从汽车补充到股份中删除货物 |
| `POST` | [`/v1/actions/auto-add/products/update`](#加入或更新汽车添加到股票中的商品) | 加入或更新汽车添加到股票中的商品 |

---

## 从汽车添加到股票中获取商品清单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/actions/auto-add/products/list` |
| OperationId | `ActionsAutoAddProductsList` |
| 服务 | `PromosBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsListRequest request = io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsListRequest.builder()
        .action_id(123L)
        .auto_add_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsListResponse response = client.seller().promosBetaApi().actionsAutoAddProductsList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 股票的标识符. |
| `auto_add_date` | `auto_add_date` | OffsetDateTime | 是 | 根据`result.auto_add_dates`参数,自动添加货物到股票的日期和时间,应对方法 [/v1/actions](#operation/Promos). |
| `limit` | `limit` | Long | 是 | 答案中的数值. |
| `offset` | `offset` | Long |  | 答案中被遗漏的元素数量.例如,如果是`offset = 10`,答案将从找到的第11个元素开始. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsListResponse`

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
| 接口 | `POST /v1/actions/auto-add/products/candidates` |
| OperationId | `ActionsAutoAddProductsCandidates` |
| 服务 | `PromosBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsCandidatesRequest request = io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsCandidatesRequest.builder()
        .action_id(123L)
        .auto_add_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsCandidatesResponse response = client.seller().promosBetaApi().actionsAutoAddProductsCandidates(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsCandidatesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 股票的标识符. |
| `auto_add_date` | `auto_add_date` | OffsetDateTime | 是 | 根据`result.auto_add_dates`参数,自动添加货物到股票的日期和时间,应对方法 [/v1/actions](#operation/Promos). |
| `limit` | `limit` | Long | 是 | 答案中的数值. |
| `offset` | `offset` | Long |  | 答案中被遗漏的元素数量.例如,如果是`offset = 10`,答案将从找到的第11个元素开始. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsCandidatesResponse`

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
| 接口 | `POST /v1/actions/auto-add/products/delete` |
| OperationId | `ActionsAutoAddProductsDelete` |
| 服务 | `PromosBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsDeleteRequest request = io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsDeleteRequest.builder()
        .action_id(123L)
        .auto_add_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .product_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsDeleteResponse response = client.seller().promosBetaApi().actionsAutoAddProductsDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long |  | 股票的标识符. |
| `auto_add_date` | `auto_add_date` | OffsetDateTime |  | 根据`result.auto_add_dates`参数,自动添加货物到股票的日期和时间,应对方法 [/v1/actions](#operation/Promos). |
| `product_ids` | `product_ids` | List<Long> |  | zon系统中的商品标识符  `product_id`. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsDeleteResponse`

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
| 接口 | `POST /v1/actions/auto-add/products/update` |
| OperationId | `ActionsAutoAddProductsUpdate` |
| 服务 | `PromosBeta` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsUpdateRequest request = io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsUpdateRequest.builder()
        .action_id(123L)
        .auto_add_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .to_update(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsUpdateResponse response = client.seller().promosBetaApi().actionsAutoAddProductsUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long |  | 股票的标识符. |
| `auto_add_date` | `auto_add_date` | OffsetDateTime |  | 根据`result.auto_add_dates`参数,自动添加货物到股票的日期和时间,应对方法 [/v1/actions](#operation/Promos). |
| `to_update` | `to_update` | List<io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsUpdateRequestToUpdate> |  | 需要添加或更新的商品列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsUpdateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

