package io.github.syttz.ozon4j.core.api.productapi.impl;

import io.github.syttz.ozon4j.core.api.productapi.ProductAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.productapi.ProductBooleanResponse;
import io.github.syttz.ozon4j.model.productapi.ProductGetImportProductsInfoRequest;
import io.github.syttz.ozon4j.model.productapi.ProductGetImportProductsInfoResponse;
import io.github.syttz.ozon4j.model.productapi.ProductGetProductInfoDescriptionRequest;
import io.github.syttz.ozon4j.model.productapi.ProductGetProductInfoDescriptionResponse;
import io.github.syttz.ozon4j.model.productapi.ProductImportProductsBySKURequest;
import io.github.syttz.ozon4j.model.productapi.ProductImportProductsBySKUResponse;
import io.github.syttz.ozon4j.model.productapi.ProductProductArchiveRequest;
import io.github.syttz.ozon4j.model.productapi.ProductProductUnarchiveRequest;
import io.github.syttz.ozon4j.model.productapi.Productv1ProductImportPicturesRequest;
import io.github.syttz.ozon4j.model.productapi.Productv1ProductInfoPicturesResponse;
import io.github.syttz.ozon4j.model.productapi.Productv2DeleteProductsRequest;
import io.github.syttz.ozon4j.model.productapi.Productv2DeleteProductsResponse;
import io.github.syttz.ozon4j.model.productapi.Productv2ProductImportPicturesV2Request;
import io.github.syttz.ozon4j.model.productapi.Productv2ProductInfoPicturesV2Response;
import io.github.syttz.ozon4j.model.productapi.Productv3GetProductListRequest;
import io.github.syttz.ozon4j.model.productapi.Productv3GetProductListResponse;
import io.github.syttz.ozon4j.model.productapi.Productv4GetProductAttributesV4Request;
import io.github.syttz.ozon4j.model.productapi.Productv4GetProductAttributesV4Response;
import io.github.syttz.ozon4j.model.productapi.V1GetProductInfoSubscriptionRequest;
import io.github.syttz.ozon4j.model.productapi.V1GetProductInfoSubscriptionResponse;
import io.github.syttz.ozon4j.model.productapi.V1GetProductRatingBySkuRequest;
import io.github.syttz.ozon4j.model.productapi.V1GetProductRatingBySkuResponse;
import io.github.syttz.ozon4j.model.productapi.V1ProductGetRelatedSKURequest;
import io.github.syttz.ozon4j.model.productapi.V1ProductGetRelatedSKUResponse;
import io.github.syttz.ozon4j.model.productapi.V1ProductInfoWrongVolumeRequest;
import io.github.syttz.ozon4j.model.productapi.V1ProductInfoWrongVolumeResponse;
import io.github.syttz.ozon4j.model.productapi.V1ProductUpdateAttributesRequest;
import io.github.syttz.ozon4j.model.productapi.V1ProductUpdateAttributesResponse;
import io.github.syttz.ozon4j.model.productapi.V1ProductUpdateOfferIdRequest;
import io.github.syttz.ozon4j.model.productapi.V1ProductUpdateOfferIdResponse;
import io.github.syttz.ozon4j.model.productapi.V2ProductInfoPicturesRequest;
import io.github.syttz.ozon4j.model.productapi.V2ProductInfoPicturesResponse;
import io.github.syttz.ozon4j.model.productapi.V3GetProductInfoListRequest;
import io.github.syttz.ozon4j.model.productapi.V3GetProductInfoListResponse;
import io.github.syttz.ozon4j.model.productapi.V3ImportProductsRequest;
import io.github.syttz.ozon4j.model.productapi.V3ImportProductsResponse;
import io.github.syttz.ozon4j.model.productapi.V4GetUploadQuotaResponse;
import java.io.IOException;

/**
 * ProductAPIApi 的默认实现（OkHttp 异步）
 */
public class ProductAPIApiImpl implements ProductAPIApi {

    private final OzonHttpClient httpClient;

