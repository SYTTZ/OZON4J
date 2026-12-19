# DeliveryFBS（FBS 发货单）

> FBS 发货单：该服务共 **29** 个接口。
> Java 访问器：`client.seller().deliveryFBSApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/carriage/create`](#创建出货) | 创建出货 |
| `POST` | [`/v1/carriage/approve`](#确认发货) | 确认发货 |
| `POST` | [`/v1/carriage/set-postings`](#转载组件的变化) | 转载组件的变化 |
| `POST` | [`/v1/carriage/cancel`](#删除发货) | 删除发货 |
| `POST` | [`/v1/carriage/delivery/list`](#送货和发货方式列表) | 送货和发货方式列表 |
| `POST` | [`/v2/carriage/delivery/list`](#送货和发货方式列表) | 送货和发货方式列表 |
| `POST` | [`/v2/posting/fbs/act/create`](#确认发货和创建文件) | 确认发货和创建文件 |
| `POST` | [`/v1/posting/carriage-available/list`](#可用的运输列表) | 可用的运输列表 |
| `POST` | [`/v1/carriage/get`](#运输的信息) | 运输的信息 |
| `POST` | [`/v1/carriage/courier-contact/set`](#添加或更新卖家的邮寄联系方式) | 添加或更新卖家的邮寄联系方式 |
| `POST` | [`/v1/carriage/courier-contact/get`](#获取卖家的联系方式) | 获取卖家的联系方式 |
| `POST` | [`/v1/posting/fbs/split`](#单单分为没有装配的发货) | 单单分为没有装配的发货 |
| `POST` | [`/v2/posting/fbs/act/get-postings`](#文件中的发送列表) | 文件中的发送列表 |
| `POST` | [`/v2/posting/fbs/act/get-container-labels`](#货物位置的标签) | 货物位置的标签 |
| `POST` | [`/v2/posting/fbs/act/get-barcode`](#发送的行程码) | 发送的行程码 |
| `POST` | [`/v2/posting/fbs/act/get-barcode/text`](#发送的条码值) | 发送的条码值 |
| `POST` | [`/v2/posting/fbs/digital/act/check-status`](#按形成的状态) | 按形成的状态 |
| `POST` | [`/v2/posting/fbs/act/get-pdf`](#获取文件中的pdf) | 获取文件中的PDF |
| `POST` | [`/v1/carriage/act-discrepancy/pdf`](#获得fbs发货差异的证明) | 获得FBS发货差异的证明 |
| `POST` | [`/v2/posting/fbs/act/list`](#发货行为列表) | 发货行为列表 |
| `POST` | [`/v2/posting/fbs/digital/act/get-pdf`](#获取运输的发货单) | 获取运输的发货单 |
| `POST` | [`/v2/posting/fbs/act/check-status`](#发货的状态和文件) | 发货的状态和文件 |
| `POST` | [`/v1/posting/fbs/traceable/split`](#分开可追踪的货物) | 分开可追踪的货物 |
| `POST` | [`/v1/posting/fbs/product/traceable/attribute`](#获取跟踪商品未填写的属性列表) | 获取跟踪商品未填写的属性列表 |
| `POST` | [`/v1/carriage/ettn/status`](#在fbs追踪的运输中获得电子ttn检查状态) | 在FBS追踪的运输中获得电子TTN检查状态 |
| `POST` | [`/v1/assembly/carriage/posting/list`](#获取发货列表) | 获取发货列表 |
| `POST` | [`/v1/assembly/carriage/product/list`](#获取出货物清单) | 获取出货物清单 |
| `POST` | [`/v1/assembly/fbs/posting/list`](#获取发送列表) | 获取发送列表 |
| `POST` | [`/v1/assembly/fbs/product/list`](#获取出货物清单) | 获取出货物清单 |

---

## 创建出货

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/create` |
| OperationId | `CarriageAPI_CarriageCreate` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCreateRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCreateRequest.builder()
        .all_blr_traceable(true)
        .delivery_method_id(123L)
        .departure_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCreateResponse response = client.seller().deliveryFBSApi().carriageCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `all_blr_traceable` | `all_blr_traceable` | Boolean |  | 如果需要建立一个可追踪货物的货物，则为 `true` |
| `delivery_method_id` | `delivery_method_id` | Long |  | 交货方式的标识符. |
| `departure_date` | `departure_date` | OffsetDateTime |  | 发货日期. 默认的时间是当前日期. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 确认发货

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/approve` |
| OperationId | `CarriageAPI_CarriageApprove` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageApproveRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageApproveRequest.builder()
        .carriage_id(123L)
        .containers_count(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageApproveResponse response = client.seller().deliveryFBSApi().carriageApprove(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageApproveRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `carriage_id` | `carriage_id` | Long | 是 | 运输标识符. |
| `containers_count` | `containers_count` | Integer |  | 货运接口数量. 如果您连接到信托接口,请使用这个设置,然后通过信托接口发货. 如果您没有连接到信托接口,请错过这个设置. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageApproveResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 转载组件的变化

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/set-postings` |
| OperationId | `CarriageAPI_SetPostings` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1SetPostingsRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1SetPostingsRequest.builder()
        .carriage_id(123L)
        .posting_numbers(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1SetPostingsResponse response = client.seller().deliveryFBSApi().setPostings(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1SetPostingsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `carriage_id` | `carriage_id` | Long | 是 | 运输标识符. |
| `posting_numbers` | `posting_numbers` | List<String> | 是 | 现在的发货列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1SetPostingsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 删除发货

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/cancel` |
| OperationId | `CarriageAPI_CarriageCancel` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCancelRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCancelRequest.builder()
        .carriage_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCancelResponse response = client.seller().deliveryFBSApi().carriageCancel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCancelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `carriage_id` | `carriage_id` | Long | 是 | 运输标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCancelResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 送货和发货方式列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/delivery/list` |
| OperationId | `CarriageAPI_CarriageDeliveryList` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageDeliveryListRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageDeliveryListRequest.builder()
        .delivery_method_id(123L)
        .departure_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageDeliveryListResponse response = client.seller().deliveryFBSApi().carriageDeliveryList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageDeliveryListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `delivery_method_id` | `delivery_method_id` | Long |  | 交货方式的标识符. |
| `departure_date` | `departure_date` | OffsetDateTime |  | 发货日期. 默认的时间是当前日期. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageDeliveryListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 送货和发货方式列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/carriage/delivery/list` |
| OperationId | `CarriageAPI_CarriageDeliveryListV2` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V2CarriageDeliveryListV2Request request = io.github.syttz.ozon4j.model.deliveryfbs.V2CarriageDeliveryListV2Request.builder()
        .cursor("示例值")
        .filter(CarriageDeliveryListV2RequestFilter.builder().build())
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V2CarriageDeliveryListV2Response response = client.seller().deliveryFBSApi().carriageDeliveryListV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V2CarriageDeliveryListV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.deliveryfbs.CarriageDeliveryListV2RequestFilter |  |  |
| `limit` | `limit` | Long | 是 | 页面上的值数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V2CarriageDeliveryListV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 确认发货和创建文件

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/act/create` |
| OperationId | `PostingAPI_PostingFBSActCreate` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCreateRequest request = io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCreateRequest.builder()
        .containers_count(123L)
        .delivery_method_id(123L)
        .departure_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCreateResponse response = client.seller().deliveryFBSApi().postingFBSActCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `containers_count` | `containers_count` | Integer |  | 货物接收的数量. 如果您连接到信托接收,请使用这个设置,如果您在信托接收站上运送订单. |
| `delivery_method_id` | `delivery_method_id` | Long | 是 | 对于 realFBS存储器,使用 [/v2/delivery-method/list]#operation/WarehouseAPI_DeliveryMethodListV2) 来获取. |
| `departure_date` | `departure_date` | OffsetDateTime |  | 运输日期. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 可用的运输列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/carriage-available/list` |
| OperationId | `PostingAPI_GetCarriageAvailableList` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.Postingv1GetCarriageAvailableListRequest request = io.github.syttz.ozon4j.model.deliveryfbs.Postingv1GetCarriageAvailableListRequest.builder()
        .delivery_method_id(123L)
        .departure_date(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.Postingv1GetCarriageAvailableListResponse response = client.seller().deliveryFBSApi().getCarriageAvailableList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.Postingv1GetCarriageAvailableListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `delivery_method_id` | `delivery_method_id` | Long | 是 | 通过 [/v2/delivery-method/list](#operation/WarehouseAPI_DeliveryMethodListV2) 获取. |
| `departure_date` | `departure_date` | OffsetDateTime |  | 发货日期. 默认的时间是当前日期. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.Postingv1GetCarriageAvailableListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 运输的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/get` |
| OperationId | `CarriageGet` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.CarriageCarriageGetRequest request = io.github.syttz.ozon4j.model.deliveryfbs.CarriageCarriageGetRequest.builder()
        .carriage_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.CarriageCarriageGetResponse response = client.seller().deliveryFBSApi().carriageGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.CarriageCarriageGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `carriage_id` | `carriage_id` | Long | 是 | 运输的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.CarriageCarriageGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 添加或更新卖家的邮寄联系方式

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/courier-contact/set` |
| OperationId | `CarriageCourierContactSet` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCourierContactSetRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCourierContactSetRequest.builder()
        .carriage_id(123L)
        .phone("示例值")
        .wechat_nickname("示例值")
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().deliveryFBSApi().carriageCourierContactSet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCourierContactSetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `carriage_id` | `carriage_id` | Long | 是 | 运输的标识符. |
| `phone` | `phone` | String | 是 | 这就是卖家的电话. |
| `wechat_nickname` | `wechat_nickname` | String |  | 微信是卖家的. |
| `comment` | `comment` | String |  | 给快递员留言. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取卖家的联系方式

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/courier-contact/get` |
| OperationId | `CarriageCourierContactGet` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCourierContactGetRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCourierContactGetRequest.builder()
        .carriage_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCourierContactGetResponse response = client.seller().deliveryFBSApi().carriageCourierContactGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCourierContactGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `carriage_id` | `carriage_id` | Long | 是 | 运输的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCourierContactGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 单单分为没有装配的发货

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbs/split` |
| OperationId | `FbsSplit` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsSplitResponse response = client.seller().deliveryFBSApi().fbsSplit();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsSplitResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 文件中的发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/act/get-postings` |
| OperationId | `PostingAPI_ActPostingList` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActGetPostingsRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActGetPostingsRequest.builder()
        .id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActGetPostingsResponse response = client.seller().deliveryFBSApi().actPostingList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActGetPostingsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `id` | `id` | Long | 是 | 文件标识符. 通过 [/v2/posting/fbs/act/list] (#operation/PostingAPI_FbsActList) 或 [/v1/carriage/create] (#operation/CarriageA... |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActGetPostingsResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 货物位置的标签

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/act/get-container-labels` |
| OperationId | `PostingAPI_PostingFBSActGetContainerLabels` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActGetContainerLabelsRequest request = io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActGetContainerLabelsRequest.builder()
        .id(123L)
        .build();

// 3) 调用
String（Base64） response = client.seller().deliveryFBSApi().postingFBSActGetContainerLabels(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActGetContainerLabelsRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `id` | `id` | Long | 是 | 运输标识符来自 [/v1/carriage/create](#operation/CarriageAPI_CarriageCreate). |

### 响应

返回类型：`String（Base64）`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 发送的行程码

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/act/get-barcode` |
| OperationId | `PostingAPI_PostingFBSGetBarcode` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeRequest.builder()
        .id(123L)
        .build();

// 3) 调用
String（Base64） response = client.seller().deliveryFBSApi().postingFBSGetBarcode(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `id` | `id` | Long | 是 | 运输的标识符. |

### 响应

返回类型：`String（Base64）`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 发送的条码值

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/act/get-barcode/text` |
| OperationId | `PostingAPI_PostingFBSGetBarcodeText` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeRequest.builder()
        .id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeTextResponse response = client.seller().deliveryFBSApi().postingFBSGetBarcodeText(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `id` | `id` | Long | 是 | 运输的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeTextResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 按形成的状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/digital/act/check-status` |
| OperationId | `PostingAPI_PostingFBSDigitalActCheckStatus` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSDigitalActCheckStatusRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSDigitalActCheckStatusRequest.builder()
        .id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSDigitalActCheckStatusResponse response = client.seller().deliveryFBSApi().postingFBSDigitalActCheckStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSDigitalActCheckStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `id` | `id` | Long | 是 | 文件组件号码 (也是运输标识符) 从 [POST /v2/posting/fbs/act/create]#operation/PostingAPI_PostingFBSActCreate) 方法. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSDigitalActCheckStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取文件中的PDF

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/act/get-pdf` |
| OperationId | `PostingAPI_PostingFBSGetAct` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSGetActRequest request = io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSGetActRequest.builder()
        .id(123L)
        .build();

// 3) 调用
String（Base64） response = client.seller().deliveryFBSApi().postingFBSGetAct(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSGetActRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `id` | `id` | Long | 是 | 文件组件号码 (也是运输标识符) 从方法 [/v2/posting/fbs/act/create] (或 [/v1/carriage/create]) 运行/运行API_运输创建) |

### 响应

返回类型：`String（Base64）`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获得FBS发货差异的证明

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/act-discrepancy/pdf` |
| OperationId | `CarriageActDiscrepancyPDF` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageActDiscrepancyPDFRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageActDiscrepancyPDFRequest.builder()
        .carriage_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageActDiscrepancyPDFResponse response = client.seller().deliveryFBSApi().carriageActDiscrepancyPDF(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageActDiscrepancyPDFRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `carriage_id` | `carriage_id` | Long | 是 | 运输标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageActDiscrepancyPDFResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 发货行为列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/act/list` |
| OperationId | `PostingAPI_FbsActList` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActListRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActListRequest.builder()
        .filter(V2PostingFBSActListFilter.builder().build())
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActListResponse response = client.seller().deliveryFBSApi().fbsActList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActListFilter |  |  |
| `limit` | `limit` | Long | 是 | 答案的最大数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取运输的发货单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/digital/act/get-pdf` |
| OperationId | `PostingAPI_PostingFBSGetDigitalAct` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetDigitalActRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetDigitalActRequest.builder()
        .id(123L)
        .doc_type("示例值")
        .build();

// 3) 调用
String（Base64） response = client.seller().deliveryFBSApi().postingFBSGetDigitalAct(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetDigitalActRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `id` | `id` | Long | 是 | 文件组件号码 (也是运输标识符) 从 [POST /v2/posting/fbs/act/create]#operation/PostingAPI_PostingFBSActCreate) 方法. |
| `doc_type` | `doc_type` | Object |  | 电子文件类型: - `act_of_acceptance` 出货表, - `act_of_mismatch` 差异证明, - `act_of_excess` 剩余证明, - `waybill` 交通上证明. |

### 响应

返回类型：`String（Base64）`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 发货的状态和文件

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/posting/fbs/act/check-status` |
| OperationId | `PostingAPI_PostingFBSActCheckStatus` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCheckStatusRequest request = io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCheckStatusRequest.builder()
        .id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCheckStatusResponse response = client.seller().deliveryFBSApi().postingFBSActCheckStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCheckStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `id` | `id` | Long | 是 | 文件组件号码 (也是运输标识符) 从 [POST /v2/posting/fbs/act/create]#operation/PostingAPI_PostingFBSActCreate) 方法. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCheckStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 分开可追踪的货物

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbs/traceable/split` |
| OperationId | `PostingFbsTraceableSplit` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsTraceableSplitRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsTraceableSplitRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsTraceableSplitResponse response = client.seller().deliveryFBSApi().postingFbsTraceableSplit(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsTraceableSplitRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsTraceableSplitResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取跟踪商品未填写的属性列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/posting/fbs/product/traceable/attribute` |
| OperationId | `PostingFbsProductTraceableAttribute` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsProductTraceableAttributeRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsProductTraceableAttributeRequest.builder()
        .posting_number("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsProductTraceableAttributeResponse response = client.seller().deliveryFBSApi().postingFbsProductTraceableAttribute(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsProductTraceableAttributeRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `posting_number` | `posting_number` | String | 是 | 发货单号. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsProductTraceableAttributeResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 在FBS追踪的运输中获得电子TTN检查状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/carriage/ettn/status` |
| OperationId | `CarriageEttnStatus` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageEttnStatusRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageEttnStatusRequest.builder()
        .carriage_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageEttnStatusResponse response = client.seller().deliveryFBSApi().carriageEttnStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageEttnStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `carriage_id` | `carriage_id` | Long | 是 | 运输的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageEttnStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取发货列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/assembly/carriage/posting/list` |
| OperationId | `AssemblyCarriagePostingList` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriagePostingListRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriagePostingListRequest.builder()
        .cursor("示例值")
        .filter(V1AssemblyCarriagePostingListRequestFilter.builder().build())
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriagePostingListResponse response = client.seller().deliveryFBSApi().assemblyCarriagePostingList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriagePostingListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriagePostingListRequestFilter | 是 |  |
| `limit` | `limit` | Long | 是 | 页面上的值数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriagePostingListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取出货物清单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/assembly/carriage/product/list` |
| OperationId | `AssemblyCarriageProductList` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriageProductListRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriageProductListRequest.builder()
        .cursor("示例值")
        .filter(V1AssemblyCarriageProductListRequestFilter.builder().build())
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriageProductListResponse response = client.seller().deliveryFBSApi().assemblyCarriageProductList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriageProductListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriageProductListRequestFilter | 是 |  |
| `limit` | `limit` | Long | 是 | 页面上的值数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriageProductListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取发送列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/assembly/fbs/posting/list` |
| OperationId | `AssemblyFbsPostingList` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListRequest.builder()
        .cursor("示例值")
        .filter(V1AssemblyFbsPostingListRequestFilter.builder().build())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListResponse response = client.seller().deliveryFBSApi().assemblyFbsPostingList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListRequestFilter | 是 |  |
| `limit` | `limit` | Long | 是 | 页面上的值数量. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListRequestSortDirEnum | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取出货物清单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/assembly/fbs/product/list` |
| OperationId | `AssemblyFbsProductList` |
| 服务 | `DeliveryFBS` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListRequest request = io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListRequest.builder()
        .filter(V1AssemblyFbsProductListRequestFilter.builder().build())
        .limit(123L)
        .offset(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListResponse response = client.seller().deliveryFBSApi().assemblyFbsProductList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter` | `filter` | io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListRequestFilter | 是 |  |
| `limit` | `limit` | Long | 是 | 页面上的值数量. |
| `offset` | `offset` | Long |  | 答案中被遗漏的元素数量.例如,如果是`offset = 10`,答案将从找到的元素11开始. |
| `sort_dir` | `sort_dir` | io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListRequestSortDirEnum |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

