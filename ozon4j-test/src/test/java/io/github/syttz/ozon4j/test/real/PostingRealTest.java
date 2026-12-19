package io.github.syttz.ozon4j.test.real;

import io.github.syttz.ozon4j.test.RealApiTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * 订单与配送（FBS / FBO / FBP）：只读查询链路。
 *
 * <p>只读。不创建、不发货、不改订单状态——这些操作不可回滚。</p>
 */
@DisplayName("订单与配送")
class PostingRealTest extends RealApiTestBase {

    @Test
    @DisplayName("FBS 订单列表可解析（v4）")
    void fbsList() throws Exception {
        var list = client.seller().fbsApi().postingFbsList(
                io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListRequest.builder()
                        .sortDir(io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListRequestSortDirEnum.ASC)
                        .filter(io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListRequestFilter.builder()
                                .since(java.time.OffsetDateTime.now().minusDays(30))
                                .to(java.time.OffsetDateTime.now())
                                .build())
                        .limit(10L)
                                                .with(io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListRequestWith.builder().build())
                        .build());

        assertNotNull(list, "应返回 FBS 订单列表");
        assertNotNull(list.getPostings(), "应包含 postings");

        System.out.printf("[%s] FBS 订单 %d 条%n", env(), list.getPostings().size());
    }

    @Test
    @DisplayName("FBS 取消原因可查询")
    void fbsCancelReasons() throws Exception {
        var reasons = client.seller().fbsApi().getPostingFbsCancelReasonList();
        assertNotNull(reasons, "应返回取消原因");
        System.out.printf("[%s] FBS 取消原因查询成功%n", env());
    }

    @Test
    @DisplayName("FBO 订单取消原因可查询")
    void fboCancelReasons() throws Exception {
        var reasons = client.seller().fboApi().getPostingFboCancelReasonList();
        assertNotNull(reasons, "应返回取消原因");
        System.out.printf("[%s] FBO 取消原因查询成功%n", env());
    }

    @Test
    @DisplayName("FBP 跨境仓库列表可解析")
    void fbpWarehouseList() throws Exception {
        var list = client.seller().deliveryFBPDraftApi().fbpWarehouseList();
        assertNotNull(list, "应返回 FBP 仓库");
        System.out.printf("[%s] FBP 仓库查询成功%n", env());
    }

    @Test
    @DisplayName("未支付订单的商品列表可查询")
    void unpaidLegalProductList() throws Exception {
        var list = client.seller().fbsApi().unpaidLegalProductList(
                io.github.syttz.ozon4j.model.fbs.V1PostingUnpaidLegalProductListRequest.builder()
                        .limit(10)
                        .build());
        assertNotNull(list, "应返回结果");
        System.out.printf("[%s] 未支付订单商品查询成功%n", env());
    }
}
