# ozon4j-test

Ozon SDK 的**测试支持模块**：连真实 Ozon / LOTMI 环境，按业务域验证接口。

| 能力 | 类 | 用途 |
| --- | --- | --- |
| **真实环境连接** | `OzonSandbox` | 读取凭据，连生产 / LOTMI / 沙箱 |
| **全接口扫描** | `OzonApiSweeper` | 反射调用全部 497 个方法并归类结果 |
| **业务域测试** | `test/real/` 下的 6 个类 | 按业务域验证真实业务链路 |

测试策略：**以真实环境为主，沙箱为辅，不使用假服务器**。

## 引入

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-test</artifactId>
    <version>0.2.3</version>
    <scope>test</scope>
</dependency>
```

## 业务域测试

`src/test/java/io/github/syttz/ozon4j/test/real/` 下按业务域组织，全部连真实环境：

| 测试类 | 覆盖 |
| --- | --- |
| `SellerInfoRealTest` | 卖家资料、账户币种、API Key 角色、卖家评级 |
| `CategoryRealTest` | 三级类目树、type_id 查找、属性列表 |
| `ProductRealTest` | 商品列表、价格、库存 |
| `WarehouseRealTest` | 仓库列表 v2、配送方式、无效商品仓库 |
| `PostingRealTest` | FBS/FBO/FBP 订单与取消原因 |
| `FinanceRealTest` | 财务应计类型、报表列表与创建 |
| **`ProductLifecycleRealTest`** | **商品完整生命周期：创建 → 轮询导入结果 → 列表 → 删除** |

共同基类 `RealApiTestBase` 负责读凭据、建客户端。未配置凭据时**整类跳过**。

### 写操作：可完整回滚

除只读用例，只有 `ProductLifecycleRealTest` 会写数据，且**完全可回滚**：

1. 创建商品（offer_id 带唯一时间戳，售价 999999 CNY 避免误售）
2. 轮询导入结果拿到 product_id
3. 删除商品并断言 `isDeleted=true`
4. `@AfterEach` 兜底清理——**用例失败也保证删除**

实测每次跑完店铺商品总数回到 0。

不可回滚的操作（改价格、发货、订单状态变更）不做。

### 运行

```bash
# 只跑某个业务域
mvn test -Dtest='CategoryRealTest'

# 全部真实测试
mvn test -Dtest='*RealTest'
```

## 连真实 Performance API

`PerformanceRealTest` 用真实凭据验证 Performance API（营销/广告）的只读接口：
令牌获取与缓存复用、限额接口、活动列表。

在**本模块目录**创建 `performance.properties`（已 gitignore）：

```properties
client.id=你的 performance client_id
client.secret=你的 performance client_secret
```

凭据在 Ozon 卖家后台 → 设置 → API 密钥 → **Performance** 页签创建，
与 Seller 的 `Client-Id` / `Api-Key` 不是同一套。

```bash
mvn test -Dtest='PerformanceRealTest'
```

未配置凭据时该测试类自动跳过。

## 连真实 Ozon 沙箱

`OzonSandbox` 也可以连官方沙箱做实验，但**沙箱前置了 `__rr` 人机校验**，普通 HTTP 客户端常被 307 拦截，因此在可用性上不如直接连 LOTMI 生产环境。

### ⚠️ 凭据安全

**不要把 Client ID / Secret 写进代码或提交到仓库。** 泄露后请立刻到
[Ozon 卖家后台](https://seller.ozon.ru) 重置。

### 配置凭据

在**本模块目录**创建 `sandbox.properties`（即 `ozon4j-test/sandbox.properties`）：

```properties
client.id=your-client-id
client.secret=your-client-secret
# 可选，默认就是官方沙箱
# base.url=https://api-seller-sandbox.ozon.ru
```

该文件已被 `.gitignore` 忽略（规则 `**/sandbox.properties`），不会进入版本库。

> 也支持环境变量 `OZON_SANDBOX_CLIENT_ID` / `OZON_SANDBOX_CLIENT_SECRET`（CI 用），
> 但本地开发优先用上面这个文件。

### 用法

```java
import io.github.syttz.ozon4j.test.OzonSandbox;

