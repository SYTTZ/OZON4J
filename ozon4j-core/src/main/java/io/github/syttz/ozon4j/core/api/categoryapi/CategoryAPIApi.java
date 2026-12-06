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
     * Дерево категорий и типов товаров
     *
     * POST /v1/description-category/tree
     */
    V1GetTreeResponse getTree(V1GetTreeRequest request) throws OzonErrorException, IOException;

    /**
     * Список характеристик категории
     *
     * POST /v1/description-category/attribute
     */
    V1GetAttributesResponse getAttributes(V1GetAttributesRequest request) throws OzonErrorException, IOException;

    /**
     * Справочник значений характеристики
     *
     * POST /v1/description-category/attribute/values
     */
    V1GetAttributeValuesResponse getAttributeValues(V1GetAttributeValuesRequest request) throws OzonErrorException, IOException;

    /**
     * Поиск по справочным значениям характеристики
     *
     * POST /v1/description-category/attribute/values/search
     */
    V1SearchAttributeValuesResponse searchAttributeValues(V1SearchAttributeValuesRequest request) throws OzonErrorException, IOException;

    /**
     * Получить зоны размещения товаров по SKU перед поставкой
     *
     * POST /v1/product/placement-zone/info
     */
    V1GetProductPlacementZoneInfoResponse getProductPlacementZoneInfo(V1GetProductPlacementZoneInfoRequest request) throws OzonErrorException, IOException;

}