    public ProductAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V3ImportProductsResponse importProductsV3(V3ImportProductsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.V3ImportProductsResponse.class).execute("/v3/product/import", request);
    }

    @Override
    public ProductGetImportProductsInfoResponse getImportProductsInfo(ProductGetImportProductsInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.ProductGetImportProductsInfoResponse.class).execute("/v1/product/import/info", request);
    }

    @Override
    public ProductImportProductsBySKUResponse importProductsBySKU(ProductImportProductsBySKURequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.ProductImportProductsBySKUResponse.class).execute("/v1/product/import-by-sku", request);
    }

    @Override
    public V1ProductUpdateAttributesResponse productUpdateAttributes(V1ProductUpdateAttributesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.V1ProductUpdateAttributesResponse.class).execute("/v1/product/attributes/update", request);
    }

    @Override
    public Productv1ProductInfoPicturesResponse productImportPictures(Productv1ProductImportPicturesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.Productv1ProductInfoPicturesResponse.class).execute("/v1/product/pictures/import", request);
    }

    @Override
    public Productv2ProductInfoPicturesV2Response productImportPicturesV2(Productv2ProductImportPicturesV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.Productv2ProductInfoPicturesV2Response.class).execute("/v2/product/pictures/import", request);
    }

    @Override
    public Productv3GetProductListResponse getProductList(Productv3GetProductListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.Productv3GetProductListResponse.class).execute("/v3/product/list", request);
    }

    @Override
    public V1GetProductRatingBySkuResponse getProductRatingBySku(V1GetProductRatingBySkuRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.V1GetProductRatingBySkuResponse.class).execute("/v1/product/rating-by-sku", request);
    }

    @Override
    public V3GetProductInfoListResponse getProductInfoList(V3GetProductInfoListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.V3GetProductInfoListResponse.class).execute("/v3/product/info/list", request);
    }

    @Override
    public Productv4GetProductAttributesV4Response getProductAttributesV4(Productv4GetProductAttributesV4Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.Productv4GetProductAttributesV4Response.class).execute("/v4/product/info/attributes", request);
    }

    @Override
    public ProductGetProductInfoDescriptionResponse getProductInfoDescription(ProductGetProductInfoDescriptionRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.ProductGetProductInfoDescriptionResponse.class).execute("/v1/product/info/description", request);
    }

    @Override
    public V4GetUploadQuotaResponse getUploadQuota() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.V4GetUploadQuotaResponse.class).execute("/v4/product/info/limit", null);
    }

    @Override
    public V1ProductUpdateOfferIdResponse productUpdateOfferID(V1ProductUpdateOfferIdRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.V1ProductUpdateOfferIdResponse.class).execute("/v1/product/update/offer-id", request);
    }

    @Override
    public ProductBooleanResponse productArchive(ProductProductArchiveRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.ProductBooleanResponse.class).execute("/v1/product/archive", request);
    }

    @Override
    public ProductBooleanResponse productUnarchive(ProductProductUnarchiveRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.ProductBooleanResponse.class).execute("/v1/product/unarchive", request);
    }

    @Override
    public Productv2DeleteProductsResponse deleteProducts(Productv2DeleteProductsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.Productv2DeleteProductsResponse.class).execute("/v2/products/delete", request);
    }

    @Override
    public V1GetProductInfoSubscriptionResponse getProductInfoSubscription(V1GetProductInfoSubscriptionRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.V1GetProductInfoSubscriptionResponse.class).execute("/v1/product/info/subscription", request);
    }

    @Override
    public V1ProductGetRelatedSKUResponse productGetRelatedSKU(V1ProductGetRelatedSKURequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.V1ProductGetRelatedSKUResponse.class).execute("/v1/product/related-sku/get", request);
    }

    @Override
    public V2ProductInfoPicturesResponse productInfoPicturesV2(V2ProductInfoPicturesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.V2ProductInfoPicturesResponse.class).execute("/v2/product/pictures/info", request);
    }

    @Override
    public V1ProductInfoWrongVolumeResponse productInfoWrongVolume(V1ProductInfoWrongVolumeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.productapi.V1ProductInfoWrongVolumeResponse.class).execute("/v1/product/info/wrong-volume", request);
    }

}
