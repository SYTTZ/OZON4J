# FBOWarehouse（FBO 仓库）

> FBO 仓库：该服务共 **1** 个接口。
> Java 访问器：`client.seller().fboWarehouseApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/warehouse/ozon/list`](#获取ozon库存列表) | 获取Ozon库存列表 |

---

## 获取Ozon库存列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/warehouse/ozon/list` |
| OperationId | `WarehouseOZONList` |
| 服务 | `FBOWarehouse` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.fbowarehouse.V1WarehouseOZONListRequest request = io.github.syttz.ozon4j.model.fbowarehouse.V1WarehouseOZONListRequest.builder()
        .warehouse_types(List.of())
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.fbowarehouse.V1WarehouseOZONListResponse response = client.seller().fboWarehouseApi().warehouseOZONList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.fbowarehouse.V1WarehouseOZONListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `warehouse_types` | `warehouse_types` | List<io.github.syttz.ozon4j.model.fbowarehouse.V1WarehouseOZONListRequestWarehouseTypeEnum> |  | 子库类型: - `FULL_FILLMENT` |

### 响应

返回类型：`io.github.syttz.ozon4j.model.fbowarehouse.V1WarehouseOZONListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

