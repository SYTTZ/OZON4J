# Prices&StocksAPI（商品价格与库存）

> 商品价格与库存：该服务共 **12** 个接口。
> Java 访问器：`client.seller().pricesStocksAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v2/products/stocks`](#更新仓库中的商品数量) | 更新仓库中的商品数量 |
| `POST` | [`/v4/product/info/stocks`](#关于货物数量的信息) | 关于货物数量的信息 |
| `POST` | [`/v1/product/info/stocks-by-warehouse/fbo`](#获取fbo仓库剩余信息) | 获取FBO仓库剩余信息 |
| `POST` | [`/v1/product/info/warehouse/stocks`](#获取fbs和rfbs仓库剩余信息) | 获取FBS和rFBS仓库剩余信息 |
| `POST` | [`/v1/product/info/stocks-by-warehouse/fbs`](#卖家仓库剩余的信息-fbs和rfbs) | 卖家仓库剩余的信息 (FBS和rFBS) |
| `POST` | [`/v2/product/info/stocks-by-warehouse/fbs`](#获取卖家仓库剩余的信息) | 获取卖家仓库剩余的信息 |
| `POST` | [`/v1/product/import/prices`](#更新价格) | 更新价格 |
| `POST` | [`/v1/product/action/timer/update`](#最低价格的相关性计时器更新) | 最低价格的相关性计时器更新 |
| `POST` | [`/v1/product/action/timer/status`](#获得已设置的计时器状态) | 获得已设置的计时器状态 |
| `POST` | [`/v5/product/info/prices`](#获取商品价格信息) | 获取商品价格信息 |
| `POST` | [`/v1/product/info/discounted`](#了解价格估值和价格估值商品的-sku-基本商品信息) | 了解价格估值和价格估值商品的 SKU 基本商品信息 |
| `POST` | [`/v1/product/update/discount`](#设定价格价格的商品的折扣) | 设定价格价格的商品的折扣 |

---

## 更新仓库中的商品数量

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/products/stocks` |
| OperationId | `ProductAPI_ProductsStocksV2` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.Productv2ProductsStocksRequest request = io.github.syttz.ozon4j.model.pricesstocks.Productv2ProductsStocksRequest.builder()
        .stocks(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricesstocks.Productv2ProductsStocksResponse response = client.seller().pricesStocksAPIApi().productsStocksV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.Productv2ProductsStocksRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `stocks` | `stocks` | List<io.github.syttz.ozon4j.model.pricesstocks.Productv2ProductsStocksRequestStock> | 是 | 货物信息在仓库里. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricesstocks.Productv2ProductsStocksResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 关于货物数量的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v4/product/info/stocks` |
| OperationId | `ProductAPI_GetProductInfoStocks` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.V4GetProductInfoStocksRequest request = io.github.syttz.ozon4j.model.pricesstocks.V4GetProductInfoStocksRequest.builder()
        .cursor("示例值")
        .filter(V4GetProductInfoStocksRequestFilter.builder().build())
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricesstocks.V4GetProductInfoStocksResponse response = client.seller().pricesStocksAPIApi().getProductInfoStocks(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.V4GetProductInfoStocksRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.pricesstocks.V4GetProductInfoStocksRequestFilter | 是 |  |
| `limit` | `limit` | Integer | 是 | 页面上的值数量. 最少是1,最多是1000. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricesstocks.V4GetProductInfoStocksResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取FBO仓库剩余信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/info/stocks-by-warehouse/fbo` |
| OperationId | `GetProductInfoStocksByWarehouseFbo` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.Productv1GetProductInfoStocksByWarehouseFboRequest request = io.github.syttz.ozon4j.model.pricesstocks.Productv1GetProductInfoStocksByWarehouseFboRequest.builder()
        .cursor("示例值")
        .limit(123L)
        .offer_ids(List.of())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricesstocks.Productv1GetProductInfoStocksByWarehouseFboResponse response = client.seller().pricesStocksAPIApi().getProductInfoStocksByWarehouseFbo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.Productv1GetProductInfoStocksByWarehouseFboRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `limit` | `limit` | Long | 是 | 答案中的数值. |
| `offer_ids` | `offer_ids` | List<String> |  | 卖家系统中的商品标识符 |
| `skus` | `skus` | List<Long> |  | 在Ozon系统中的商品标识符 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricesstocks.Productv1GetProductInfoStocksByWarehouseFboResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取FBS和rFBS仓库剩余信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/info/warehouse/stocks` |
| OperationId | `ProductInfoWarehouseStocks` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.V1ProductInfoWarehouseStocksRequest request = io.github.syttz.ozon4j.model.pricesstocks.V1ProductInfoWarehouseStocksRequest.builder()
        .cursor("示例值")
        .limit(123L)
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricesstocks.V1ProductInfoWarehouseStocksResponse response = client.seller().pricesStocksAPIApi().productInfoWarehouseStocks(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.V1ProductInfoWarehouseStocksRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `limit` | `limit` | Long | 是 | 页面上的值数量. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricesstocks.V1ProductInfoWarehouseStocksResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 卖家仓库剩余的信息 (FBS和rFBS)

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/info/stocks-by-warehouse/fbs` |
| OperationId | `ProductAPI_ProductStocksByWarehouseFbs` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.Productsv1GetProductInfoStocksByWarehouseFbsRequest request = io.github.syttz.ozon4j.model.pricesstocks.Productsv1GetProductInfoStocksByWarehouseFbsRequest.builder()
        .sku("示例值")
        .offer_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricesstocks.Productsv1GetProductInfoStocksByWarehouseFbsResponse response = client.seller().pricesStocksAPIApi().productStocksByWarehouseFbs(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.Productsv1GetProductInfoStocksByWarehouseFbsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `sku` | `sku` | List<Long> |  | 在 Ozon  SKU 系统中的商品标识符. |
| `offer_id` | `offer_id` | List<Long> |  | 卖家系统中的商品标识符 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricesstocks.Productsv1GetProductInfoStocksByWarehouseFbsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取卖家仓库剩余的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/product/info/stocks-by-warehouse/fbs` |
| OperationId | `ProductAPI_GetProductInfoStocksByWarehouseFbsV2` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.V2GetProductInfoStocksByWarehouseFbsRequestV2 request = io.github.syttz.ozon4j.model.pricesstocks.V2GetProductInfoStocksByWarehouseFbsRequestV2.builder()
        .cursor("示例值")
        .limit(123L)
        .offer_id(List.of())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricesstocks.V2GetProductInfoStocksByWarehouseFbsResponseV2 response = client.seller().pricesStocksAPIApi().getProductInfoStocksByWarehouseFbsV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.V2GetProductInfoStocksByWarehouseFbsRequestV2`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `limit` | `limit` | Long | 是 | 答案中的数值. |
| `offer_id` | `offer_id` | List<String> |  | 卖家系统中的商品标识符 |
| `sku` | `sku` | List<Long> |  | 在Ozon系统中的商品标识符 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricesstocks.V2GetProductInfoStocksByWarehouseFbsResponseV2`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 更新价格

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/import/prices` |
| OperationId | `ProductAPI_ImportProductsPrices` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.ProductImportProductsPricesRequest request = io.github.syttz.ozon4j.model.pricesstocks.ProductImportProductsPricesRequest.builder()
        .prices(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricesstocks.ProductImportProductsPricesResponse response = client.seller().pricesStocksAPIApi().importProductsPrices(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.ProductImportProductsPricesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `prices` | `prices` | List<io.github.syttz.ozon4j.model.pricesstocks.ProductImportProductsPricesRequestPrice> |  | 商品价格信息. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricesstocks.ProductImportProductsPricesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 最低价格的相关性计时器更新

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/action/timer/update` |
| OperationId | `ProductAPI_ActionTimerUpdate` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.V1ProductActionTimerUpdateRequest request = io.github.syttz.ozon4j.model.pricesstocks.V1ProductActionTimerUpdateRequest.builder()
        .product_ids(List.of())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().pricesStocksAPIApi().actionTimerUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.V1ProductActionTimerUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `product_ids` | `product_ids` | List<Long> |  | 标识符名单在 Ozon 系统中的商品标识符名单 |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获得已设置的计时器状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/action/timer/status` |
| OperationId | `ProductAPI_ActionTimerStatus` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.V1ProductActionTimerStatusRequest request = io.github.syttz.ozon4j.model.pricesstocks.V1ProductActionTimerStatusRequest.builder()
        .product_ids("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricesstocks.V1ProductActionTimerStatusResponse response = client.seller().pricesStocksAPIApi().actionTimerStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.V1ProductActionTimerStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `product_ids` | `product_ids` | List<Long> |  | 标识符名单在 Ozon 系统中的商品标识符名单 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricesstocks.V1ProductActionTimerStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取商品价格信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v5/product/info/prices` |
| OperationId | `ProductAPI_GetProductInfoPrices` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.Productv5GetProductInfoPricesV5Request request = io.github.syttz.ozon4j.model.pricesstocks.Productv5GetProductInfoPricesV5Request.builder()
        .cursor("示例值")
        .filter(Productv5Filter.builder().build())
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricesstocks.Productv5GetProductInfoPricesV5Response response = client.seller().pricesStocksAPIApi().getProductInfoPrices(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.Productv5GetProductInfoPricesV5Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.pricesstocks.Productv5Filter | 是 |  |
| `limit` | `limit` | Integer | 是 | 页面上的值数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricesstocks.Productv5GetProductInfoPricesV5Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 了解价格估值和价格估值商品的 SKU 基本商品信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/info/discounted` |
| OperationId | `ProductAPI_GetProductInfoDiscounted` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.V1GetProductInfoDiscountedRequest request = io.github.syttz.ozon4j.model.pricesstocks.V1GetProductInfoDiscountedRequest.builder()
        .discounted_skus("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricesstocks.V1GetProductInfoDiscountedResponse response = client.seller().pricesStocksAPIApi().getProductInfoDiscounted(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.V1GetProductInfoDiscountedRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `discounted_skus` | `discounted_skus` | List<Long> | 是 | 价值商品的 SKU 列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricesstocks.V1GetProductInfoDiscountedResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 设定价格价格的商品的折扣

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/product/update/discount` |
| OperationId | `ProductAPI_ProductUpdateDiscount` |
| 服务 | `Prices&StocksAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.pricesstocks.V1ProductUpdateDiscountRequest request = io.github.syttz.ozon4j.model.pricesstocks.V1ProductUpdateDiscountRequest.builder()
        .discount(123L)
        .product_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.pricesstocks.V1ProductUpdateDiscountResponse response = client.seller().pricesStocksAPIApi().productUpdateDiscount(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.pricesstocks.V1ProductUpdateDiscountRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `discount` | `discount` | Integer | 是 | 折扣量:从3到99%. |
| `product_id` | `product_id` | Long | 是 | 产品标识符在Ozon系统中  `product_id`. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.pricesstocks.V1ProductUpdateDiscountResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

