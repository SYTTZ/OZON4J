package io.github.syttz.ozon4j.core.api.productapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
 * ProductAPI 相关接口（由 paths 生成）
 *
 * 共 20 个同步方法，失败抛 OzonErrorException。
 */
public interface ProductAPIApi {

    /**
     * Создать или обновить товар
     *
     * POST /v3/product/import
     */
    V3ImportProductsResponse importProductsV3(V3ImportProductsRequest request) throws OzonErrorException, IOException;

    /**
     * Узнать статус добавления или обновления товара
     *
     * POST /v1/product/import/info
     */
    ProductGetImportProductsInfoResponse getImportProductsInfo(ProductGetImportProductsInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Создать товар по SKU
     *
     * POST /v1/product/import-by-sku
     */
    ProductImportProductsBySKUResponse importProductsBySKU(ProductImportProductsBySKURequest request) throws OzonErrorException, IOException;

    /**
     * Обновить характеристики товара
     *
     * POST /v1/product/attributes/update
     */
    V1ProductUpdateAttributesResponse productUpdateAttributes(V1ProductUpdateAttributesRequest request) throws OzonErrorException, IOException;

    /**
     * Загрузить или обновить изображения товара
     *
     * POST /v1/product/pictures/import
     */
    Productv1ProductInfoPicturesResponse productImportPictures(Productv1ProductImportPicturesRequest request) throws OzonErrorException, IOException;

    /**
     * Загрузить или обновить изображения товара
     *
     * POST /v2/product/pictures/import
     */
    Productv2ProductInfoPicturesV2Response productImportPicturesV2(Productv2ProductImportPicturesV2Request request) throws OzonErrorException, IOException;

    /**
     * Список товаров
     *
     * POST /v3/product/list
     */
    Productv3GetProductListResponse getProductList(Productv3GetProductListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить контент-рейтинг товаров по SKU
     *
     * POST /v1/product/rating-by-sku
     */
    V1GetProductRatingBySkuResponse getProductRatingBySku(V1GetProductRatingBySkuRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о товарах по идентификаторам
     *
     * POST /v3/product/info/list
     */
    V3GetProductInfoListResponse getProductInfoList(V3GetProductInfoListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить описание характеристик товара
     *
     * POST /v4/product/info/attributes
     */
    Productv4GetProductAttributesV4Response getProductAttributesV4(Productv4GetProductAttributesV4Request request) throws OzonErrorException, IOException;

    /**
     * Получить описание товара
     *
     * POST /v1/product/info/description
     */
    ProductGetProductInfoDescriptionResponse getProductInfoDescription(ProductGetProductInfoDescriptionRequest request) throws OzonErrorException, IOException;

    /**
     * Лимиты на ассортимент, создание и обновление товаров
     *
     * POST /v4/product/info/limit
     */
    V4GetUploadQuotaResponse getUploadQuota() throws OzonErrorException, IOException;

    /**
     * Изменить артикулы товаров из системы продавца
     *
     * POST /v1/product/update/offer-id
     */
    V1ProductUpdateOfferIdResponse productUpdateOfferID(V1ProductUpdateOfferIdRequest request) throws OzonErrorException, IOException;

    /**
     * Перенести товар в архив
     *
     * POST /v1/product/archive
     */
    ProductBooleanResponse productArchive(ProductProductArchiveRequest request) throws OzonErrorException, IOException;

    /**
     * Вернуть товар из архива
     *
     * POST /v1/product/unarchive
     */
    ProductBooleanResponse productUnarchive(ProductProductUnarchiveRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить товар без SKU из архива
     *
     * POST /v2/products/delete
     */
    Productv2DeleteProductsResponse deleteProducts(Productv2DeleteProductsRequest request) throws OzonErrorException, IOException;

    /**
     * Количество подписавшихся на товар пользователей
     *
     * POST /v1/product/info/subscription
     */
    V1GetProductInfoSubscriptionResponse getProductInfoSubscription(V1GetProductInfoSubscriptionRequest request) throws OzonErrorException, IOException;

    /**
     * Получить связанные SKU
     *
     * POST /v1/product/related-sku/get
     */
    V1ProductGetRelatedSKUResponse productGetRelatedSKU(V1ProductGetRelatedSKURequest request) throws OzonErrorException, IOException;

    /**
     * Получить изображения товаров
     *
     * POST /v2/product/pictures/info
     */
    V2ProductInfoPicturesResponse productInfoPicturesV2(V2ProductInfoPicturesRequest request) throws OzonErrorException, IOException;

    /**
     * Список товаров с некорректными ОВХ
     *
     * POST /v1/product/info/wrong-volume
     */
    V1ProductInfoWrongVolumeResponse productInfoWrongVolume(V1ProductInfoWrongVolumeRequest request) throws OzonErrorException, IOException;

}
