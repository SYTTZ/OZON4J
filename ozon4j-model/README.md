# ozon4j-model

Ozon Seller API 的**数据模型**：2422 个 POJO + 371 个枚举，
由 `ozon4j-generator` 从官方 swagger 自动生成，**请勿手工修改**。

## 引入

```xml
<dependency>
    <groupId>io.github.syttz</groupId>
    <artifactId>ozon4j-model</artifactId>
    <version>0.2.3</version>
</dependency>
```

通常不需要单独引入——`ozon4j-core` 会传递依赖它。

## 按业务域分包

58 个包，按 swagger 的 tag 划分，类名与包名均可从接口文档对照：

```
io.github.syttz.ozon4j.model
├── sellerinfo/      卖家信息
├── productapi/      商品
├── pricesstocks/    价格与库存
├── deliveryfbs/      FBS 配送
├── deliveryfbp/      FBP 跨境配送
├── fbo/              FBO
├── fbs/              FBS
├── certificationapi/ 证书
├── categoryapi/     类目
├── warehouseapi/    仓库
├── financeapi/      财务
├── reportapi/       报表
├── analyticsapi/    分析
├── chatapi/         客服聊天
├── reviewapibeta/   评价
├── supplyorder/     供货单
└── shared/          未被任何接口引用的类型
```

每个包内还有 `<Tag>Api` 对应的 `Request` / `Response` 类，
例如 `postingFbsList` 接口对应 `Postingv3PostingFbsListRequest` 与 `Postingv3PostingFbsListResponse`。

命名保留了路径信息：`v3` + 路径段首字母大写，
所以 `/v3/posting/fbs/list` → `Postingv3PostingFbsListResponse`。

## POJO 风格

使用 Lombok，四个注解固定出现：

```java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SellerInfoResponseRating {

    @JsonProperty("value_type")     // 永远保留原始 JSON 字段名
    private SellerInfoResponseRatingTypeEnum valueType;
}
```

要点：

| 项 | 说明 |
| --- | --- |
| `@JsonIgnoreProperties(ignoreUnknown = true)` | Ozon 随时加字段，不能因为新字段导致反序列化失败 |
| `@JsonProperty` | 每个字段都标注，保留 `snake_case` 原名 |
| Lombok | **仅编译期**（`provided`），使用者的项目不需要引入 Lombok |
| `@Builder` | 构造请求时最方便 |

## 枚举

所有枚举都是「可精确往返」的写法：

```java
public enum RatingStatusEnum {
    UNKNOWN("UNKNOWN"),
    OK("OK");

    @JsonValue
    private final String value;

    @JsonCreator
    public static RatingStatusEnum fromValue(String value) { ... }
}
```

未知值如何处理取决于生成时的判断——多数枚举带 `UNKNOWN` 兜底，
避免 Ozon 新增枚举值导致整个响应解析失败。

## 类型映射

| swagger 类型 | Java 类型 |
| --- | --- |
| `integer` / `int64` | `Long` |
| `string` / `date-time` | `OffsetDateTime` |
| `string` / `date` | `LocalDate` |
| `object`（无 properties） | `Map<String, Object>` |
| `array` | `List<T>` |
| 二进制（`format: binary`） | `byte[]` |

跨包引用统一用**全限定名**，避免 2400 多个类「同名不同包」的 import 冲突。

## 中文 Javadoc

字段注释来自官方文档的俄文描述，已通过机器翻译成中文（4494 条译文）。
**关键业务含义建议对照[官方文档](https://docs.ozon.ru/api/seller/)**，
机器翻译对术语把握有限。

## 不要手工修改

本模块的文件全部由生成器产出，手改会在下次生成时被覆盖。
需要调整时改生成器或 `swagger.json`：

```bash
./ozon4j-generator/generate.sh --models-only --clean
```

## 相关

- [ozon4j-core](../ozon4j-core/) —— 使用这些模型的客户端
- [ozon4j-generator](../ozon4j-generator/) —— 生成本模块的工具
- [接口文档](../docs/api/) —— 497 个接口说明
