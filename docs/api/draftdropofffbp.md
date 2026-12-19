# DraftDropOffFBP（FBP Drop-off 草稿）

> FBP Drop-off 草稿：该服务共 **8** 个接口。
> Java 访问器：`client.seller().draftDropOffFBPApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/fbp/draft/drop-off/create`](#创建一个图案-送到下降点) | 创建一个图案,送到下降点 |
| `POST` | [`/v1/fbp/draft/drop-off/delete`](#删除到达下降点的图案) | 删除到达下降点的图案 |
| `POST` | [`/v1/fbp/draft/drop-off/dlv/edit`](#删除输送细节-以下载图) | 删除输送细节,以下载图 |
| `POST` | [`/v1/fbp/draft/drop-off/registrate`](#将图案转换为现行供应) | 将图案转换为现行供应 |
| `POST` | [`/v1/fbp/draft/drop-off/province/list`](#获取省份名单) | 获取省份名单 |
| `POST` | [`/v1/fbp/draft/drop-off/point/list`](#获取省份的停机点列表) | 获取省份的停机点列表 |
| `POST` | [`/v1/fbp/draft/drop-off/point/timetable`](#获取点的工作日程) | 获取点的工作日程 |
| `POST` | [`/v1/fbp/draft/drop-off/product/validate`](#查看合伙人仓库可以接受的商品列表) | 查看合伙人仓库可以接受的商品列表 |

---

## 创建一个图案,送到下降点

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/drop-off/create` |
| OperationId | `FbpDraftDropOffCreate` |
| 服务 | `DraftDropOffFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateRequest request = io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateRequest.builder()
        .bundle_id("示例值")
        .delivery_details(V1FbpDraftDropOffCreateRequestDeliveryDetails.builder().build())
        .package_units_count(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateResponse response = client.seller().draftDropOffFBPApi().fbpDraftDropOffCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `bundle_id` | `bundle_id` | String | 是 | 商品的认证清单的标识符. |
| `delivery_details` | `delivery_details` | io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateRequestDeliveryDetails | 是 |  |
| `package_units_count` | `package_units_count` | Integer | 是 | 货物量. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 卖家的仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除到达下降点的图案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/drop-off/delete` |
| OperationId | `FbpDraftDropOffDelete` |
| 服务 | `DraftDropOffFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteRequest request = io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteResponse response = client.seller().draftDropOffFBPApi().fbpDraftDropOffDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供应申请的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除输送细节,以下载图

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/drop-off/dlv/edit` |
| OperationId | `FbpDraftDropOffDlvEdit` |
| 服务 | `DraftDropOffFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditRequest request = io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditRequest.builder()
        .drop_off_date("示例值")
        .drop_off_point_id(123L)
        .drop_off_province_uuid("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditResponse response = client.seller().draftDropOffFBPApi().fbpDraftDropOffDlvEdit(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `drop_off_date` | `drop_off_date` | String | 是 | 交货日期. |
| `drop_off_point_id` | `drop_off_point_id` | Long | 是 | 停机点的标识符. |
| `drop_off_province_uuid` | `drop_off_province_uuid` | String | 是 | 唯一的省份标识符. |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供应申请的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 将图案转换为现行供应

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/drop-off/registrate` |
| OperationId | `FbpDraftDropOffRegistrate` |
| 服务 | `DraftDropOffFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateRequest request = io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateRequest.builder()
        .row_version(123L)
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateResponse response = client.seller().draftDropOffFBPApi().fbpDraftDropOffRegistrate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供应申请的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取省份名单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/drop-off/province/list` |
| OperationId | `FbpDraftDropOffProvinceList` |
| 服务 | `DraftDropOffFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListRequest request = io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListRequest.builder()
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListResponse response = client.seller().draftDropOffFBPApi().fbpDraftDropOffProvinceList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取省份的停机点列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/drop-off/point/list` |
| OperationId | `FbpDraftDropOffPointList` |
| 服务 | `DraftDropOffFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListRequest request = io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListRequest.builder()
        .next_page_number(123L)
        .page_size(123L)
        .province_uuid("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListResponse response = client.seller().draftDropOffFBPApi().fbpDraftDropOffPointList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `next_page_number` | `next_page_number` | Integer |  | 下一个页面号码. |
| `page_size` | `page_size` | Integer | 是 | 页面上的元素数量. |
| `province_uuid` | `province_uuid` | String | 是 | 唯一的省份标识符. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取点的工作日程

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/drop-off/point/timetable` |
| OperationId | `FbpDraftDropOffPointTimetable` |
| 服务 | `DraftDropOffFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableRequest request = io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableRequest.builder()
        .drop_off_point_id(123L)
        .province_uuid("示例值")
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableResponse response = client.seller().draftDropOffFBPApi().fbpDraftDropOffPointTimetable(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `drop_off_point_id` | `drop_off_point_id` | Long | 是 | 停机点的标识符. |
| `province_uuid` | `province_uuid` | String | 是 | 唯一的省份标识符. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 查看合伙人仓库可以接受的商品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/drop-off/product/validate` |
| OperationId | `FbpDraftDropOffProductValidate` |
| 服务 | `DraftDropOffFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateRequest request = io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateRequest.builder()
        .skus(List.of())
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateResponse response = client.seller().draftDropOffFBPApi().fbpDraftDropOffProductValidate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateRequestSkuItem> | 是 | 在Ozon系统中的商品标识符 |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

