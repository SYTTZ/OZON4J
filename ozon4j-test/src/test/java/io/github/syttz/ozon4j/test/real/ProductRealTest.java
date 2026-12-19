package io.github.syttz.ozon4j.test.real;

import io.github.syttz.ozon4j.model.productapi.Productv3GetProductListRequest;
import io.github.syttz.ozon4j.model.productapi.Productv3GetProductListRequestFilter;
import io.github.syttz.ozon4j.test.RealApiTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * 商品：列表、信息、价格、库存的读取链路。
 *
 * <p>只读。不创建或修改商品。</p>
 */
@DisplayName("商品")
class ProductRealTest extends RealApiTestBase {

    @Test
    @DisplayName("商品列表可解析（空店铺也应正常返回）")
    void productList() throws Exception {
        var list = client.seller().productAPIApi().getProductList(
                Productv3GetProductListRequest.builder()
                        .filter(Productv3GetProductListRequestFilter.builder()
                                .visibility(io.github.syttz.ozon4j.model.productapi.Productv3GetProductListRequestFilterFilterVisibility.ALL)
                                .build())
                        .limit(10L)
                        .build());

        assertNotNull(list, "应返回商品列表");
        assertNotNull(list.getResult(), "应包含 result");

        int total = list.getResult().getTotal() == null ? 0 : list.getResult().getTotal().intValue();
        System.out.printf("[%s] 商品总数 %d%n", env(), total);
    }

    @Test
    @DisplayName("价格信息可查询")
    void prices() throws Exception {
        var prices = client.seller().pricesStocksAPIApi().getProductInfoPrices(
                io.github.syttz.ozon4j.model.pricesstocks.Productv5GetProductInfoPricesV5Request.builder()
                        .filter(io.github.syttz.ozon4j.model.pricesstocks.Productv5Filter.builder()
                                .visibility(io.github.syttz.ozon4j.model.pricesstocks
                                        .Productv5GetProductListRequestFilterFilterVisibility.ALL)
                                .build())
                        .limit(10)
                        .build());

        assertNotNull(prices, "应返回价格信息");
        assertNotNull(prices.getItems(), "应包含 items");
        System.out.printf("[%s] 价格条目 %d 条%n", env(), prices.getItems().size());
    }

    @Test
    @DisplayName("库存信息可查询")
    void stocks() throws Exception {
        var stocks = client.seller().pricesStocksAPIApi().getProductInfoStocks(
                io.github.syttz.ozon4j.model.pricesstocks.V4GetProductInfoStocksRequest.builder()
                        .filter(io.github.syttz.ozon4j.model.pricesstocks
                                .V4GetProductInfoStocksRequestFilter.builder()
                                .build())
                        .limit(10)
                        .build());

        assertNotNull(stocks, "应返回库存信息");
        assertNotNull(stocks.getItems(), "应包含 items");
        System.out.printf("[%s] 库存条目 %d 条%n", env(), stocks.getItems().size());
    }
}