try (OzonSandbox sandbox = OzonSandbox.open()) {   // 自动读取 sandbox.properties
    OzonClient client = sandbox.client();
    var info = client.sellerInfoApi().sellerInfo();
    System.out.println(info.getCompany().getName());
}
```

指定 HTTP 实现：

```java
try (OzonSandbox sandbox = OzonSandbox.open(HttpClientKind.OK_HTTP)) {
    ...
}
```

### 凭据加载顺序

1. `sandbox.properties`（依次找：当前目录 → `ozon4j-test/` → 上一级）
2. 环境变量 `OZON_SANDBOX_CLIENT_ID` + `OZON_SANDBOX_CLIENT_SECRET`

都没有时 `open()` 会抛出带指引的异常。

### OAuth 换取令牌

沙箱走 OAuth2 client_credentials，`OzonSandbox` 内部会调用：

```
POST https://api-seller-sandbox.ozon.ru/oauth/token
Content-Type: application/x-www-form-urlencoded

grant_type=client_credentials&client_id=...&client_secret=...
```

拿到 `access_token` 后用 `Authorization: Bearer <token>` 访问 API。
SDK 侧通过 `OzonClientConfig.accessToken(...)` 支持这种鉴权。

### 已知限制

| 项 | 说明 |
| --- | --- |
| **人机校验** | 沙箱前置 `__rr` 反爬，非浏览器客户端可能收到 **307** 而非 API 响应 |
| 网络依赖 | 需要能访问 `api-seller-sandbox.ozon.ru` |
| 数据不稳定 | 沙箱数据会变，不适合做确定性断言 |

遇到 307 时 `OzonSandbox` 会抛 `IllegalStateException` 并说明原因，不会静默失败。
这种情况下改用 `api-seller.lotmi.cn` 或 `api-seller.ozon.ru`——两者没有这个校验。

## 全接口扫描

`OzonApiSweeper` 反射遍历 `OzonClient` 的 58 个服务、497 个方法，逐个真实调用一次，
并按结果归类。适合在不写几百个测试的前提下，一次性摸清 SDK 与服务端的兼容情况。

### 用法

```java
var creds = OzonSandbox.loadCredentials().orElseThrow();

SweepResult result = OzonApiSweeper.of(OzonApiSweeper.builder()
        .credentials(creds.clientId(), creds.clientSecret())
        .baseUrl("https://api-seller.lotmi.cn")
        .ratePerSecond(20)                       // 实测安全上限
        .listener((done, total, label, category) -> { })   // 可选进度回调
        .build())
        .sweep();

System.out.println(result.summary());
result.byCategory("GONE_404").forEach(System.out::println);   // 已下线的接口
```

### 结果分类

| 分类 | 含义 |
| --- | --- |
| `OK` | 2xx 且响应被正确反序列化 |
| `PARAM_400` | 参数校验失败。**请求已正确到达服务端**，只是缺业务数据（如不存在的 SupplyId） |
| `GONE_404` | 服务端已下线（HTTP 层 `404 page not found`） |
| `NOTFOUND_404` | 资源不存在（gRPC 层 not found，接口本身还在） |
| `AUTH_403` | 该账户无此接口权限 |
| `RATE_429` | 限流；默认退避 2 秒重试一次 |

### 限速

**默认 20 req/s**，这是实测的安全上限：

| 并发 | 总量 | 结果 |
| --- | --- | --- |
| 10 | 100 | 全部 200 |
| 20 | 100 | 全部 200 |
| 40 | 200 | 133 个 200 + 67 个 429 |

### 安全提醒

扫描会**真实调用所有接口，包括写操作**。请只用测试店铺。
若店铺没有商品/订单/供应链数据，大量接口会返回 `PARAM_400`——
这属于测试数据不足，不是 SDK 缺陷。

### 实测结论（497 个方法）

```
OK              50   真实返回并解析
PARAM_400      390   缺业务数据（空店铺）
GONE_404        25   官方已下线，生成器已加 @deprecated
AUTH_403        23   该账户无权限
RATE_429         5   接口级独立配额
NOTFOUND_404     2
HTTP_500         1
```

## 说明

本模块与 `ozon4j-core` 是单向依赖（`test → core`）。
`ozon4j-core` 自己的单元测试使用 MockWebServer（第三方库），保证 core 的测试零网络、
不依赖其他模块；本模块只做真实环境验证，两者互补。
