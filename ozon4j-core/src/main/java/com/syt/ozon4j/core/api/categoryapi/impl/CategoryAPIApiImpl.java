package com.syt.ozon4j.core.api.categoryapi.impl;

import com.syt.ozon4j.core.api.categoryapi.CategoryAPIApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.categoryapi.V1GetAttributeValuesRequest;
import com.syt.ozon4j.model.categoryapi.V1GetAttributeValuesResponse;
import com.syt.ozon4j.model.categoryapi.V1GetAttributesRequest;
import com.syt.ozon4j.model.categoryapi.V1GetAttributesResponse;
import com.syt.ozon4j.model.categoryapi.V1GetProductPlacementZoneInfoRequest;
import com.syt.ozon4j.model.categoryapi.V1GetProductPlacementZoneInfoResponse;
import com.syt.ozon4j.model.categoryapi.V1GetTreeRequest;
import com.syt.ozon4j.model.categoryapi.V1GetTreeResponse;
import com.syt.ozon4j.model.categoryapi.V1SearchAttributeValuesRequest;
import com.syt.ozon4j.model.categoryapi.V1SearchAttributeValuesResponse;
import java.io.IOException;

/**
 * CategoryAPIApi 的默认实现（OkHttp 异步）
 */
public class CategoryAPIApiImpl implements CategoryAPIApi {

    private final OzonHttpClient httpClient;

    public CategoryAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1GetTreeResponse getTree(V1GetTreeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.categoryapi.V1GetTreeResponse.class).execute("/v1/description-category/tree", request);
    }

    @Override
    public V1GetAttributesResponse getAttributes(V1GetAttributesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.categoryapi.V1GetAttributesResponse.class).execute("/v1/description-category/attribute", request);
    }

    @Override
    public V1GetAttributeValuesResponse getAttributeValues(V1GetAttributeValuesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.categoryapi.V1GetAttributeValuesResponse.class).execute("/v1/description-category/attribute/values", request);
    }

    @Override
    public V1SearchAttributeValuesResponse searchAttributeValues(V1SearchAttributeValuesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.categoryapi.V1SearchAttributeValuesResponse.class).execute("/v1/description-category/attribute/values/search", request);
    }

    @Override
    public V1GetProductPlacementZoneInfoResponse getProductPlacementZoneInfo(V1GetProductPlacementZoneInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.categoryapi.V1GetProductPlacementZoneInfoResponse.class).execute("/v1/product/placement-zone/info", request);
    }

}
