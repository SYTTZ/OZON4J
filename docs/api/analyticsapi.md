# AnalyticsAPI（分析报表）

> 分析报表：该服务共 **3** 个接口。
> Java 访问器：`client.seller().analyticsAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v2/analytics/stock_on_warehouses`](#剩余和商品报表) | 剩余和商品报表 |
| `POST` | [`/v1/analytics/turnover/stocks`](#商品的收获性) | 商品的收获性 |
| `POST` | [`/v1/analytics/stocks`](#获取剩余分析) | 获取剩余分析 |

---

## 剩余和商品报表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/analytics/stock_on_warehouses` |
| OperationId | `AnalyticsAPI_AnalyticsGetStockOnWarehousesV2` |
| 服务 | `AnalyticsAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.analyticsapi.AnalyticsStockOnWarehouseRequest request = io.github.syttz.ozon4j.model.analyticsapi.AnalyticsStockOnWarehouseRequest.builder()
        .limit(123L)
        .offset(123L)
        .warehouse_type(AnalyticsGetStockOnWarehousesRequestWarehouseType.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.analyticsapi.AnalyticsStockOnWarehouseResponse response = client.seller().analyticsAPIApi().analyticsGetStockOnWarehousesV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.analyticsapi.AnalyticsStockOnWarehouseRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `limit` | `limit` | Long | 是 | 页面上的答案数量. |
| `offset` | `offset` | Long |  | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |
| `warehouse_type` | `warehouse_type` | io.github.syttz.ozon4j.model.analyticsapi.AnalyticsGetStockOnWarehousesRequestWarehouseType |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.analyticsapi.AnalyticsStockOnWarehouseResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 商品的收获性

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/analytics/turnover/stocks` |
| OperationId | `AnalyticsAPI_StocksTurnover` |
| 服务 | `AnalyticsAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsTurnoverStocksRequest request = io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsTurnoverStocksRequest.builder()
        .limit(123L)
        .offset(123L)
        .sku(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsTurnoverStocksResponse response = client.seller().analyticsAPIApi().stocksTurnover(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsTurnoverStocksRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `limit` | `limit` | Integer |  | 答案中的数值. |
| `offset` | `offset` | Integer |  | 答案中被遗漏的元素数量.例如,如果是`offset = 10`,答案将从找到的第11个元素开始. |
| `sku` | `sku` | List<Long> |  | 在Ozon系统中的商品标识符 |

### 响应

返回类型：`io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsTurnoverStocksResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取剩余分析

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/analytics/stocks` |
| OperationId | `AnalyticsAPI_AnalyticsStocks` |
| 服务 | `AnalyticsAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksRequest request = io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksRequest.builder()
        .cluster_ids(List.of())
        .item_tags(List.of())
        .macrolocal_cluster_ids(List.of())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksResponse response = client.seller().analyticsAPIApi().analyticsStocks(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cluster_ids` | `cluster_ids` | List<Long> |  | 通过 [/v1/cluster/list] (#operation/SupplyDraftAPI_DraftClusterList) 获取这些标识符. |
| `item_tags` | `item_tags` | List<io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksRequestItemtagsItem> |  | 商品标签过器: - `ITEM_ATTRIBUTE_NONE` 没有标签; - `ECONOM` 经济商品; - `NOVEL` 新品; - `DISCOUNT` 值货; - `FBS_RETURN` 回归FBS的商品; - `SUP... |
| `macrolocal_cluster_ids` | `macrolocal_cluster_ids` | List<Long> |  | 选一个宏区块链集群标识符. 标识符可以通过 `macrolocal_cluster_ids` 方法 [/v1/cluster/list] (#operation/SupplyDraftAPI_DraftClusterList) 或通过... |
| `placement_zone` | `placement_zone` | List<io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksRequestPlacementzoneItem> |  | 产品的位置: - `PLACEMENT_ZONE_NONE` 未表示; - `CLOSED_ZONE` 封闭; - `DANGEROUS_GOOD` 危险产品; - `PRODUCTS_PLUS_17` 产品; - `SORT` 分类... |
| `skus` | `skus` | List<Long> | 是 | 在Ozon  SKU系统中的商品标识器过器. |
| `turnover_grades` | `turnover_grades` | List<io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksRequestTurnovergradesItem> |  | 商品流动性状态过器: - `TURNOVER_GRADE_NONE` 没有流动性状态. - `DEFICIT`  短缺. 商品剩余量足以28天. - `POPULAR` 非常受欢迎. 商品剩余量足以2856天. - `ACTUAL` ... |
| `unmarked_stocks_only` | `unmarked_stocks_only` | Boolean |  | 要只有需要标记的商品才能获得，请传 `true` |
| `warehouse_ids` | `warehouse_ids` | List<Long> |  | 通过 [/v1/warehouse/list]#operation/WarehouseAPI_WarehouseList来获取标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

