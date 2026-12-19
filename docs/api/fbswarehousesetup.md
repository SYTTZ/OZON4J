# FBSWarehouseSetup（FBS 仓库设置）

> FBS 仓库设置：该服务共 **17** 个接口。
> Java 访问器：`client.seller().fbsWarehouseSetupApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/warehouse/fbs/create/drop-off/list`](#获取存储库的下载点列表) | 获取存储库的下载点列表 |
| `POST` | [`/v1/warehouse/fbs/update/drop-off/list`](#获取仓库信息更改的下载点列表) | 获取仓库信息更改的下载点列表 |
| `POST` | [`/v1/warehouse/fbs/create/drop-off/timeslot/list`](#获取一个随机运输的时间段列表) | 获取一个随机运输的时间段列表 |
| `POST` | [`/v1/warehouse/fbs/update/drop-off/timeslot/list`](#获取随着-drop-off-运输的库存更新时间段列表) | 获取随着 drop- off 运输的库存更新时间段列表 |
| `POST` | [`/v1/warehouse/fbs/create/pick-up/timeslot/list`](#获取打开装载式货物仓库的时机单) | 获取打开装载式货物仓库的时机单 |
| `POST` | [`/v1/warehouse/fbs/update/pick-up/timeslot/list`](#获取随着接货的仓库更新时机单) | 获取随着接货的仓库更新时机单 |
| `POST` | [`/v1/warehouse/fbs/create`](#创建仓库) | 创建仓库 |
| `POST` | [`/v1/warehouse/fbs/update`](#更新仓库) | 更新仓库 |
| `POST` | [`/v1/warehouse/fbs/first-mile/update`](#更新第一英里) | 更新第一英里 |
| `POST` | [`/v1/warehouse/fbs/create/return-point/list`](#获取仓库创建的回归点列表) | 获取仓库创建的回归点列表 |
| `POST` | [`/v1/warehouse/fbs/update/return-point/list`](#获取收回点清单-更新仓库) | 获取收回点清单,更新仓库 |
| `POST` | [`/v1/warehouse/fbs/return-mile/info`](#获取回程信息) | 获取回程信息 |
| `POST` | [`/v1/warehouse/fbs/return-mile/check`](#检查将回收米安装到仓库的必要性) | 检查将回收米安装到仓库的必要性 |
| `POST` | [`/v1/warehouse/fbs/pickup/courier/create`](#打造快递员的电话来接收收货物) | 打造快递员的电话来接收收货物 |
| `POST` | [`/v1/warehouse/fbs/pickup/courier/cancel`](#取消快递员的取消取消取消取消取消取消货物) | 取消快递员的取消取消取消取消取消取消货物 |
| `POST` | [`/v1/warehouse/fbs/pickup/history/list`](#获取邮寄货物历史) | 获取邮寄货物历史 |
| `POST` | [`/v1/warehouse/fbs/pickup/planning/list`](#获取货运计划库存列表) | 获取货运计划库存列表 |

---

## 获取存储库的下载点列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/create/drop-off/list` |
| OperationId | `WarehouseAPI_ListDropOffPointsForCreateFBSWarehouse` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForCreateFBSWarehouseRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForCreateFBSWarehouseRequest.builder()
        .coordinates(V1ListDropOffPointsForCreateFBSWarehouseRequestCoordinates.builder().build())
        .country_code("示例值")
        .is_kgt(true)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForCreateFBSWarehouseResponse response = client.seller().fbsWarehouseSetupApi().listDropOffPointsForCreateFBSWarehouse(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForCreateFBSWarehouseRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `coordinates` | `coordinates` | io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForCreateFBSWarehouseRequestCoordinates |  |  |
| `country_code` | `country_code` | String | 是 | 国家的代码是ISO 2格式的. |
| `is_kgt` | `is_kgt` | Boolean | 是 | 如果大型产品，则为 `true` |
| `search` | `search` | io.github.syttz.ozon4j.model.fbswarehouse.ListDropOffPointsForCreateFBSWarehouseRequestSearch |  |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForCreateFBSWarehouseResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取仓库信息更改的下载点列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/update/drop-off/list` |
| OperationId | `WarehouseAPI_ListDropOffPointsForUpdateFBSWarehouse` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForUpdateFBSWarehouseRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForUpdateFBSWarehouseRequest.builder()
        .search(ListDropOffPointsForUpdateFBSWarehouseRequestSearch.builder().build())
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForUpdateFBSWarehouseResponse response = client.seller().fbsWarehouseSetupApi().listDropOffPointsForUpdateFBSWarehouse(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForUpdateFBSWarehouseRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `search` | `search` | io.github.syttz.ozon4j.model.fbswarehouse.ListDropOffPointsForUpdateFBSWarehouseRequestSearch |  |  |
| `warehouse_id` | `warehouse_id` | Long | 是 | 通过现有FBS库进行过. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForUpdateFBSWarehouseResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取一个随机运输的时间段列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/create/drop-off/timeslot/list` |
| OperationId | `WarehouseFbsCreateDropOffTimeslotList` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreateDropOffTimeslotListRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreateDropOffTimeslotListRequest.builder()
        .drop_off_point_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreateDropOffTimeslotListResponse response = client.seller().fbsWarehouseSetupApi().warehouseFbsCreateDropOffTimeslotList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreateDropOffTimeslotListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `drop_off_point_id` | `drop_off_point_id` | Long | 是 | 停机点的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreateDropOffTimeslotListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取随着 drop- off 运输的库存更新时间段列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/update/drop-off/timeslot/list` |
| OperationId | `WarehouseFbsUpdateDropOffTimeslotList` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdateDropOffTimeslotListRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdateDropOffTimeslotListRequest.builder()
        .drop_off_point_id(123L)
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdateDropOffTimeslotListResponse response = client.seller().fbsWarehouseSetupApi().warehouseFbsUpdateDropOffTimeslotList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdateDropOffTimeslotListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `drop_off_point_id` | `drop_off_point_id` | Long | 是 | 停机点的标识符. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdateDropOffTimeslotListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取打开装载式货物仓库的时机单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/create/pick-up/timeslot/list` |
| OperationId | `WarehouseFbsCreatePickUpTimeslotList` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreatePickUpTimeslotListRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreatePickUpTimeslotListRequest.builder()
        .address_coordinates(V1WarehouseFbsCreatePickUpTimeslotListRequestAddressCoordinates.builder().build())
        .is_kgt(true)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreatePickUpTimeslotListResponse response = client.seller().fbsWarehouseSetupApi().warehouseFbsCreatePickUpTimeslotList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreatePickUpTimeslotListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `address_coordinates` | `address_coordinates` | io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreatePickUpTimeslotListRequestAddressCoordinates | 是 |  |
| `is_kgt` | `is_kgt` | Boolean | 是 | 这是一个大型商品的标志. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreatePickUpTimeslotListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取随着接货的仓库更新时机单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/update/pick-up/timeslot/list` |
| OperationId | `WarehouseFbsUpdatePickUpTimeslotList` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdatePickUpTimeslotListRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdatePickUpTimeslotListRequest.builder()
        .warehouse_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdatePickUpTimeslotListResponse response = client.seller().fbsWarehouseSetupApi().warehouseFbsUpdatePickUpTimeslotList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdatePickUpTimeslotListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdatePickUpTimeslotListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建仓库

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/create` |
| OperationId | `WarehouseAPI_CreateWarehouseFBS` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1CreateWarehouseFBSRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1CreateWarehouseFBSRequest.builder()
        .address_coordinates(CreateWarehouseFBSRequestAddressCoordinates.builder().build())
        .courier_return_warehouse_info(Warehousev1CreateWarehouseFBSRequestCourierReturnWarehouseInfo.builder().build())
        .cut_in_time(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1CreateWarehouseFBSResponse response = client.seller().fbsWarehouseSetupApi().createWarehouseFBS(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1CreateWarehouseFBSRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `address_coordinates` | `address_coordinates` | io.github.syttz.ozon4j.model.fbswarehouse.CreateWarehouseFBSRequestAddressCoordinates | 是 |  |
| `courier_return_warehouse_info` | `courier_return_warehouse_info` | io.github.syttz.ozon4j.model.fbswarehouse.Warehousev1CreateWarehouseFBSRequestCourierReturnWarehouseInfo |  |  |
| `cut_in_time` | `cut_in_time` | Long | 是 | 接收时间是几分钟. 例如,如果你传递`3000`,接收时间将在传递时间50小时内完成. |
| `drop_off_point_id` | `drop_off_point_id` | Long |  | 停机点的标识符. |
| `first_mile_type` | `first_mile_type` | io.github.syttz.ozon4j.model.fbswarehouse.CreateWarehouseFBSRequestFirstMileTypeEnum | 是 |  |
| `is_kgt` | `is_kgt` | Boolean | 是 | 如果大型产品，则为 `true` |
| `name` | `name` | String | 是 | 仓库名称. |
| `options` | `options` | io.github.syttz.ozon4j.model.fbswarehouse.CreateWarehouseFBSRequestOptions |  |  |
| `phone` | `phone` | String | 是 | 存储库电话号码,请以+7XXXXXX-XX-XX格式输入. |
| `timeslot_id` | `timeslot_id` | Long | 是 | 时间段的标识符. |
| `return_point_id` | `return_point_id` | Long |  | 返回点标识符. 通过 [/v1/warehouse/fbs/create/return-point/list]#operation/WarehouseFBSCreateReturnPointList来获取参数值. |
| `working_days` | `working_days` | List<io.github.syttz.ozon4j.model.fbswarehouse.CreateWarehouseFBSRequestWorkingDaysEnum> |  | 工作日: - `MONDAY` 周一, - `TUESDAY` 周二, - `WEDNESDAY` 周三, - `THURSDAY` 周四, - `FRIDAY` 周五, - `SATURDAY` 周六, - `SUNDAY` 周日. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1CreateWarehouseFBSResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新仓库

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/update` |
| OperationId | `UpdateWarehouseFBS` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSRequest.builder()
        .address_coordinates(V1UpdateWarehouseFBSRequestAddressCoordinates.builder().build())
        .name("示例值")
        .options(V1UpdateWarehouseFBSRequestOptions.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
String（Base64） response = client.seller().fbsWarehouseSetupApi().updateWarehouseFBS(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `address_coordinates` | `address_coordinates` | io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSRequestAddressCoordinates | 是 |  |
| `name` | `name` | String |  | 仓库名称. |
| `options` | `options` | io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSRequestOptions |  |  |
| `phone` | `phone` | String |  | 库存电话号码. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |
| `working_days` | `working_days` | List<io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSRequestWorkingDaysEnum> |  | 仓库工作日: - `MONDAY` 周一; - `TUESDAY` 周二; - `WEDNESDAY` 周三; - `THURSDAY` 周四; - `FRIDAY` 周五; - `SATURDAY` 周六; - `SUNDAY` 周日. |

### 响应

返回类型：`String（Base64）`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新第一英里

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/first-mile/update` |
| OperationId | `UpdateWarehouseFBSFirstMile` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSFirstMileRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSFirstMileRequest.builder()
        .courier_return_warehouse_info(Warehousev1UpdateWarehouseFBSFirstMileRequestCourierReturnWarehouseInfo.builder().build())
        .cut_in_time(123L)
        .drop_off_point_id(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
String（Base64） response = client.seller().fbsWarehouseSetupApi().updateWarehouseFBSFirstMile(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSFirstMileRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `courier_return_warehouse_info` | `courier_return_warehouse_info` | io.github.syttz.ozon4j.model.fbswarehouse.Warehousev1UpdateWarehouseFBSFirstMileRequestCourierReturnWarehouseInfo |  |  |
| `cut_in_time` | `cut_in_time` | Long | 是 | 接收时间是几分钟. 例如,如果你传递`3000`,接收时间将在传递时间50小时内完成. |
| `drop_off_point_id` | `drop_off_point_id` | Long |  | 如果是`first_mile_type = DROP_OFF`,则必须设置. |
| `first_mile_type` | `first_mile_type` | io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSFirstMileRequestFirstMileTypeEnum | 是 |  |
| `timeslot_id` | `timeslot_id` | Long | 是 | 时间段的标识符. |
| `return_point_id` | `return_point_id` | Long |  | 返回点标识符. 通过 [/v1/warehouse/fbs/update/return-point/list]#operation/WarehouseFBSUpdateReturnPointList获取参数值. |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`String（Base64）`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取仓库创建的回归点列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/create/return-point/list` |
| OperationId | `WarehouseFBSCreateReturnPointList` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSCreateReturnPointListRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSCreateReturnPointListRequest.builder()
        .coordinates(V1WarehouseFBSCreateReturnPointListRequestCoordinates.builder().build())
        .country_code("示例值")
        .last_id(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSCreateReturnPointListResponse response = client.seller().fbsWarehouseSetupApi().warehouseFBSCreateReturnPointList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSCreateReturnPointListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `coordinates` | `coordinates` | io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSCreateReturnPointListRequestCoordinates | 是 |  |
| `country_code` | `country_code` | String | 是 | 国家的代码是ISO 2格式的. |
| `last_id` | `last_id` | Long |  | 页面上最后一个值的标识符. |
| `limit` | `limit` | Integer | 是 | 答案中的数值. |
| `search` | `search` | io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSCreateReturnPointListRequestSearch |  |  |
| `selected_dropoff_point_id` | `selected_dropoff_point_id` | Long |  | 存储器中选择的出货地点的标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSCreateReturnPointListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取收回点清单,更新仓库

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/update/return-point/list` |
| OperationId | `WarehouseFBSUpdateReturnPointList` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSUpdateReturnPointListRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSUpdateReturnPointListRequest.builder()
        .current_dropoff_point_id(123L)
        .current_return_point_id(123L)
        .last_id(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSUpdateReturnPointListResponse response = client.seller().fbsWarehouseSetupApi().warehouseFBSUpdateReturnPointList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSUpdateReturnPointListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `current_dropoff_point_id` | `current_dropoff_point_id` | Long |  | 存储器中选择的出货地点的标识符. |
| `current_return_point_id` | `current_return_point_id` | Long |  | 返回点设定. 通过 [/v1/warehouse/fbs/return-mile/info] |
| `last_id` | `last_id` | Long |  | 页面上最后一个值的标识符. |
| `limit` | `limit` | Integer | 是 | 答案中的数值. |
| `search` | `search` | io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSUpdateReturnPointListRequestSearch |  |  |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSUpdateReturnPointListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取回程信息

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/return-mile/info` |
| OperationId | `WarehouseFBSReturnMileInfo` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSReturnMileInfoRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSReturnMileInfoRequest.builder()
        .warehouse_ids(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSReturnMileInfoResponse response = client.seller().fbsWarehouseSetupApi().warehouseFBSReturnMileInfo(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSReturnMileInfoRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `warehouse_ids` | `warehouse_ids` | List<Long> | 是 | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSReturnMileInfoResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 检查将回收米安装到仓库的必要性

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/return-mile/check` |
| OperationId | `WarehouseFbsReturnMileCheck` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsReturnMileCheckRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsReturnMileCheckRequest.builder()
        .country_code("示例值")
        .first_mile_type(V1WarehouseFbsReturnMileCheckRequestFirstMileTypeEnum.builder().build())
        .is_kgt(true)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsReturnMileCheckResponse response = client.seller().fbsWarehouseSetupApi().warehouseFbsReturnMileCheck(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsReturnMileCheckRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `country_code` | `country_code` | String | 是 | 国家的代码是ISO 2格式的. |
| `first_mile_type` | `first_mile_type` | io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsReturnMileCheckRequestFirstMileTypeEnum | 是 |  |
| `is_kgt` | `is_kgt` | Boolean | 是 | 这是一个大型商品的标志. |
| `warehouse_id` | `warehouse_id` | Long |  | 仓库标识符. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsReturnMileCheckResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 打造快递员的电话来接收收货物

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/pickup/courier/create` |
| OperationId | `WarehouseFbsPickUpCourierCreate` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpCourierCreateRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpCourierCreateRequest.builder()
        .warehouse_id(123L)
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().fbsWarehouseSetupApi().warehouseFbsPickUpCourierCreate(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpCourierCreateRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `warehouse_id` | `warehouse_id` | Long | 是 | 为了获得出行计划仓库名称单,请使用 [/v1/warehouse/fbs/pickup/planning/list](#operation/WarehouseFbsPickUpPlanningList). |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 取消快递员的取消取消取消取消取消取消货物

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/pickup/courier/cancel` |
| OperationId | `WarehouseFbsPickUpCourierCancel` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpCourierCancelRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpCourierCancelRequest.builder()
        .warehouse_id(123L)
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().fbsWarehouseSetupApi().warehouseFbsPickUpCourierCancel(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpCourierCancelRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `warehouse_id` | `warehouse_id` | Long | 是 | 仓库标识符. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取邮寄货物历史

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/pickup/history/list` |
| OperationId | `WarehouseFbsPickUpHistoryList` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpHistoryListRequest request = io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpHistoryListRequest.builder()
        .cursor("示例值")
        .filter(V1WarehouseFbsPickUpHistoryListRequestFilter.builder().build())
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpHistoryListResponse response = client.seller().fbsWarehouseSetupApi().warehouseFbsPickUpHistoryList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpHistoryListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `cursor` | `cursor` | String |  | 用于获取后续数据的游标. |
| `filter` | `filter` | io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpHistoryListRequestFilter |  |  |
| `limit` | `limit` | Long | 是 | 页面上的值数量. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpHistoryListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 获取货运计划库存列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/fbs/pickup/planning/list` |
| OperationId | `WarehouseFbsPickUpPlanningList` |
| 服务 | `FBSWarehouseSetup` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 调用（无请求参数）
io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpPlanningListResponse response = client.seller().fbsWarehouseSetupApi().warehouseFbsPickUpPlanningList();

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpPlanningListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

