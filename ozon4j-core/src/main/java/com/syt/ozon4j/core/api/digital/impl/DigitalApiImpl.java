package com.syt.ozon4j.core.api.digital.impl;

import com.syt.ozon4j.core.api.digital.DigitalApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.digital.V1ListPostingCodesRequest;
import com.syt.ozon4j.model.digital.V1ListPostingCodesResponse;
import com.syt.ozon4j.model.digital.V1StocksImportRequest;
import com.syt.ozon4j.model.digital.V1StocksImportResponse;
import com.syt.ozon4j.model.digital.V1UploadPostingCodesRequest;
import com.syt.ozon4j.model.digital.V1UploadPostingCodesResponse;
import java.io.IOException;

/**
 * DigitalApi 的默认实现（OkHttp 异步）
 */
public class DigitalApiImpl implements DigitalApi {

    private final OzonHttpClient httpClient;

    public DigitalApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1UploadPostingCodesResponse uploadPostingCodes(V1UploadPostingCodesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.digital.V1UploadPostingCodesResponse.class).execute("/v1/posting/digital/codes/upload", request);
    }

    @Override
    public V1ListPostingCodesResponse listPostingCodes(V1ListPostingCodesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.digital.V1ListPostingCodesResponse.class).execute("/v1/posting/digital/list", request);
    }

    @Override
    public V1StocksImportResponse stocksImport(V1StocksImportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.digital.V1StocksImportResponse.class).execute("/v1/product/digital/stocks/import", request);
    }

}
