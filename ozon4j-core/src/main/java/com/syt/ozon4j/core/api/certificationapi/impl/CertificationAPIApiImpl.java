package com.syt.ozon4j.core.api.certificationapi.impl;

import com.syt.ozon4j.core.api.certificationapi.CertificationAPIApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateRequest;
import com.syt.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateResponse;
import com.syt.ozon4j.model.certificationapi.Certificationv2ProductCertificateOptionsResponse;
import com.syt.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsRequest;
import com.syt.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsResponse;
import com.syt.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2Request;
import com.syt.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2Response;
import com.syt.ozon4j.model.certificationapi.ProductProductCertificateAccordanceTypesResponse;
import com.syt.ozon4j.model.certificationapi.ProductProductCertificateBindRequest;
import com.syt.ozon4j.model.certificationapi.ProductProductCertificateTypesResponse;
import com.syt.ozon4j.model.certificationapi.ProductProductCertificationListRequest;
import com.syt.ozon4j.model.certificationapi.ProductProductCertificationListResponse;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateDeleteRequest;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateDeleteResponse;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateInfoRequest;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateInfoResponse;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateListRequest;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateListResponse;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateProductStatusListResponse;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateProductsListRequest;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateProductsListResponse;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateRejectionReasonsListResponse;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateStatusListResponse;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateUnbindRequest;
import com.syt.ozon4j.model.certificationapi.V1ProductCertificateUnbindResponse;
import com.syt.ozon4j.model.certificationapi.V2ProductCertificateAccordanceTypesResponse;
import com.syt.ozon4j.model.certificationapi.V2ProductCertificationListRequest;
import com.syt.ozon4j.model.certificationapi.V2ProductCertificationListResponse;
import com.syt.ozon4j.model.productapi.ProductBooleanResponse;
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
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ProductProductCertificateAccordanceTypesResponse productCertificateAccordanceTypes() throws OzonErrorException, IOException {
        return httpClient.get("/v1/product/certificate/accordance-types", com.syt.ozon4j.model.certificationapi.ProductProductCertificateAccordanceTypesResponse.class);
    }

    @Override
    public V2ProductCertificateAccordanceTypesResponse certificateAccordanceTypes() throws OzonErrorException, IOException {
        return httpClient.get("/v2/product/certificate/accordance-types/list", com.syt.ozon4j.model.certificationapi.V2ProductCertificateAccordanceTypesResponse.class);
    }

    @Override
    public ProductProductCertificateTypesResponse productCertificateTypes() throws OzonErrorException, IOException {
        return httpClient.get("/v1/product/certificate/types", com.syt.ozon4j.model.certificationapi.ProductProductCertificateTypesResponse.class);
    }

    @Override
    public V2ProductCertificationListResponse productCertificationList(V2ProductCertificationListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.V2ProductCertificationListResponse.class).execute("/v2/product/certification/list", request);
    }

    @Override
    public ProductProductCertificationListResponse v1ProductCertificationList(ProductProductCertificationListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.ProductProductCertificationListResponse.class).execute("/v1/product/certification/list", request);
    }

    @Override
    public Certificationv2ProductCertificateOptionsResponse productCertificateOptions() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.Certificationv2ProductCertificateOptionsResponse.class).execute("/v2/product/certification/options", null);
    }

    @Override
    public Certificationv2ProductCertificateParamsResponse productCertificateParams(Certificationv2ProductCertificateParamsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.Certificationv2ProductCertificateParamsResponse.class).execute("/v2/product/certification/params", request);
    }

    @Override
    public OzonHttpClient.Empty productCertificateCreate() throws OzonErrorException, IOException {
        return OzonClientImplSupport.unsupported("POST /v1/product/certificate/create");
    }

    @Override
    public Certificationv2ProductCertificateCreateResponse productCertificateCreate2(Certificationv2ProductCertificateCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.Certificationv2ProductCertificateCreateResponse.class).execute("/v2/product/certificate/create", request);
    }

    @Override
    public ProductBooleanResponse productCertificateBind(ProductProductCertificateBindRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.productapi.ProductBooleanResponse.class).execute("/v1/product/certificate/bind", request);
    }

    @Override
    public V1ProductCertificateDeleteResponse certificateDelete(V1ProductCertificateDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.V1ProductCertificateDeleteResponse.class).execute("/v1/product/certificate/delete", request);
    }

    @Override
    public V1ProductCertificateInfoResponse certificateInfo(V1ProductCertificateInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.V1ProductCertificateInfoResponse.class).execute("/v1/product/certificate/info", request);
    }

    @Override
    public V1ProductCertificateListResponse certificateList(V1ProductCertificateListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.V1ProductCertificateListResponse.class).execute("/v1/product/certificate/list", request);
    }

    @Override
    public V1ProductCertificateProductStatusListResponse productStatusList() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.V1ProductCertificateProductStatusListResponse.class).execute("/v1/product/certificate/product_status/list", null);
    }

    @Override
    public Certificationv2ProductCertificateProductsListV2Response productCertificateProductsListV2(Certificationv2ProductCertificateProductsListV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.Certificationv2ProductCertificateProductsListV2Response.class).execute("/v2/product/certificate/products/list", request);
    }

    @Override
    public V1ProductCertificateProductsListResponse certificateProductsList(V1ProductCertificateProductsListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.V1ProductCertificateProductsListResponse.class).execute("/v1/product/certificate/products/list", request);
    }

    @Override
    public V1ProductCertificateUnbindResponse certificateUnbind(V1ProductCertificateUnbindRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.V1ProductCertificateUnbindResponse.class).execute("/v1/product/certificate/unbind", request);
    }

    @Override
    public V1ProductCertificateRejectionReasonsListResponse rejectionReasonsList() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.V1ProductCertificateRejectionReasonsListResponse.class).execute("/v1/product/certificate/rejection_reasons/list", null);
    }

    @Override
    public V1ProductCertificateStatusListResponse certificateStatusList() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.certificationapi.V1ProductCertificateStatusListResponse.class).execute("/v1/product/certificate/status/list", null);
    }

}
