# FboSupplyRequest（FBO 供货申请）

> FBO 供货申请：该服务共 **27** 个接口。
> Java 访问器：`client.seller().fboSupplyRequestApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/cluster/list`](#集团及其仓库的信息) | 集团及其仓库的信息 |
| `POST` | [`/v2/cluster/list`](#获取有关宏区集群的信息) | 获取有关宏区集群的信息 |
| `POST` | [`/v1/warehouse/fbo/list`](#寻找出货点) | 寻找出货点 |
| `POST` | [`/v1/draft/crossdock/create`](#创建交叉码定向的申请草案) | 创建交叉码定向的申请草案 |
| `POST` | [`/v1/draft/direct/create`](#建立直接交付的申请草案) | 建立直接交付的申请草案 |
| `POST` | [`/v1/draft/multi-cluster/create`](#创建几个集群的供应申请草案) | 创建几个集群的供应申请草案 |
| `POST` | [`/v2/draft/create/info`](#获取有关供应申请的图表的信息) | 获取有关供应申请的图表的信息 |
| `POST` | [`/v2/draft/timeslot/info`](#获取可用的时机单) | 获取可用的时机单 |
| `POST` | [`/v1/cargoes/create`](#装载位置) | 装载位置 |
| `POST` | [`/v2/cargoes/create/info`](#获取有关安装货物位置的信息) | 获取有关安装货物位置的信息 |
| `POST` | [`/v1/cargoes/get`](#获取有关货物位置的信息) | 获取有关货物位置的信息 |
| `POST` | [`/v2/cargoes/get`](#获取有关货物位置的信息) | 获取有关货物位置的信息 |
| `POST` | [`/v1/cargoes/delete`](#在交付申请中删除货物位置) | 在交付申请中删除货物位置 |
| `POST` | [`/v2/cargoes/delete`](#在交付申请中删除货物位和运输货物位) | 在交付申请中删除货物位和运输货物位 |
| `POST` | [`/v1/cargoes/delete/status`](#关于卸载位置的状态信息) | 关于卸载位置的状态信息 |
| `POST` | [`/v2/cargoes/delete/status`](#获取有关卸载货物和运输货物的状态的信息) | 获取有关卸载货物和运输货物的状态的信息 |
| `POST` | [`/v1/cargoes/rules/get`](#装载fbo的检查单) | 装载FBO的检查单 |
| `POST` | [`/v1/cargoes-label/create`](#生成货物位置标签) | 生成货物位置标签 |
| `POST` | [`/v1/cargoes-label/get`](#获取货物位置标签识别符) | 获取货物位置标签识别符 |
| `POST` | [`/v1/supply-order/cancel`](#取消供应申请) | 取消供应申请 |
| `POST` | [`/v1/supply-order/cancel/status`](#获得取消供应申请的状态) | 获得取消供应申请的状态 |
| `POST` | [`/v1/supply-order/content/update`](#编辑商品组成) | 编辑商品组成 |
| `POST` | [`/v1/supply-order/content/update/status`](#关于编辑商品组成的地位的信息) | 关于编辑商品组成的地位的信息 |
| `POST` | [`/v1/supply-order/content/update/validation`](#检查新商品组成) | 检查新商品组成 |
| `POST` | [`/v2/draft/supply/create`](#根据图案制作供应申请) | 根据图案制作供应申请 |
| `POST` | [`/v2/draft/supply/create/status`](#获取有关创建供应申请的信息) | 获取有关创建供应申请的信息 |
| `POST` | [`/v1/warehouse/fbo/seller/list`](#获取卖家库存列表) | 获取卖家库存列表 |

---

## 集团及其仓库的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cluster/list` |
| OperationId | `SupplyDraftAPI_DraftClusterList` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1DraftClusterListRequest request = io.github.syttz.ozon4j.model.fbosupply.V1DraftClusterListRequest.builder()
        .cluster_ids(List.of())
        .cluster_type(V1ClusterType.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1DraftClusterListResponse response = client.seller().fboSupplyRequestApi().draftClusterList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1DraftClusterListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cluster_ids` | `cluster_ids` | List<Long> |  | 集群标识符. |
| `cluster_type` | `cluster_type` | io.github.syttz.ozon4j.model.fbosupply.V1ClusterType | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1DraftClusterListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取有关宏区集群的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/cluster/list` |
| OperationId | `DraftClusterList` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.fbosupply.V2DraftClusterListResponse response = client.seller().fboSupplyRequestApi().draftClusterList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V2DraftClusterListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 寻找出货点

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbo/list` |
| OperationId | `SupplyDraftAPI_DraftGetWarehouseFboList` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1DraftGetWarehouseFboListRequest request = io.github.syttz.ozon4j.model.fbosupply.V1DraftGetWarehouseFboListRequest.builder()
        .filter_by_supply_type(List.of())
        .search("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1DraftGetWarehouseFboListResponse response = client.seller().fboSupplyRequestApi().draftGetWarehouseFboList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1DraftGetWarehouseFboListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `filter_by_supply_type` | `filter_by_supply_type` | List<io.github.syttz.ozon4j.model.fbosupply.V1CreateType> | 是 | 交付类型: - `CREATE_TYPE_CROSSDOCK` 跨道кинг, - `CREATE_TYPE_DIRECT` 直线. |
| `search` | `search` | String | 是 | 根据仓仓库名称称搜索. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1DraftGetWarehouseFboListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建交叉码定向的申请草案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/draft/crossdock/create` |
| OperationId | `DraftCrossdockCreate` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1DraftCrossdockCreateRequest request = io.github.syttz.ozon4j.model.fbosupply.V1DraftCrossdockCreateRequest.builder()
        .cluster_info(V1DraftCrossdockCreateRequestClusterInfo.builder().build())
        .deletion_sku_mode(V1DraftCrossdockCreateRequestDeleteSkuModeEnum.builder().build())
        .delivery_info(V1DraftCrossdockCreateRequestDeliveryInfo.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1DraftCreateCommonResponse response = client.seller().fboSupplyRequestApi().draftCrossdockCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1DraftCrossdockCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cluster_info` | `cluster_info` | io.github.syttz.ozon4j.model.fbosupply.V1DraftCrossdockCreateRequestClusterInfo | 是 |  |
| `deletion_sku_mode` | `deletion_sku_mode` | io.github.syttz.ozon4j.model.fbosupply.V1DraftCrossdockCreateRequestDeleteSkuModeEnum | 是 |  |
| `delivery_info` | `delivery_info` | io.github.syttz.ozon4j.model.fbosupply.V1DraftCrossdockCreateRequestDeliveryInfo | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1DraftCreateCommonResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 建立直接交付的申请草案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/draft/direct/create` |
| OperationId | `DraftDirectCreate` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1DraftDirectCreateRequest request = io.github.syttz.ozon4j.model.fbosupply.V1DraftDirectCreateRequest.builder()
        .cluster_info(V1DraftDirectCreateRequestClusterInfo.builder().build())
        .deletion_sku_mode(V1DraftDirectCreateRequestDeleteSkuModeEnum.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1DraftCreateCommonResponse response = client.seller().fboSupplyRequestApi().draftDirectCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1DraftDirectCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cluster_info` | `cluster_info` | io.github.syttz.ozon4j.model.fbosupply.V1DraftDirectCreateRequestClusterInfo | 是 |  |
| `deletion_sku_mode` | `deletion_sku_mode` | io.github.syttz.ozon4j.model.fbosupply.V1DraftDirectCreateRequestDeleteSkuModeEnum | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1DraftCreateCommonResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建几个集群的供应申请草案

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/draft/multi-cluster/create` |
| OperationId | `DraftMultiClusterCreate` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1DraftMultiClusterCreateRequest request = io.github.syttz.ozon4j.model.fbosupply.V1DraftMultiClusterCreateRequest.builder()
        .clusters_info(List.of())
        .deletion_sku_mode(V1DraftMultiClusterCreateRequestDeleteSkuModeEnum.builder().build())
        .delivery_info(V1DraftMultiClusterCreateRequestDeliveryInfo.builder().build())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1DraftCreateCommonResponse response = client.seller().fboSupplyRequestApi().draftMultiClusterCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1DraftMultiClusterCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `clusters_info` | `clusters_info` | List<io.github.syttz.ozon4j.model.fbosupply.V1DraftMultiClusterCreateRequestClusterInfo> | 是 | 关于集群的信息. |
| `deletion_sku_mode` | `deletion_sku_mode` | io.github.syttz.ozon4j.model.fbosupply.V1DraftMultiClusterCreateRequestDeleteSkuModeEnum | 是 |  |
| `delivery_info` | `delivery_info` | io.github.syttz.ozon4j.model.fbosupply.V1DraftMultiClusterCreateRequestDeliveryInfo | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1DraftCreateCommonResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取有关供应申请的图表的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/draft/create/info` |
| OperationId | `DraftCreateInfo` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V2DraftCreateInfoRequest request = io.github.syttz.ozon4j.model.fbosupply.V2DraftCreateInfoRequest.builder()
        .draft_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V2DraftCreateInfoResponse response = client.seller().fboSupplyRequestApi().draftCreateInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V2DraftCreateInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `draft_id` | `draft_id` | Long | 是 | 设计的方法是 [/v1/draft/crossdock/create] (#operation/DraftCrossdockCreate), [/v1/draft/direct/create] (#operation/DraftDir... |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V2DraftCreateInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取可用的时机单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/draft/timeslot/info` |
| OperationId | `DraftTimeslotInfo` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V2DraftTimeslotInfoRequest request = io.github.syttz.ozon4j.model.fbosupply.V2DraftTimeslotInfoRequest.builder()
        .date_from("示例值")
        .date_to("示例值")
        .draft_id(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V2DraftTimeslotInfoResponse response = client.seller().fboSupplyRequestApi().draftTimeslotInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V2DraftTimeslotInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_from` | `date_from` | String | 是 | 时间段的开始日期. |
| `date_to` | `date_to` | String | 是 | 时间表的终止日期. 现在的时间表最长的时间为28天. |
| `draft_id` | `draft_id` | Long | 是 | 设计的标识符是[/v2/draft/create/info]#operation/DraftCreateInfo). |
| `supply_type` | `supply_type` | io.github.syttz.ozon4j.model.fbosupply.V2DraftTimeslotInfoRequestSupplytype | 是 | 供应类型: - `CROSSDOCK` 跨道кинг; - `DIRECT` 直线; - `MULTI_CLUSTER` 多个集群. |
| `selected_cluster_warehouses` | `selected_cluster_warehouses` | List<io.github.syttz.ozon4j.model.fbosupply.V2DraftTimeslotInfoRequestSelectedClusterWarehouse> | 是 | 集团和集团库存信息.可以将一个集团交往交叉码头和直送,或者将所有集团列表交往多个集团. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V2DraftTimeslotInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 装载位置

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/create` |
| OperationId | `CargoesAPI_CargoesCreate` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1CargoesCreateRequest request = io.github.syttz.ozon4j.model.fbosupply.V1CargoesCreateRequest.builder()
        .cargoes(List.of())
        .delete_current_version(true)
        .supply_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1CargoesCreateResponse response = client.seller().fboSupplyRequestApi().cargoesCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1CargoesCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cargoes` | `cargoes` | List<io.github.syttz.ozon4j.model.fbosupply.V1CargoesCreateRequestCargo> | 是 | 您可以传递最多40个货物包或30个盒子. |
| `delete_current_version` | `delete_current_version` | Boolean |  | 如果需要删除前面的货物位置，则为 `true` |
| `supply_id` | `supply_id` | Long | 是 | 供应标识符.可以使用 [/v3/supply-order/get] (#operation/SupplyOrderGet) 方法获得. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1CargoesCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取有关安装货物位置的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/cargoes/create/info` |
| OperationId | `CargoesCreateInfoV2` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V2CargoesCreateInfoV2Request request = io.github.syttz.ozon4j.model.fbosupply.V2CargoesCreateInfoV2Request.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V2CargoesCreateInfoV2Response response = client.seller().fboSupplyRequestApi().cargoesCreateInfoV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V2CargoesCreateInfoV2Request`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 操作标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V2CargoesCreateInfoV2Response`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取有关货物位置的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/get` |
| OperationId | `CargoesGet` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1CargoesGetRequest request = io.github.syttz.ozon4j.model.fbosupply.V1CargoesGetRequest.builder()
        .supply_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1CargoesGetResponse response = client.seller().fboSupplyRequestApi().cargoesGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1CargoesGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_ids` | `supply_ids` | List<Long> | 是 | 供应标识符的列表在申请中. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1CargoesGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取有关货物位置的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/cargoes/get` |
| OperationId | `CargoesGetV2` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesGetRequest request = io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesGetRequest.builder()
        .supplies(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesGetResponse response = client.seller().fboSupplyRequestApi().cargoesGetV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supplies` | `supplies` | List<io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesGetRequestSupplies> | 是 | 关于货物信息. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 在交付申请中删除货物位置

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/delete` |
| OperationId | `CargoesAPI_CargoesDelete` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteRequest request = io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteRequest.builder()
        .cargo_ids(List.of())
        .supply_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteResponse response = client.seller().fboSupplyRequestApi().cargoesDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cargo_ids` | `cargo_ids` | List<Long> | 是 | 需要删除的货物标识符列表. |
| `supply_id` | `supply_id` | Long | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 在交付申请中删除货物位和运输货物位

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/cargoes/delete` |
| OperationId | `CargoesDeleteV2` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteRequest request = io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteRequest.builder()
        .cargo_ids(List.of())
        .supply_id(123L)
        .transport_cargo_deletion_type(Cargoesv2CargoesDeleteRequestTransportCargoDeletionTypeEnum.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteResponse response = client.seller().fboSupplyRequestApi().cargoesDeleteV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cargo_ids` | `cargo_ids` | List<Long> |  | 需要删除的货物位置标识符. |
| `supply_id` | `supply_id` | Long | 是 | 输送标识符. 通过 [/v3/supply-order/get]#operation/SupplyOrderGet来获取参数值. |
| `transport_cargo_deletion_type` | `transport_cargo_deletion_type` | io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteRequestTransportCargoDeletionTypeEnum | 是 |  |
| `transport_cargo_ids` | `transport_cargo_ids` | List<Long> |  | 需要删除的交通运输位置识别符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 关于卸载位置的状态信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/delete/status` |
| OperationId | `CargoesAPI_CargoesDeleteStatus` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteStatusRequest request = io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteStatusResponse response = client.seller().fboSupplyRequestApi().cargoesDeleteStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 操作标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取有关卸载货物和运输货物的状态的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/cargoes/delete/status` |
| OperationId | `CargoesDeleteStatusV2` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteStatusRequest request = io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteStatusResponse response = client.seller().fboSupplyRequestApi().cargoesDeleteStatusV2(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 运行标识符从 [/v2/cargoes/delete](#operation/CargoesDeleteV2) 方法. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 装载FBO的检查单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes/rules/get` |
| OperationId | `CargoesAPI_CargoesRulesGet` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1CargoesRulesGetRequest request = io.github.syttz.ozon4j.model.fbosupply.V1CargoesRulesGetRequest.builder()
        .supply_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1CargoesRulesGetResponse response = client.seller().fboSupplyRequestApi().cargoesRulesGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1CargoesRulesGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `supply_ids` | `supply_ids` | List<Long> | 是 | 申请中包含的供应标识符列表. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1CargoesRulesGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 生成货物位置标签

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes-label/create` |
| OperationId | `CargoesAPI_CargoesLabelCreate` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelCreateRequest request = io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelCreateRequest.builder()
        .cargoes(List.of())
        .supply_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelCreateResponse response = client.seller().fboSupplyRequestApi().cargoesLabelCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cargoes` | `cargoes` | List<io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelCreateRequestCargo> |  | 关于货物位置的信息. |
| `supply_id` | `supply_id` | Long | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取货物位置标签识别符

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/cargoes-label/get` |
| OperationId | `CargoesAPI_CargoesLabelGet` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelGetRequest request = io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelGetRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelGetResponse response = client.seller().fboSupplyRequestApi().cargoesLabelGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 操作标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 取消供应申请

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/cancel` |
| OperationId | `SupplyOrderAPI_SupplyOrderCancel` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelRequest request = io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelRequest.builder()
        .order_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelResponse response = client.seller().fboSupplyRequestApi().supplyOrderCancel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `order_id` | `order_id` | Long | 是 | 供应申请的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获得取消供应申请的状态

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/cancel/status` |
| OperationId | `SupplyOrderAPI_SupplyOrderCancelStatus` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelStatusRequest request = io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelStatusResponse response = client.seller().fboSupplyRequestApi().supplyOrderCancelStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 取消供应申请的操作标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 编辑商品组成

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/content/update` |
| OperationId | `SupplyOrderAPI_SupplyOrderContentUpdate` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateRequest request = io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateRequest.builder()
        .items(List.of())
        .order_id(123L)
        .supply_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateResponse response = client.seller().fboSupplyRequestApi().supplyOrderContentUpdate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `items` | `items` | List<io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateRequestItem> | 是 | 交付申请的新商品组件,最多是5000件. |
| `order_id` | `order_id` | Long | 是 | 供应申请的标识符. |
| `supply_id` | `supply_id` | Long | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 关于编辑商品组成的地位的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/content/update/status` |
| OperationId | `SupplyOrderAPI_SupplyOrderContentUpdateStatus` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateStatusRequest request = io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateStatusRequest.builder()
        .operation_id("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateStatusResponse response = client.seller().fboSupplyRequestApi().supplyOrderContentUpdateStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `operation_id` | `operation_id` | String | 是 | 操作标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 检查新商品组成

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/supply-order/content/update/validation` |
| OperationId | `SupplyOrderContentUpdateValidation` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateValidationRequest request = io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateValidationRequest.builder()
        .new_bundle_id("示例值")
        .supply_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateValidationResponse response = client.seller().fboSupplyRequestApi().supplyOrderContentUpdateValidation(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateValidationRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `new_bundle_id` | `new_bundle_id` | String | 是 | 供应新商品组合的标识符. |
| `supply_id` | `supply_id` | Long | 是 | 供货单标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateValidationResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 根据图案制作供应申请

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/draft/supply/create` |
| OperationId | `DraftSupplyCreate` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateRequest request = io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateRequest.builder()
        .draft_id(123L)
        .selected_cluster_warehouses(List.of())
        .timeslot(V2DraftSupplyCreateRequestTimeslot.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateResponse response = client.seller().fboSupplyRequestApi().draftSupplyCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `draft_id` | `draft_id` | Long | 是 | 设计的标识符是[/v2/draft/create/info]#operation/DraftCreateInfo). |
| `selected_cluster_warehouses` | `selected_cluster_warehouses` | List<io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateRequestSelectedClusterWarehouse> | 是 | 集团和集团库存信息.可以将一个集团交往交叉码头和直送,或者将所有集团列表交往多个集团. |
| `timeslot` | `timeslot` | io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateRequestTimeslot |  |  |
| `supply_type` | `supply_type` | io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateRequestSupplytype | 是 | 供应类型: - `CROSSDOCK` 跨道кинг; - `DIRECT` 直线; - `MULTI_CLUSTER` 多个集群. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取有关创建供应申请的信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v2/draft/supply/create/status` |
| OperationId | `DraftSupplyCreateStatus` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateStatusRequest request = io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateStatusRequest.builder()
        .draft_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateStatusResponse response = client.seller().fboSupplyRequestApi().draftSupplyCreateStatus(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateStatusRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `draft_id` | `draft_id` | Long | 是 | 选项标识符. 通过 [/v2/draft/supply/create]#operation/DraftSupplyCreate 来获取参数值. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateStatusResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取卖家库存列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbo/seller/list` |
| OperationId | `WarehouseFboSellerList` |
| 服务 | `FboSupplyRequest` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.fbosupply.V1WarehouseFboSellerListResponse response = client.seller().fboSupplyRequestApi().warehouseFboSellerList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbosupply.V1WarehouseFboSellerListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

