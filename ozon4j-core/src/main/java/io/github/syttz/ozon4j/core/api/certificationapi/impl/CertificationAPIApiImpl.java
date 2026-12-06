package io.github.syttz.ozon4j.core.api.certificationapi.impl;

import io.github.syttz.ozon4j.core.api.certificationapi.CertificationAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.MultipartBody;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateRequest;
import io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateResponse;
import io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateOptionsResponse;
import io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsRequest;
import io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsResponse;
import io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2Request;
import io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2Response;
import io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateAccordanceTypesResponse;
import io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateBindRequest;
import io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateTypesResponse;
import io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificationListRequest;
import io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificationListResponse;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateDeleteRequest;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateDeleteResponse;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateInfoRequest;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateInfoResponse;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateListRequest;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateListResponse;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductStatusListResponse;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductsListRequest;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductsListResponse;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateRejectionReasonsListResponse;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateStatusListResponse;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateUnbindRequest;
import io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateUnbindResponse;
import io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificateAccordanceTypesResponse;
import io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificationListRequest;
import io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificationListResponse;
import io.github.syttz.ozon4j.model.productapi.ProductBooleanResponse;
import java.io.IOException;

/**
 * CertificationAPIApi 的默认实现（OkHttp 异步）
 */
public class CertificationAPIApiImpl implements CertificationAPIApi {

    private final OzonHttpClient httpClient;

    public CertificationAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ProductProductCertificateAccordanceTypesResponse productCertificateAccordanceTypes() throws OzonErrorException, IOException {
        return httpClient.get("/v1/product/certificate/accordance-types", io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateAccordanceTypesResponse.class);
    }

    @Override
    public V2ProductCertificateAccordanceTypesResponse certificateAccordanceTypes() throws OzonErrorException, IOException {
        return httpClient.get("/v2/product/certificate/accordance-types/list", io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificateAccordanceTypesResponse.class);
    }

    @Override
    public ProductProductCertificateTypesResponse productCertificateTypes() throws OzonErrorException, IOException {
        return httpClient.get("/v1/product/certificate/types", io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificateTypesResponse.class);
    }

    @Override
    public V2ProductCertificationListResponse productCertificationList(V2ProductCertificationListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.V2ProductCertificationListResponse.class).execute("/v2/product/certification/list", request);
    }

    @Override
    public ProductProductCertificationListResponse v1ProductCertificationList(ProductProductCertificationListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.ProductProductCertificationListResponse.class).execute("/v1/product/certification/list", request);
    }

    @Override
    public Certificationv2ProductCertificateOptionsResponse productCertificateOptions() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateOptionsResponse.class).execute("/v2/product/certification/options", null);
    }

    @Override
    public Certificationv2ProductCertificateParamsResponse productCertificateParams(Certificationv2ProductCertificateParamsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsResponse.class).execute("/v2/product/certification/params", request);
    }

    @Override
    public OzonHttpClient.Empty productCertificateCreate(MultipartBody request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/product/certificate/create", request);
    }

    @Override
    public Certificationv2ProductCertificateCreateResponse productCertificateCreate2(Certificationv2ProductCertificateCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateResponse.class).execute("/v2/product/certificate/create", request);
    }

    @Override
    public ProductBooleanResponse productCertificateBind(ProductProductCertificateBindRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.ProductBooleanResponse.class).execute("/v1/product/certificate/bind", request);
    }

    @Override
    public V1ProductCertificateDeleteResponse certificateDelete(V1ProductCertificateDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateDeleteResponse.class).execute("/v1/product/certificate/delete", request);
    }

    @Override
    public V1ProductCertificateInfoResponse certificateInfo(V1ProductCertificateInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateInfoResponse.class).execute("/v1/product/certificate/info", request);
    }

    @Override
    public V1ProductCertificateListResponse certificateList(V1ProductCertificateListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateListResponse.class).execute("/v1/product/certificate/list", request);
    }

    @Override
    public V1ProductCertificateProductStatusListResponse productStatusList() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductStatusListResponse.class).execute("/v1/product/certificate/product_status/list", null);
    }

    @Override
    public Certificationv2ProductCertificateProductsListV2Response productCertificateProductsListV2(Certificationv2ProductCertificateProductsListV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2Response.class).execute("/v2/product/certificate/products/list", request);
    }

    @Override
    public V1ProductCertificateProductsListResponse certificateProductsList(V1ProductCertificateProductsListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateProductsListResponse.class).execute("/v1/product/certificate/products/list", request);
    }

    @Override
    public V1ProductCertificateUnbindResponse certificateUnbind(V1ProductCertificateUnbindRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateUnbindResponse.class).execute("/v1/product/certificate/unbind", request);
    }

    @Override
    public V1ProductCertificateRejectionReasonsListResponse rejectionReasonsList() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateRejectionReasonsListResponse.class).execute("/v1/product/certificate/rejection_reasons/list", null);
    }

    @Override
    public V1ProductCertificateStatusListResponse certificateStatusList() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.certificationapi.V1ProductCertificateStatusListResponse.class).execute("/v1/product/certificate/status/list", null);
    }

}
