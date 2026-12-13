package io.github.syttz.ozon4j.core.api.certificationapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.MultipartBody;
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
     * 符合要求类型的列表 (1版本)
     *
     * GET /v1/product/certificate/accordance-types
     */
    ProductProductCertificateAccordanceTypesResponse productCertificateAccordanceTypes() throws OzonErrorException, IOException;

    /**
     * 符合要求类型的列表 (2 版本)
     *
     * GET /v2/product/certificate/accordance-types/list
     */
    V2ProductCertificateAccordanceTypesResponse certificateAccordanceTypes() throws OzonErrorException, IOException;

    /**
     * 文件类型的指南
     *
     * GET /v1/product/certificate/types
     */
    ProductProductCertificateTypesResponse productCertificateTypes() throws OzonErrorException, IOException;

    /**
     * 认证类目的列表
     *
     * POST /v2/product/certification/list
     */
    V2ProductCertificationListResponse productCertificationList(V2ProductCertificationListRequest request) throws OzonErrorException, IOException;

    /**
     * 认证类目的列表
     *
     * POST /v1/product/certification/list
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v2/product/certification/list 取代。
     *
     * @deprecated 已被 /v2/product/certification/list 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    ProductProductCertificationListResponse v1ProductCertificationList(ProductProductCertificationListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取创建质量证书的参数
     *
     * POST /v2/product/certification/options
     */
    Certificationv2ProductCertificateOptionsResponse productCertificateOptions() throws OzonErrorException, IOException;

    /**
     * 获得创建质量证书的强制性参数
     *
     * POST /v2/product/certification/params
     */
    Certificationv2ProductCertificateParamsResponse productCertificateParams(Certificationv2ProductCertificateParamsRequest request) throws OzonErrorException, IOException;

    /**
     * 添加商品证书
     *
     * POST /v1/product/certificate/create
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v2/product/certificate/create 取代。
     *
     * 请求体是 multipart/form-data，用 {@code MultipartBody} 组装文件与文本分片。
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     *
     * @deprecated 已被 /v2/product/certificate/create 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    OzonHttpClient.Empty productCertificateCreate(MultipartBody request) throws OzonErrorException, IOException;

    /**
     * 创建质量证书
     *
     * POST /v2/product/certificate/create
     */
    Certificationv2ProductCertificateCreateResponse productCertificateCreate2(Certificationv2ProductCertificateCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 绑定证书到商品
     *
     * POST /v1/product/certificate/bind
     */
    ProductBooleanResponse productCertificateBind(ProductProductCertificateBindRequest request) throws OzonErrorException, IOException;

    /**
     * 删除证书
     *
     * POST /v1/product/certificate/delete
     */
    V1ProductCertificateDeleteResponse certificateDelete(V1ProductCertificateDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * 证书信息
     *
     * POST /v1/product/certificate/info
     */
    V1ProductCertificateInfoResponse certificateInfo(V1ProductCertificateInfoRequest request) throws OzonErrorException, IOException;

    /**
     * 证书列表
     *
     * POST /v1/product/certificate/list
     */
    V1ProductCertificateListResponse certificateList(V1ProductCertificateListRequest request) throws OzonErrorException, IOException;

    /**
     * 商品可能的地位列表
     *
     * POST /v1/product/certificate/product_status/list
     */
    V1ProductCertificateProductStatusListResponse productStatusList() throws OzonErrorException, IOException;

    /**
     * 获取与证书相关的商品列表
     *
     * POST /v2/product/certificate/products/list
     */
    Certificationv2ProductCertificateProductsListV2Response productCertificateProductsListV2(Certificationv2ProductCertificateProductsListV2Request request) throws OzonErrorException, IOException;

    /**
     * 附带证书的商品列表
     *
     * POST /v1/product/certificate/products/list
     */
    V1ProductCertificateProductsListResponse certificateProductsList(V1ProductCertificateProductsListRequest request) throws OzonErrorException, IOException;

    /**
     * 解除证书的关键
     *
     * POST /v1/product/certificate/unbind
     */
    V1ProductCertificateUnbindResponse certificateUnbind(V1ProductCertificateUnbindRequest request) throws OzonErrorException, IOException;

    /**
     * 证书拒绝的可能原因
     *
     * POST /v1/product/certificate/rejection_reasons/list
     */
    V1ProductCertificateRejectionReasonsListResponse rejectionReasonsList() throws OzonErrorException, IOException;

    /**
     * 证书的可能地位
     *
     * POST /v1/product/certificate/status/list
     */
    V1ProductCertificateStatusListResponse certificateStatusList() throws OzonErrorException, IOException;

}
