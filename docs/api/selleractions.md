# SellerActions（卖家活动）

> 卖家活动：该服务共 **18** 个接口。
> Java 访问器：`client.seller().sellerActionsApi()`

## 接口列表

| 方法 | 接口 | 说明 |
| --- | --- | --- |
| `POST` | [`/v1/seller-actions/create/discount`](#创建一个机械活动) | 创建一个机械活动 |
| `POST` | [`/v1/seller-actions/create/discount-with-condition`](#创建一个机械活动-订单额度降低) | 创建一个机械活动 订单额度降低 |
| `POST` | [`/v1/seller-actions/create/installment`](#创建一个机械的行动-无利息分期) | 创建一个机械的行动 无利息分期 |
| `POST` | [`/v1/seller-actions/create/multi-level-discount`](#创建一个机械的动作-多层次的折扣) | 创建一个机械的动作 多层次的折扣 |
| `POST` | [`/v1/seller-actions/create/voucher`](#创建一个机械活动-促销码折扣) | 创建一个机械活动 促销码折扣 |
| `POST` | [`/v1/seller-actions/update/discount`](#更新一个动作的机械-下降) | 更新一个动作的机械 下降 |
| `POST` | [`/v1/seller-actions/update/discount-with-condition`](#更新一个机械活动-订单额度降低) | 更新一个机械活动 订单额度降低 |
| `POST` | [`/v1/seller-actions/update/installment`](#更新一个机械的股票-无利息分期) | 更新一个机械的股票 无利息分期 |
| `POST` | [`/v1/seller-actions/update/multi-level-discount`](#更新一个机械的股票-多层次的折扣) | 更新一个机械的股票 多层次的折扣 |
| `POST` | [`/v1/seller-actions/update/voucher`](#更新一个活动的机械-促销码折扣) | 更新一个活动的机械 促销码折扣 |
| `POST` | [`/v1/seller-actions/products/add`](#加入商品到股) | 加入商品到股 |
| `POST` | [`/v1/seller-actions/products/candidates`](#获取可供股票的商品列表) | 获取可供股票的商品列表 |
| `POST` | [`/v1/seller-actions/products/delete`](#删除商品) | 删除商品 |
| `POST` | [`/v1/seller-actions/products/list`](#获取股票参与者的清单) | 获取股票参与者的清单 |
| `POST` | [`/v1/seller-actions/archive`](#将该活动转移到档案中) | 将该活动转移到档案中 |
| `POST` | [`/v1/seller-actions/change-activity`](#启动或关闭操作) | 启动或关闭操作 |
| `POST` | [`/v1/seller-actions/list`](#获取股票列表) | 获取股票列表 |
| `POST` | [`/v1/seller-actions/voucher/get`](#获取-csv-格式的促销码文件) | 获取 CSV 格式的促销码文件 |

---

## 创建一个机械活动

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/create/discount` |
| OperationId | `SellerActionsCreateDiscount` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountRequest.builder()
        .date_end(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .date_start(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .min_action_percent(0.0)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountResponse response = client.seller().sellerActionsApi().sellerActionsCreateDiscount(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_end` | `date_end` | OffsetDateTime | 是 | 活动结束日期和时间. |
| `date_start` | `date_start` | OffsetDateTime | 是 | 活动开始日期和时间. |
| `min_action_percent` | `min_action_percent` | Double | 是 | 现在,我们要做什么? |
| `title` | `title` | String |  | 股票的名称. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建一个机械活动 订单额度降低

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/create/discount-with-condition` |
| OperationId | `SellerActionsCreateDiscountWithCondition` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountWithConditionRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountWithConditionRequest.builder()
        .date_end(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .date_start(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .discount_type(V1SellerActionsCreateDiscountWithConditionRequestDiscountTypeEnum.builder().build())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountWithConditionResponse response = client.seller().sellerActionsApi().sellerActionsCreateDiscountWithCondition(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountWithConditionRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_end` | `date_end` | OffsetDateTime | 是 | 活动结束日期和时间. |
| `date_start` | `date_start` | OffsetDateTime | 是 | 活动开始日期和时间. |
| `discount_type` | `discount_type` | io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountWithConditionRequestDiscountTypeEnum | 是 |  |
| `discount_value` | `discount_value` | Double | 是 | 价格的比例. |
| `min_order_amount` | `min_order_amount` | Double | 是 | 订单的价格. |
| `title` | `title` | String |  | 股票的名称. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountWithConditionResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建一个机械的行动 无利息分期

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/create/installment` |
| OperationId | `SellerActionsCreateInstallment` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateInstallmentRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateInstallmentRequest.builder()
        .date_start(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .title("示例值")
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateInstallmentResponse response = client.seller().sellerActionsApi().sellerActionsCreateInstallment(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateInstallmentRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_start` | `date_start` | OffsetDateTime | 是 | 活动开始日期和时间. |
| `title` | `title` | String | 是 | 股票的名称. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateInstallmentResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建一个机械的动作 多层次的折扣

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/create/multi-level-discount` |
| OperationId | `SellerActionsCreateMultiLevelDiscount` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountRequest.builder()
        .date_end(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .date_start(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .discount_levels(List.of())
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountResponse response = client.seller().sellerActionsApi().sellerActionsCreateMultiLevelDiscount(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `date_end` | `date_end` | OffsetDateTime | 是 | 活动结束日期和时间. |
| `date_start` | `date_start` | OffsetDateTime | 是 | 活动开始日期和时间. |
| `discount_levels` | `discount_levels` | List<io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountRequestDiscountLevel> | 是 | 现在,我们有很多优惠. |
| `discount_type` | `discount_type` | io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountRequestDiscountTypeEnum | 是 |  |
| `is_legal_entities_segment` | `is_legal_entities_segment` | Boolean |  | 如果只有法人人使用的股票，则为 `true` |
| `title` | `title` | String |  | 股票的名称. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 创建一个机械活动 促销码折扣

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/create/voucher` |
| OperationId | `SellerActionsCreateVoucher` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateVoucherRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateVoucherRequest.builder()
        .budget(123L)
        .date_end(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        .date_start(OffsetDateTime.parse("2026-01-15T10:00:00Z"))
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateVoucherResponse response = client.seller().sellerActionsApi().sellerActionsCreateVoucher(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateVoucherRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `budget` | `budget` | Long | 是 | 如果预算过去了,股票就会停下来. |
| `date_end` | `date_end` | OffsetDateTime | 是 | 活动结束日期和时间. |
| `date_start` | `date_start` | OffsetDateTime | 是 | 活动开始日期和时间. |
| `discount_type` | `discount_type` | io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateVoucherRequestDiscountTypeEnum | 是 |  |
| `discount_value` | `discount_value` | Double | 是 | 价格的比例. |
| `title` | `title` | String | 是 | 股票的名称. |
| `user_ids` | `user_ids` | List<Long> |  | 具有促销代码的用户标识符. |
| `voucher_parameters` | `voucher_parameters` | io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateVoucherRequestVoucherParameter | 是 |  |

### 响应

返回类型：`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateVoucherResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 更新一个动作的机械 下降

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/update/discount` |
| OperationId | `SellerActionsUpdateDiscount` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountRequest.builder()
        .action_id(123L)
        .action_parameters(V1SellerActionsUpdateDiscountRequestActionParameters.builder().build())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().sellerActionsApi().sellerActionsUpdateDiscount(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long |  | 查看该参数的值,使用 [/v1/seller-actions/list] |
| `action_parameters` | `action_parameters` | io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountRequestActionParameters |  |  |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 更新一个机械活动 订单额度降低

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/update/discount-with-condition` |
| OperationId | `SellerActionsUpdateDiscountWithCondition` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountWithConditionRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountWithConditionRequest.builder()
        .action_id(123L)
        .action_parameters(V1SellerActionsUpdateDiscountWithConditionRequestActionParameters.builder().build())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().sellerActionsApi().sellerActionsUpdateDiscountWithCondition(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountWithConditionRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long |  | 查看该参数的值,使用 [/v1/seller-actions/list] |
| `action_parameters` | `action_parameters` | io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountWithConditionRequestActionParameters |  |  |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 更新一个机械的股票 无利息分期

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/update/installment` |
| OperationId | `SellerActionsUpdateInstallment` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateInstallmentRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateInstallmentRequest.builder()
        .action_id(123L)
        .action_parameters(V1SellerActionsUpdateInstallmentRequestActionParameters.builder().build())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().sellerActionsApi().sellerActionsUpdateInstallment(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateInstallmentRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long |  | 查看该参数的值,使用 [/v1/seller-actions/list] |
| `action_parameters` | `action_parameters` | io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateInstallmentRequestActionParameters |  |  |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 更新一个机械的股票 多层次的折扣

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/update/multi-level-discount` |
| OperationId | `SellerActionsUpdateMultiLevelDiscount` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateMultiLevelDiscountRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateMultiLevelDiscountRequest.builder()
        .action_id(123L)
        .action_parameters(V1SellerActionsUpdateMultiLevelDiscountRequestActionParameters.builder().build())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().sellerActionsApi().sellerActionsUpdateMultiLevelDiscount(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateMultiLevelDiscountRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long |  | 查看该参数的值,使用 [/v1/seller-actions/list] |
| `action_parameters` | `action_parameters` | io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateMultiLevelDiscountRequestActionParameters |  |  |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 更新一个活动的机械 促销码折扣

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/update/voucher` |
| OperationId | `SellerActionsUpdateVoucher` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateVoucherRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateVoucherRequest.builder()
        .action_id(123L)
        .action_parameters(V1SellerActionsUpdateVoucherRequestActionParameters.builder().build())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().sellerActionsApi().sellerActionsUpdateVoucher(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateVoucherRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long |  | 查看该参数的值,使用 [/v1/seller-actions/list] |
| `action_parameters` | `action_parameters` | io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateVoucherRequestActionParameters |  |  |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| 400 |  |
| 403 |  |
| 404 |  |
| 409 |  |
| 500 |  |

---

## 加入商品到股

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/products/add` |
| OperationId | `SellerActionsProductsAdd` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsAddRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsAddRequest.builder()
        .action_id(123L)
        .products(List.of())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().sellerActionsApi().sellerActionsProductsAdd(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsAddRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 查看该参数的值,使用 [/v1/seller-actions/list] |
| `products` | `products` | List<io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsAddRequestProduct> | 是 | 商品信息. |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取可供股票的商品列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/products/candidates` |
| OperationId | `SellerActionsProductsCandidates` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsCandidatesRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsCandidatesRequest.builder()
        .action_id(123L)
        .cursor(123L)
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsCandidatesResponse response = client.seller().sellerActionsApi().sellerActionsProductsCandidates(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsCandidatesRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 查看该参数的值,使用 [/v1/seller-actions/list] |
| `cursor` | `cursor` | Long |  | 用于获取后续数据的游标. |
| `limit` | `limit` | Long | 是 | 答案中最多的元素. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsCandidatesResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 删除商品

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/products/delete` |
| OperationId | `SellerActionsProductsDelete` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsDeleteRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsDeleteRequest.builder()
        .action_id(123L)
        .skus(List.of())
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().sellerActionsApi().sellerActionsProductsDelete(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsDeleteRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 查看该参数的值,使用 [/v1/seller-actions/list] |
| `skus` | `skus` | List<Long> | 是 | 在Ozon系统中的商品标识符 |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取股票参与者的清单

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/products/list` |
| OperationId | `SellerActionsProductsList` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsListRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsListRequest.builder()
        .action_id(123L)
        .cursor(123L)
        .limit(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsListResponse response = client.seller().sellerActionsApi().sellerActionsProductsList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 查看该参数的值,使用 [/v1/seller-actions/list] |
| `cursor` | `cursor` | Long |  | 用于获取后续数据的游标. |
| `limit` | `limit` | Long | 是 | 答案中最多的元素. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 将该活动转移到档案中

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/archive` |
| OperationId | `SellerActionsArchive` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsArchiveRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsArchiveRequest.builder()
        .action_id(123L)
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().sellerActionsApi().sellerActionsArchive(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsArchiveRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 查看该参数的值,使用 [/v1/seller-actions/list] |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 启动或关闭操作

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/change-activity` |
| OperationId | `SellerActionsChangeActivity` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsChangeActivityRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsChangeActivityRequest.builder()
        .action_id(123L)
        .is_turn_on(true)
        .build();

// 3) 调用
OzonHttpClient.Empty response = client.seller().sellerActionsApi().sellerActionsChangeActivity(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsChangeActivityRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 查看该参数的值,使用 [/v1/seller-actions/list] |
| `is_turn_on` | `is_turn_on` | Boolean | 是 | 要启动该活动，请传 `true` |

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取股票列表

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/list` |
| OperationId | `SellerActionsList` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsListRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsListRequest.builder()
        .action_ids(List.of())
        .action_type(List.of())
        .limit(123L)
        // ... 其余字段见下方参数表
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsListResponse response = client.seller().sellerActionsApi().sellerActionsList(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsListRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_ids` | `action_ids` | List<Long> |  | 股票的标识符. |
| `action_type` | `action_type` | List<io.github.syttz.ozon4j.model.selleractions.SellerActionsListRequestActionTypeEnum> |  | 活动机械: - `DISCOUNT` 折扣; - `VOUCHER_DISCOUNT` 折扣按促销码; - `DISCOUNT_WITH_CONDITION` 折扣订单金额; - `INSTALLMENT` 无利息分期; - `IND... |
| `limit` | `limit` | Long | 是 | 页面上的值数量. |
| `offset` | `offset` | Long |  | 如果答案中错过的元素数量,例如,如果 `offset = 10`,答案将从第11个发现的元素开始. |
| `search` | `search` | String |  | 股票名称搜索. |
| `status` | `status` | List<io.github.syttz.ozon4j.model.selleractions.SellerActionsListRequestStatusEnum> |  | 股票的状态: - `ACTIVE` 活跃; - `ENDED` 完成; - `PLANNED` 计划; - `PAUSED` 暂停. |

### 响应

返回类型：`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsListResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

---

## 获取 CSV 格式的促销码文件

| 项 | 值 |
| --- | --- |
| 接口 | `POST /v1/seller-actions/voucher/get` |
| OperationId | `SellerActionsVoucherGet` |
| 服务 | `SellerActions` |

### Java 调用

```java
// 1) 构造 client（只需一次）
OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
        .clientId("你的 Client-Id")
        .apiKey("你的 Api-Key")
        .build());

// 2) 构造请求
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsVoucherGetRequest request = io.github.syttz.ozon4j.model.selleractions.V1SellerActionsVoucherGetRequest.builder()
        .action_id(123L)
        .build();

// 3) 调用
io.github.syttz.ozon4j.model.selleractions.V1SellerActionsVoucherGetResponse response = client.seller().sellerActionsApi().sellerActionsVoucherGet(request);

// 失败时抛受检异常
// try { ... } catch (OzonErrorException e) {
//     e.getHttpStatus();  e.getError().getErrorCode();
// }
```

### 请求参数

`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsVoucherGetRequest`

| 字段 | JSON 名 | 类型 | 必填 | 说明 |
| --- | --- | --- | :---: | --- |
| `action_id` | `action_id` | Long | 是 | 查看该参数的值,使用 [/v1/seller-actions/list] |

### 响应

返回类型：`io.github.syttz.ozon4j.model.selleractions.V1SellerActionsVoucherGetResponse`

### 错误响应

| 状态码 | 说明 |
| --- | --- |
| default |  |

