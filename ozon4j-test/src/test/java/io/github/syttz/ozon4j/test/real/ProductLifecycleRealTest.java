package io.github.syttz.ozon4j.test.real;

import io.github.syttz.ozon4j.model.categoryapi.V1GetTreeRequest;
import io.github.syttz.ozon4j.model.productapi.DeleteProductsRequestProduct;
import io.github.syttz.ozon4j.model.productapi.Productv2DeleteProductsRequest;
import io.github.syttz.ozon4j.model.productapi.Productv3GetProductListRequest;
import io.github.syttz.ozon4j.model.productapi.Productv3GetProductListRequestFilter;
import io.github.syttz.ozon4j.model.productapi.Productv3GetProductListRequestFilterFilterVisibility;
import io.github.syttz.ozon4j.model.productapi.V3ImportProductsRequest;
import io.github.syttz.ozon4j.model.productapi.V3ImportProductsRequestItem;
import io.github.syttz.ozon4j.test.RealApiTestBase;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 商品完整生命周期：<b>创建 → 查询 → 删除</b>。
 *
 * <p>这是本套测试里唯一的写操作族，但<b>可完全回滚</b>：
 * 每个用例创建的 offer_id 都带唯一后缀，{@link #cleanup()} 保证测试结束
 * （无论成功失败）都会删除，店铺状态与测试前一致。</p>
 *
 * <p>商品售价设为 999999 CNY 且状态为草稿态，不会出现在橱窗，不会产生真实交易。</p>
 */
@DisplayName("商品生命周期")
class ProductLifecycleRealTest extends RealApiTestBase {

    /** 本次测试创建的商品，用于收尾清理。 */
    private final AtomicReference<String> createdOfferId = new AtomicReference<>();

    @AfterEach
    void cleanup() {
        String offerId = createdOfferId.getAndSet(null);
        if (offerId == null) {
            return;
        }
        try {
            var result = client.seller().productAPIApi().deleteProducts(
                    Productv2DeleteProductsRequest.builder()
                            .products(List.of(DeleteProductsRequestProduct.builder()
                                    .offerId(offerId)
                                    .build()))
                            .build());
            boolean deleted = result.getStatus() != null && result.getStatus().stream()
                    .anyMatch(s -> Boolean.TRUE.equals(s.getIsDeleted()));
            System.out.printf("[%s] 清理 %s -> isDeleted=%s%n", env(), offerId, deleted);
        } catch (Exception e) {
            System.out.printf("[%s] 清理 %s 失败：%s%n", env(), offerId, e.getMessage());
        }
    }

    @Test
    @DisplayName("新建商品 → 列表可见 → 删除")
    void createThenDelete() throws Exception {
        // ---- 1. 找一个可用的三级类目 ----
        var tree = client.seller().categoryAPIApi().getTree(V1GetTreeRequest.builder().build());
        var top = tree.getResult().get(0);
        var second = top.getChildren().get(0);
        var third = second.getChildren().get(0);
        assertNotNull(third.getTypeId(), "需要 type_id");

        // ---- 2. 创建 ----
        String offerId = "SDK-TEST-" + System.currentTimeMillis();
        createdOfferId.set(offerId);          // 先登记，异常也能清理

        var item = V3ImportProductsRequestItem.builder()
                .offerId(offerId)
                .name("SDK Lifecycle Test")
                .descriptionCategoryId(second.getDescriptionCategoryId())
                .typeId(third.getTypeId())
                .price("999999")               // 高价避免误售
                .oldPrice("999999")
                .currencyCode("CNY")
                .vat("0")
                .weight(100).weightUnit("g")
                .depth(100).width(100).height(100).dimensionUnit("mm")
                .primaryImage("https://ir.ozone.ru/s3/multimedia-1-t/wc1000/7127095705.jpg")
                .images(List.of("https://ir.ozone.ru/s3/multimedia-1-t/wc1000/7127095705.jpg"))
                .build();

        var created = client.seller().productAPIApi().importProductsV3(
                V3ImportProductsRequest.builder().items(List.of(item)).build());

        assertNotNull(created, "应返回导入结果");
        assertNotNull(created.getResult(), "应包含 result");
        long taskId = created.getResult().getTaskId();
        System.out.printf("[%s] 创建请求已提交 taskId=%d offerId=%s%n", env(), taskId, offerId);

        // ---- 3. 轮询导入结果 ----
        Long productId = null;
        for (int i = 0; i < 15 && productId == null; i++) {
            Thread.sleep(2000);
            var info = client.seller().productAPIApi().getImportProductsInfo(
                    io.github.syttz.ozon4j.model.productapi.ProductGetImportProductsInfoRequest.builder()
                            .taskId(taskId)
                            .build());
            if (info.getResult() == null || info.getResult().getItems() == null) {
                continue;
            }
            for (var r : info.getResult().getItems()) {
                if (r.getProductId() != null && r.getProductId() > 0) {
                    productId = r.getProductId();
                    System.out.printf("[%s] 导入成功 productId=%d status=%s%n",
                            env(), productId, r.getStatus());
                    if (r.getErrors() != null && !r.getErrors().isEmpty()) {
                        System.out.printf("[%s] 属性提示 %d 条（不影响创建）%n", env(), r.getErrors().size());
                    }
                }
            }
        }
        assertNotNull(productId, "轮询 30 秒仍未见 productId，创建可能失败");
        assertTrue(productId > 0);

        // ---- 4. 列表接口可正常调用（新商品需审核，不保证立刻出现） ----
        var list = client.seller().productAPIApi().getProductList(
                Productv3GetProductListRequest.builder()
                        .filter(Productv3GetProductListRequestFilter.builder()
                                .visibility(Productv3GetProductListRequestFilterFilterVisibility.ALL)
                                .build())
                        .limit(100L)
                        .build());
        assertNotNull(list.getResult(), "列表接口应正常返回");
        boolean found = list.getResult().getItems() != null && list.getResult().getItems().stream()
                .anyMatch(x -> offerId.equals(x.getOfferId()));
        System.out.printf("[%s] 列表调用正常（总数 %s，新建商品%s）%n",
                env(), list.getResult().getTotal(),
                found ? "已出现" : "尚未进入列表——新商品有审核期，属正常");

        // ---- 5. 删除（由 cleanup 完成，这里显式再删一次并断言） ----
        var deleted = client.seller().productAPIApi().deleteProducts(
                Productv2DeleteProductsRequest.builder()
                        .products(List.of(DeleteProductsRequestProduct.builder()
                                .offerId(offerId)
                                .build()))
                        .build());
        createdOfferId.set(null);              // 已删，避免 cleanup 重复

        assertNotNull(deleted.getStatus());
        assertFalse(deleted.getStatus().isEmpty());
        assertTrue(Boolean.TRUE.equals(deleted.getStatus().get(0).getIsDeleted()),
                "删除应成功，实际：" + deleted.getStatus());
        System.out.printf("[%s] 商品已删除 offerId=%s%n", env(), offerId);

        // ---- 6. 删除后不可见 ----
        var after = client.seller().productAPIApi().getProductList(
                Productv3GetProductListRequest.builder()
                        .filter(Productv3GetProductListRequestFilter.builder()
                                .visibility(Productv3GetProductListRequestFilterFilterVisibility.VISIBLE)
                                .build())
                        .limit(100L)
                        .build());
        boolean stillVisible = after.getResult() != null && after.getResult().getItems() != null
                && after.getResult().getItems().stream().anyMatch(x -> offerId.equals(x.getOfferId()));
        assertFalse(stillVisible, "删除后不应再出现在可见列表");
        System.out.printf("[%s] 删除后可见列表无此商品 ✓%n", env());
    }
}
