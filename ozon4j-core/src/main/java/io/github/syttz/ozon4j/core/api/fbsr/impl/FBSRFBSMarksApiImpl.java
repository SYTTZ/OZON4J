package io.github.syttz.ozon4j.core.api.fbsr.impl;

import io.github.syttz.ozon4j.core.api.fbsr.FBSRFBSMarksApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.fbsr.Fbsv4FbsPostingShipV4Request;
import io.github.syttz.ozon4j.model.fbsr.Fbsv4FbsPostingShipV4Response;
import io.github.syttz.ozon4j.model.fbsr.V1FbsPostingProductExemplarUpdateRequest;
import io.github.syttz.ozon4j.model.fbsr.V4FbsPostingShipPackageV4Request;
import io.github.syttz.ozon4j.model.fbsr.V4FbsPostingShipPackageV4Response;
import io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarStatusV5Request;
import io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarStatusV5Response;
import io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarValidateV5Request;
import io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarValidateV5Response;
import io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarCreateOrGetV6Request;
import io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarCreateOrGetV6Response;
import io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarSetV6Request;
import java.io.IOException;

/**
 * FBSRFBSMarksApi 的默认实现（OkHttp 异步）
 */
public class FBSRFBSMarksApiImpl implements FBSRFBSMarksApi {

    private final OzonHttpClient httpClient;

    public FBSRFBSMarksApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public Fbsv4FbsPostingShipV4Response shipFbsPostingV4(Fbsv4FbsPostingShipV4Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbsr.Fbsv4FbsPostingShipV4Response.class).execute("/v4/posting/fbs/ship", request);
    }

    @Override
    public V4FbsPostingShipPackageV4Response shipFbsPostingPackage(V4FbsPostingShipPackageV4Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbsr.V4FbsPostingShipPackageV4Response.class).execute("/v4/posting/fbs/ship/package", request);
    }

    @Override
    public OzonHttpClient.Empty fbsPostingProductExemplarSetV6(V6FbsPostingProductExemplarSetV6Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v6/fbs/posting/product/exemplar/set", request);
    }

    @Override
    public V6FbsPostingProductExemplarCreateOrGetV6Response fbsPostingProductExemplarCreateOrGetV6(V6FbsPostingProductExemplarCreateOrGetV6Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbsr.V6FbsPostingProductExemplarCreateOrGetV6Response.class).execute("/v6/fbs/posting/product/exemplar/create-or-get", request);
    }

    @Override
    public V5FbsPostingProductExemplarStatusV5Response fbsPostingProductExemplarStatusV5(V5FbsPostingProductExemplarStatusV5Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarStatusV5Response.class).execute("/v5/fbs/posting/product/exemplar/status", request);
    }

    @Override
    public V5FbsPostingProductExemplarValidateV5Response fbsPostingProductExemplarValidateV5(V5FbsPostingProductExemplarValidateV5Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbsr.V5FbsPostingProductExemplarValidateV5Response.class).execute("/v5/fbs/posting/product/exemplar/validate", request);
    }

    @Override
    public OzonHttpClient.Empty fbsPostingProductExemplarUpdate(V1FbsPostingProductExemplarUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/fbs/posting/product/exemplar/update", request);
    }

}
