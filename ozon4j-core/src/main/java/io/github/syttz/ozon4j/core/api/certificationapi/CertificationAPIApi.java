package io.github.syttz.ozon4j.core.api.certificationapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
 * CertificationAPI 相关接口（由 paths 生成）
 *
 * 共 19 个同步方法，失败抛 OzonErrorException。
 */
public interface CertificationAPIApi {

    /**
     * Список типов соответствия требованиям (версия 1)
     *
     * GET /v1/product/certificate/accordance-types
     */
    ProductProductCertificateAccordanceTypesResponse productCertificateAccordanceTypes() throws OzonErrorException, IOException;

    /**
     * Список типов соответствия требованиям (версия 2)
     *
     * GET /v2/product/certificate/accordance-types/list
     */
    V2ProductCertificateAccordanceTypesResponse certificateAccordanceTypes() throws OzonErrorException, IOException;

    /**
     * Справочник типов документов
     *
     * GET /v1/product/certificate/types
     */
    ProductProductCertificateTypesResponse productCertificateTypes() throws OzonErrorException, IOException;

    /**
     * Список сертифицируемых категорий
     *
     * POST /v2/product/certification/list
     */
    V2ProductCertificationListResponse productCertificationList(V2ProductCertificationListRequest request) throws OzonErrorException, IOException;

    /**
     * Список сертифицируемых категорий
     *
     * POST /v1/product/certification/list
     */
    ProductProductCertificationListResponse v1ProductCertificationList(ProductProductCertificationListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить параметры для создания сертификата качества
     *
     * POST /v2/product/certification/options
     */
    Certificationv2ProductCertificateOptionsResponse productCertificateOptions() throws OzonErrorException, IOException;

    /**
     * Получить обязательные параметры для создания сертификата качества
     *
     * POST /v2/product/certification/params
     */
    Certificationv2ProductCertificateParamsResponse productCertificateParams(Certificationv2ProductCertificateParamsRequest request) throws OzonErrorException, IOException;

    /**
     * Добавить сертификаты для товаров
     *
     * POST /v1/product/certificate/create
     *
     * 注意：该接口请求体是 multipart/form-data，本 SDK 暂不支持，调用固定返回失败。请用通用兜底自行组装。
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    @Deprecated
    OzonHttpClient.Empty productCertificateCreate() throws OzonErrorException, IOException;

    /**
     * Создать сертификат качества
     *
     * POST /v2/product/certificate/create
     */
    Certificationv2ProductCertificateCreateResponse productCertificateCreate2(Certificationv2ProductCertificateCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Привязать сертификат к товару
     *
     * POST /v1/product/certificate/bind
     */
    ProductBooleanResponse productCertificateBind(ProductProductCertificateBindRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить сертификат
     *
     * POST /v1/product/certificate/delete
     */
    V1ProductCertificateDeleteResponse certificateDelete(V1ProductCertificateDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Информация о сертификате
     *
     * POST /v1/product/certificate/info
     */
    V1ProductCertificateInfoResponse certificateInfo(V1ProductCertificateInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Список сертификатов
     *
     * POST /v1/product/certificate/list
     */
    V1ProductCertificateListResponse certificateList(V1ProductCertificateListRequest request) throws OzonErrorException, IOException;

    /**
     * Список возможных статусов товаров
     *
     * POST /v1/product/certificate/product_status/list
     */
    V1ProductCertificateProductStatusListResponse productStatusList() throws OzonErrorException, IOException;

    /**
     * Получить список товаров, которые привязаны к сертификату
     *
     * POST /v2/product/certificate/products/list
     */
    Certificationv2ProductCertificateProductsListV2Response productCertificateProductsListV2(Certificationv2ProductCertificateProductsListV2Request request) throws OzonErrorException, IOException;

    /**
     * Список товаров, привязанных к сертификату
     *
     * POST /v1/product/certificate/products/list
     */
    V1ProductCertificateProductsListResponse certificateProductsList(V1ProductCertificateProductsListRequest request) throws OzonErrorException, IOException;

    /**
     * Отвязать товар от сертификата
     *
     * POST /v1/product/certificate/unbind
     */
    V1ProductCertificateUnbindResponse certificateUnbind(V1ProductCertificateUnbindRequest request) throws OzonErrorException, IOException;

    /**
     * Возможные причины отклонения сертификата
     *
     * POST /v1/product/certificate/rejection_reasons/list
     */
    V1ProductCertificateRejectionReasonsListResponse rejectionReasonsList() throws OzonErrorException, IOException;

    /**
     * Возможные статусы сертификатов
     *
     * POST /v1/product/certificate/status/list
     */
    V1ProductCertificateStatusListResponse certificateStatusList() throws OzonErrorException, IOException;

}
