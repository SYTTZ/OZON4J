package io.github.syttz.ozon4j.test.real;

import io.github.syttz.ozon4j.test.RealApiTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * 仓库与配送方式：FBS 发货流程的前置查询。
 *
 * <p>只读。不创建或删除仓库。</p>
 */
@DisplayName("仓库与配送")
class WarehouseRealTest extends RealApiTestBase {

    @Test
    @DisplayName("仓库列表可解析（v2）")
    void warehouseListV2() throws Exception {
        var list = client.seller().warehouseAPIApi().warehouseListV2(
                io.github.syttz.ozon4j.model.warehouseapi.V2WarehouseListV2Request.builder().build());

        assertNotNull(list, "应返回仓库列表");
        assertNotNull(list.getWarehouses(), "应包含 warehouses");

        System.out.printf("[%s] 仓库 %d 个%n", env(), list.getWarehouses().size());
        if (!list.getWarehouses().isEmpty()) {
            var wh = list.getWarehouses().get(0);
            System.out.printf("[%s] 首个仓库：%s%n", env(), wh.getWarehouseId());
        }
    }

    @Test
    @DisplayName("配送方式列表可解析（v2）")
    void deliveryMethodListV2() throws Exception {
        var list = client.seller().warehouseAPIApi().deliveryMethodListV2(
                io.github.syttz.ozon4j.model.warehouseapi.V2DeliveryMethodListV2Request.builder()
                        .limit(10L)
                        .build());

        assertNotNull(list, "应返回配送方式");
        assertNotNull(list.getDeliveryMethods(), "应包含 delivery_methods");
        System.out.printf("[%s] 配送方式查询成功%n", env());
    }

    @Test
    @DisplayName("无效商品仓库查询可解析")
    void warehouseWithInvalidProducts() throws Exception {
        var list = client.seller().warehouseAPIApi().warehouseWithInvalidProducts();
        assertNotNull(list, "应返回结果");
        System.out.printf("[%s] 无效商品仓库查询成功%n", env());
    }
}
