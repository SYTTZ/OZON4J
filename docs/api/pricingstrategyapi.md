# PricingStrategyAPI（价格策略）

> 价格策略：该服务共 **12** 个接口。
> Java 访问器：`client.seller().pricingStrategyAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/pricing-strategy/competitors/list`](#竞争对手的列表) | 竞争对手的列表 |
| `POST` | [`/v1/pricing-strategy/list`](#战略列表) | 战略列表 |
| `POST` | [`/v1/pricing-strategy/create`](#制定战略) | 制定战略 |
| `POST` | [`/v1/pricing-strategy/info`](#战略信息) | 战略信息 |
| `POST` | [`/v1/pricing-strategy/update`](#更新战略) | 更新战略 |
| `POST` | [`/v1/pricing-strategy/products/add`](#增加商品到战略中) | 增加商品到战略中 |
| `POST` | [`/v1/pricing-strategy/strategy-ids-by-product-ids`](#战略标识符列表) | 战略标识符列表 |
| `POST` | [`/v1/pricing-strategy/products/list`](#战略中的商品列表) | 战略中的商品列表 |
| `POST` | [`/v1/pricing-strategy/product/info`](#竞争对手的商品价格) | 竞争对手的商品价格 |
| `POST` | [`/v1/pricing-strategy/products/delete`](#删除产品) | 删除产品 |
| `POST` | [`/v1/pricing-strategy/status`](#改变战略的状态) | 改变战略的状态 |
| `POST` | [`/v1/pricing-strategy/delete`](#删除策略) | 删除策略 |

---

## 竞争对手的列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/competitors/list` |
| OperationId | `pricing_competitors` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1GetCompetitorsRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1GetCompetitorsRequest.builder()
        .page(123L)
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1GetCompetitorsResponse response = client.seller().pricingStrategyAPIApi().competitors(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1GetCompetitorsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `page` | `page` | Long | 是 | 竞争对手下载的列表页面. |
| `limit` | `limit` | Long | 是 | 允许从`1`到`50`的值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1GetCompetitorsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 战略列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/list` |
| OperationId | `pricing_list` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyListRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyListRequest.builder()
        .page(123L)
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyListResponse response = client.seller().pricingStrategyAPIApi().list(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `page` | `page` | Long | 是 | 列表页面是下载策略的页面. |
| `limit` | `limit` | Long | 是 | 页面上最多的策略数量. 允许的值是从`1`到`50`. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 制定战略

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/create` |
| OperationId | `pricing_create` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1CreatePricingStrategyRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1CreatePricingStrategyRequest.builder()
        .competitors(List.of())
        .strategy_name("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1CreatePricingStrategyResponse response = client.seller().pricingStrategyAPIApi().create(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1CreatePricingStrategyRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `competitors` | `competitors` | List<io.github.syttz.ozon4j.model.pricingstrategy.V1Competitor> | 是 | 竞争对手的名单. |
| `strategy_name` | `strategy_name` | String | 是 | 战略的名称. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1CreatePricingStrategyResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 战略信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/info` |
| OperationId | `pricing_info` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1StrategyRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1StrategyRequest.builder()
        .strategy_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyResponse response = client.seller().pricingStrategyAPIApi().info(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1StrategyRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `strategy_id` | `strategy_id` | String | 是 | 战略标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新战略

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/update` |
| OperationId | `pricing_update` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1UpdatePricingStrategyRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1UpdatePricingStrategyRequest.builder()
        .competitors(List.of())
        .strategy_id("示例值")
        .strategy_name("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1Empty response = client.seller().pricingStrategyAPIApi().update(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1UpdatePricingStrategyRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `competitors` | `competitors` | List<io.github.syttz.ozon4j.model.pricingstrategy.V1Competitor> | 是 | 竞争对手的名单. |
| `strategy_id` | `strategy_id` | String | 是 | 战略标识符. |
| `strategy_name` | `strategy_name` | String | 是 | 战略的名称. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1Empty`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 增加商品到战略中

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/products/add` |
| OperationId | `pricing_items-add` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1AddStrategyItemsRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1AddStrategyItemsRequest.builder()
        .product_id(List.of())
        .strategy_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1AddStrategyItemsResponse response = client.seller().pricingStrategyAPIApi().items-add(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1AddStrategyItemsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `product_id` | `product_id` | List<Long> | 是 | 子系统中的商品标识符列表 `product_id`. 最多数量  50. |
| `strategy_id` | `strategy_id` | String | 是 | 战略标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1AddStrategyItemsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 战略标识符列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/strategy-ids-by-product-ids` |
| OperationId | `pricing_ids` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1ItemIDsRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1ItemIDsRequest.builder()
        .product_id(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyIDsByItemIDsResponse response = client.seller().pricingStrategyAPIApi().ids(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1ItemIDsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `product_id` | `product_id` | List<Long> | 是 | 子系统中的商品标识符列表 `product_id`. 最多数量  50. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyIDsByItemIDsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 战略中的商品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/products/list` |
| OperationId | `pricing_items-list` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1StrategyRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1StrategyRequest.builder()
        .strategy_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemsResponse response = client.seller().pricingStrategyAPIApi().items-list(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1StrategyRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `strategy_id` | `strategy_id` | String | 是 | 战略标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 竞争对手的商品价格

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/product/info` |
| OperationId | `pricing_items-info` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemInfoRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemInfoRequest.builder()
        .product_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemInfoResponse response = client.seller().pricingStrategyAPIApi().items-info(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `product_id` | `product_id` | Long | 是 | 产品标识符在Ozon系统中  `product_id`. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除产品

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/products/delete` |
| OperationId | `pricing_items-delete` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1ItemIDsRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1ItemIDsRequest.builder()
        .product_id(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1DeleteStrategyItemsResponse response = client.seller().pricingStrategyAPIApi().items-delete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1ItemIDsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `product_id` | `product_id` | List<Long> | 是 | 子系统中的商品标识符列表 `product_id`. 最多数量  50. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1DeleteStrategyItemsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 改变战略的状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/status` |
| OperationId | `pricing_status` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1UpdateStatusStrategyRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1UpdateStatusStrategyRequest.builder()
        .enabled(true)
        .strategy_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1Empty response = client.seller().pricingStrategyAPIApi().status(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1UpdateStatusStrategyRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `enabled` | `enabled` | Boolean |  | 战略状态: - `true` 启动, - `false` 关闭. |
| `strategy_id` | `strategy_id` | String | 是 | 战略标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1Empty`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除策略

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/pricing-strategy/delete` |
| OperationId | `pricing_delete` |
| 服务 | `PricingStrategyAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricingstrategy.V1StrategyRequest request = io.github.syttz.ozon4j.model.pricingstrategy.V1StrategyRequest.builder()
        .strategy_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricingstrategy.V1Empty response = client.seller().pricingStrategyAPIApi().delete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricingstrategy.V1StrategyRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `strategy_id` | `strategy_id` | String | 是 | 战略标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricingstrategy.V1Empty`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

