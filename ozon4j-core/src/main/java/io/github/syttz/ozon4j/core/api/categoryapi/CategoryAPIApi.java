package io.github.syttz.ozon4j.core.api.categoryapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.categoryapi.V1GetAttributeValuesRequest;
import io.github.syttz.ozon4j.model.categoryapi.V1GetAttributeValuesResponse;
import io.github.syttz.ozon4j.model.categoryapi.V1GetAttributesRequest;
import io.github.syttz.ozon4j.model.categoryapi.V1GetAttributesResponse;
import io.github.syttz.ozon4j.model.categoryapi.V1GetProductPlacementZoneInfoRequest;
import io.github.syttz.ozon4j.model.categoryapi.V1GetProductPlacementZoneInfoResponse;
import io.github.syttz.ozon4j.model.categoryapi.V1GetTreeRequest;
import io.github.syttz.ozon4j.model.categoryapi.V1GetTreeResponse;
import io.github.syttz.ozon4j.model.categoryapi.V1SearchAttributeValuesRequest;
import io.github.syttz.ozon4j.model.categoryapi.V1SearchAttributeValuesResponse;
import java.io.IOException;

/**
 * CategoryAPI 相关接口（由 paths 生成）
 *
 * 共 5 个同步方法，失败抛 OzonErrorException。
 */
public interface CategoryAPIApi {

    /**
     * 商品类型和类型的树
     *
     * POST /v1/description-category/tree
     */
    V1GetTreeResponse getTree(V1GetTreeRequest request) throws OzonErrorException, IOException;

    /**
     * 类目的特性列表
     *
     * POST /v1/description-category/attribute
     */
    V1GetAttributesResponse getAttributes(V1GetAttributesRequest request) throws OzonErrorException, IOException;

    /**
     * 标志值指南
     *
     * POST /v1/description-category/attribute/values
     */
    V1GetAttributeValuesResponse getAttributeValues(V1GetAttributeValuesRequest request) throws OzonErrorException, IOException;

    /**
     * 根据描述的参考值搜索
     *
     * POST /v1/description-category/attribute/values/search
     */
    V1SearchAttributeValuesResponse searchAttributeValues(V1SearchAttributeValuesRequest request) throws OzonErrorException, IOException;

    /**
     * 在交付前获得 SKU 货物放置区
     *
     * POST /v1/product/placement-zone/info
     */
    V1GetProductPlacementZoneInfoResponse getProductPlacementZoneInfo(V1GetProductPlacementZoneInfoRequest request) throws OzonErrorException, IOException;

}
