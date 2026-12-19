# DraftDirectFBP（FBP 直发草稿）

> FBP 直发草稿：该服务共 **10** 个接口。
> Java 访问器：`client.seller().draftDirectFBPApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/fbp/draft/direct/seller-dlv/create`](#通过卖家的力量制作图案) | 通过卖家的力量制作图案 |
| `POST` | [`/v1/fbp/draft/direct/seller-dlv/edit`](#更新图中卖家的力量送货信息) | 更新图中卖家的力量送货信息 |
| `POST` | [`/v1/fbp/draft/direct/timeslot/edit`](#编辑时间表) | 编辑时间表 |
| `POST` | [`/v1/fbp/draft/direct/timeslot/get`](#获取时间段列表) | 获取时间段列表 |
| `POST` | [`/v1/fbp/draft/direct/create`](#没有说明出货方式的交付申请草案) | 没有说明出货方式的交付申请草案 |
| `POST` | [`/v1/fbp/draft/direct/delete`](#删除出货申请的图案) | 删除出货申请的图案 |
| `POST` | [`/v1/fbp/draft/direct/product/validate`](#查看合作伙伴仓库的商品列表) | 查看合作伙伴仓库的商品列表 |
| `POST` | [`/v1/fbp/draft/direct/registrate`](#将图案转换为现行供应) | 将图案转换为现行供应 |
| `POST` | [`/v1/fbp/draft/direct/tpl-dlv/create`](#制订第三方交通公司交付的申请草案) | 制订第三方交通公司交付的申请草案 |
| `POST` | [`/v1/fbp/draft/direct/tpl-dlv/edit`](#编辑出货的样本-以外部运输公司的出货方式) | 编辑出货的样本,以外部运输公司的出货方式 |

---

## 通过卖家的力量制作图案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/direct/seller-dlv/create` |
| OperationId | `FbpDraftDirectSellerDlvCreate` |
| 服务 | `DraftDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvCreateRequest request = io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvCreateRequest.builder()
        .bundle_id("示例值")
        .delivery_details(V1FbpDraftDirectSellerDlvCreateRequestDirectDetails.builder().build())
        .package_units_count(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvCreateResponse response = client.seller().draftDirectFBPApi().fbpDraftDirectSellerDlvCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `bundle_id` | `bundle_id` | String | 是 | 商品的认证清单的标识符. |
| `delivery_details` | `delivery_details` | io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvCreateRequestDirectDetails | 是 |  |
| `package_units_count` | `package_units_count` | Integer | 是 | 货物量. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 卖家的仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新图中卖家的力量送货信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/direct/seller-dlv/edit` |
| OperationId | `FbpDraftDirectSellerDlvEdit` |
| 服务 | `DraftDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvEditRequest request = io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvEditRequest.builder()
        .driver_name("示例值")
        .row_version(123L)
        .supply_id("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvEditResponse response = client.seller().draftDirectFBPApi().fbpDraftDirectSellerDlvEdit(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvEditRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `driver_name` | `driver_name` | String | 是 | 车手的身份. |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供应申请的标识符. |
| `vehicle_number` | `vehicle_number` | String | 是 | 这是车号. |
| `vehicle_type` | `vehicle_type` | String | 是 | 这是一辆车型. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvEditResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 编辑时间表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/direct/timeslot/edit` |
| OperationId | `FbpDraftDirectTimeslotEdit` |
| 服务 | `DraftDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTimeslotEditRequest request = io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTimeslotEditRequest.builder()
        .row_version(123L)
        .supply_id("示例值")
        .timeslot_start(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTimeslotEditResponse response = client.seller().draftDirectFBPApi().fbpDraftDirectTimeslotEdit(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTimeslotEditRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供应申请的标识符. |
| `timeslot_start` | `timeslot_start` | OffsetDateTime | 是 | 时间段开始. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTimeslotEditResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取时间段列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/direct/timeslot/get` |
| OperationId | `FbpDraftDirectGetTimeslot` |
| 服务 | `DraftDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectGetTimeslotRequest request = io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectGetTimeslotRequest.builder()
        .bundle_id("示例值")
        .interval_end(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .interval_start(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectGetTimeslotResponse response = client.seller().draftDirectFBPApi().fbpDraftDirectGetTimeslot(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectGetTimeslotRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `bundle_id` | `bundle_id` | String | 是 | 商品的认证清单的标识符. |
| `interval_end` | `interval_end` | OffsetDateTime | 是 | 时间段的时间段的结束日期. |
| `interval_start` | `interval_start` | OffsetDateTime | 是 | 时间段的开始日期. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 卖家的仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectGetTimeslotResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 没有说明出货方式的交付申请草案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/direct/create` |
| OperationId | `FbpDraftDirectCreate` |
| 服务 | `DraftDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectCreateRequest request = io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectCreateRequest.builder()
        .bundle_id("示例值")
        .delivery_details(V1FbpDraftDirectCreateRequestDirectDetails.builder().build())
        .package_units_count(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectCreateResponse response = client.seller().draftDirectFBPApi().fbpDraftDirectCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `bundle_id` | `bundle_id` | String | 是 | 验证商品清单的身份标识符. |
| `delivery_details` | `delivery_details` | io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectCreateRequestDirectDetails | 是 |  |
| `package_units_count` | `package_units_count` | Integer | 是 | 包装单位数量 |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除出货申请的图案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/direct/delete` |
| OperationId | `FbpDraftDirectDelete` |
| 服务 | `DraftDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectDeleteRequest request = io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectDeleteRequest.builder()
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectDeleteResponse response = client.seller().draftDirectFBPApi().fbpDraftDirectDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectDeleteResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 查看合作伙伴仓库的商品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/direct/product/validate` |
| OperationId | `FbpDraftDirectProductValidate` |
| 服务 | `DraftDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectProductValidateRequest request = io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectProductValidateRequest.builder()
        .skus(List.of())
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectProductValidateResponse response = client.seller().draftDirectFBPApi().fbpDraftDirectProductValidate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectProductValidateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `skus` | `skus` | List<io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectProductValidateRequestSkuItem> | 是 | 在Ozon系统中的商品标识符 |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectProductValidateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 将图案转换为现行供应

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/direct/registrate` |
| OperationId | `FbpDraftDirectRegistrate` |
| 服务 | `DraftDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectRegistrateRequest request = io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectRegistrateRequest.builder()
        .row_version(123L)
        .supply_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectRegistrateResponse response = client.seller().draftDirectFBPApi().fbpDraftDirectRegistrate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectRegistrateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectRegistrateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 制订第三方交通公司交付的申请草案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/direct/tpl-dlv/create` |
| OperationId | `FbpAPI_FbpDraftDirectTplDlvCreate` |
| 服务 | `DraftDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvCreateRequest request = io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvCreateRequest.builder()
        .bundle_id("示例值")
        .delivery_details(V1FbpDraftDirectTplDlvCreateRequestDirectDetails.builder().build())
        .package_units_count(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvCreateResponse response = client.seller().draftDirectFBPApi().fbpDraftDirectTplDlvCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `bundle_id` | `bundle_id` | String | 是 | 套件的标识符. |
| `delivery_details` | `delivery_details` | io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvCreateRequestDirectDetails | 是 |  |
| `package_units_count` | `package_units_count` | Integer | 是 | 货物量. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 编辑出货的样本,以外部运输公司的出货方式

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/fbp/draft/direct/tpl-dlv/edit` |
| OperationId | `FbpAPI_FbpDraftDirectTplDlvEdit` |
| 服务 | `DraftDirectFBP` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvEditRequest request = io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvEditRequest.builder()
        .row_version(123L)
        .supply_id("示例值")
        .tracking_number("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvEditResponse response = client.seller().draftDirectFBPApi().fbpDraftDirectTplDlvEdit(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvEditRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `row_version` | `row_version` | Long | 是 | 草稿的最新版本. |
| `supply_id` | `supply_id` | String | 是 | 供货单标识符. |
| `tracking_number` | `tracking_number` | String | 是 | 发货单号. |
| `transport_company_name` | `transport_company_name` | String | 是 | 交通公司的名称. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvEditResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

