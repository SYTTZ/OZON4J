# PolygonAPI（配送范围（多边形））

> 配送范围（多边形）：该服务共 **7** 个接口。
> Java 访问器：`client.seller().polygonAPIApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/polygon/create`](#建立一个送货场) | 建立一个送货场 |
| `POST` | [`/v1/polygon/bind`](#联系送货方式与送货场) | 联系送货方式与送货场 |
| `POST` | [`/v2/polygon/bind`](#将运输方式与试验场联系起来) | 将运输方式与试验场联系起来 |
| `POST` | [`/v1/polygon/delete`](#从运输区删除试验场) | 从运输区删除试验场 |
| `POST` | [`/v1/polygon/list`](#获取出货方式的已设置的试验场名单) | 获取出货方式的已设置的试验场名单 |
| `POST` | [`/v1/polygon/time/coordinates/update`](#更新送货场的坐标) | 更新送货场的坐标 |
| `POST` | [`/v1/polygon/time/set`](#设定新时间在试验室送货) | 设定新时间在试验室送货 |

---

## 建立一个送货场

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/polygon/create` |
| OperationId | `PolygonAPI_CreatePolygon` |
| 服务 | `PolygonAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonCreateRequest request = io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonCreateRequest.builder()
        .coordinates("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonCreateResponse response = client.seller().polygonAPIApi().createPolygon(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `coordinates` | `coordinates` | String | 是 | 交货场的坐标是`[[[lat long]]]`格式. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 联系送货方式与送货场

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/polygon/bind` |
| OperationId | `PolygonAPI_BindPolygon` |
| 服务 | `PolygonAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonBindRequest request = io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonBindRequest.builder()
        .delivery_method_id(123L)
        .polygons(List.of())
        .warehouse_location(PolygonBindRequestwhlocation.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.polygonapi.Polygonv1Empty response = client.seller().polygonAPIApi().bindPolygon(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonBindRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `delivery_method_id` | `delivery_method_id` | Integer | 是 | 交货方式的标识符. |
| `polygons` | `polygons` | List<io.github.syttz.ozon4j.model.polygonapi.PolygonBindRequestpolygon> | 是 | 列出了场地. |
| `warehouse_location` | `warehouse_location` | io.github.syttz.ozon4j.model.polygonapi.PolygonBindRequestwhlocation | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.polygonapi.Polygonv1Empty`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 将运输方式与试验场联系起来

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/polygon/bind` |
| OperationId | `PolygonBind` |
| 服务 | `PolygonAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.polygonapi.V2PolygonBindRequest request = io.github.syttz.ozon4j.model.polygonapi.V2PolygonBindRequest.builder()
        .delivery_method_id(123L)
        .polygon_id(123L)
        .time(V2PolygonBindRequestTime.N15)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().polygonAPIApi().polygonBind(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.polygonapi.V2PolygonBindRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `delivery_method_id` | `delivery_method_id` | Long | 是 | 交货方式的标识符. |
| `polygon_id` | `polygon_id` | Long | 是 | 标识别站点. |
| `time` | `time` | io.github.syttz.ozon4j.model.polygonapi.V2PolygonBindRequestTime | 是 | 交货时间几分钟. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 从运输区删除试验场

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/polygon/delete` |
| OperationId | `PolygonDelete` |
| 服务 | `PolygonAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.polygonapi.V1PolygonDeleteRequest request = io.github.syttz.ozon4j.model.polygonapi.V1PolygonDeleteRequest.builder()
        .delivery_method_id(123L)
        .polygon_id(123L)
        .warehouse_id(123L)
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().polygonAPIApi().polygonDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.polygonapi.V1PolygonDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `delivery_method_id` | `delivery_method_id` | Long | 是 | 交货方式的标识符. |
| `polygon_id` | `polygon_id` | Long | 是 | 标识别站点. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取出货方式的已设置的试验场名单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/polygon/list` |
| OperationId | `PolygonList` |
| 服务 | `PolygonAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.polygonapi.V1PolygonListRequest request = io.github.syttz.ozon4j.model.polygonapi.V1PolygonListRequest.builder()
        .delivery_method_id(123L)
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.polygonapi.V1PolygonListResponse response = client.seller().polygonAPIApi().polygonList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.polygonapi.V1PolygonListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `delivery_method_id` | `delivery_method_id` | Long | 是 | 交货方式的标识符. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.polygonapi.V1PolygonListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新送货场的坐标

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/polygon/time/coordinates/update` |
| OperationId | `PolygonTimeCoordinatesUpdate` |
| 服务 | `PolygonAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.polygonapi.V1PolygonTimeCoordinatesUpdateRequest request = io.github.syttz.ozon4j.model.polygonapi.V1PolygonTimeCoordinatesUpdateRequest.builder()
        .coordinates("示例值")
        .delivery_method_id(123L)
        .polygon_id(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().polygonAPIApi().polygonTimeCoordinatesUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.polygonapi.V1PolygonTimeCoordinatesUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `coordinates` | `coordinates` | String | 是 | 交货场的新坐标是`[[[lat,long],[lat,long]]]`. |
| `delivery_method_id` | `delivery_method_id` | Long | 是 | 交货方式的标识符. |
| `polygon_id` | `polygon_id` | Long | 是 | 标识别站点. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 设定新时间在试验室送货

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/polygon/time/set` |
| OperationId | `PolygonTimeSet` |
| 服务 | `PolygonAPI` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.polygonapi.V1PolygonTimeSetRequest request = io.github.syttz.ozon4j.model.polygonapi.V1PolygonTimeSetRequest.builder()
        .current_time(V1PolygonTimeSetRequestCurrenttime.N15)
        .delivery_method_id(123L)
        .new_time(V1PolygonTimeSetRequestNewtime.N15)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().polygonAPIApi().polygonTimeSet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.polygonapi.V1PolygonTimeSetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `current_time` | `current_time` | io.github.syttz.ozon4j.model.polygonapi.V1PolygonTimeSetRequestCurrenttime | 是 | 现在的交货时间是几分钟. |
| `delivery_method_id` | `delivery_method_id` | Long | 是 | 交货方式的标识符. |
| `new_time` | `new_time` | io.github.syttz.ozon4j.model.polygonapi.V1PolygonTimeSetRequestNewtime | 是 | 新的交货时间将在几分钟内. |
| `polygon_id` | `polygon_id` | Long | 是 | 标识别站点. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

