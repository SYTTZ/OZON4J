package io.github.syttz.ozon4j.core.api.selleractions;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsArchiveRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsChangeActivityRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountResponse;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountWithConditionRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateDiscountWithConditionResponse;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateInstallmentRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateInstallmentResponse;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountResponse;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateVoucherRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsCreateVoucherResponse;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsListRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsListResponse;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsAddRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsCandidatesRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsCandidatesResponse;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsDeleteRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsListRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsProductsListResponse;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountWithConditionRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateInstallmentRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateMultiLevelDiscountRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsUpdateVoucherRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsVoucherGetRequest;
import io.github.syttz.ozon4j.model.selleractions.V1SellerActionsVoucherGetResponse;
import java.io.IOException;

/**
 * SellerActions 相关接口（由 paths 生成）
 *
 * 共 18 个同步方法，失败抛 OzonErrorException。
 */
public interface SellerActionsApi {

    /**
     * Создать акцию с механикой «Скидка»
     *
     * POST /v1/seller-actions/create/discount
     */
    V1SellerActionsCreateDiscountResponse sellerActionsCreateDiscount(V1SellerActionsCreateDiscountRequest request) throws OzonErrorException, IOException;

    /**
     * Создать акцию с механикой «Скидка от суммы заказа»
     *
     * POST /v1/seller-actions/create/discount-with-condition
     */
    V1SellerActionsCreateDiscountWithConditionResponse sellerActionsCreateDiscountWithCondition(V1SellerActionsCreateDiscountWithConditionRequest request) throws OzonErrorException, IOException;

    /**
     * Создать акцию с механикой «Беспроцентная рассрочка»
     *
     * POST /v1/seller-actions/create/installment
     */
    V1SellerActionsCreateInstallmentResponse sellerActionsCreateInstallment(V1SellerActionsCreateInstallmentRequest request) throws OzonErrorException, IOException;

    /**
     * Создать акцию с механикой «Многоуровневая скидка от суммы»
     *
     * POST /v1/seller-actions/create/multi-level-discount
     */
    V1SellerActionsCreateMultiLevelDiscountResponse sellerActionsCreateMultiLevelDiscount(V1SellerActionsCreateMultiLevelDiscountRequest request) throws OzonErrorException, IOException;

    /**
     * Создать акцию с механикой «Скидка по промокоду»
     *
     * POST /v1/seller-actions/create/voucher
     */
    V1SellerActionsCreateVoucherResponse sellerActionsCreateVoucher(V1SellerActionsCreateVoucherRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить акцию с механикой «Скидка»
     *
     * POST /v1/seller-actions/update/discount
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty sellerActionsUpdateDiscount(V1SellerActionsUpdateDiscountRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить акцию с механикой «Скидка от суммы заказа»
     *
     * POST /v1/seller-actions/update/discount-with-condition
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty sellerActionsUpdateDiscountWithCondition(V1SellerActionsUpdateDiscountWithConditionRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить акцию с механикой «Беспроцентная рассрочка»
     *
     * POST /v1/seller-actions/update/installment
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty sellerActionsUpdateInstallment(V1SellerActionsUpdateInstallmentRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить акцию с механикой «Многоуровневая скидка от суммы»
     *
     * POST /v1/seller-actions/update/multi-level-discount
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty sellerActionsUpdateMultiLevelDiscount(V1SellerActionsUpdateMultiLevelDiscountRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить акцию с механикой «Скидка по промокоду»
     *
     * POST /v1/seller-actions/update/voucher
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty sellerActionsUpdateVoucher(V1SellerActionsUpdateVoucherRequest request) throws OzonErrorException, IOException;

    /**
     * Добавить товары в акцию
     *
     * POST /v1/seller-actions/products/add
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty sellerActionsProductsAdd(V1SellerActionsProductsAddRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список доступных для акции товаров
     *
     * POST /v1/seller-actions/products/candidates
     */
    V1SellerActionsProductsCandidatesResponse sellerActionsProductsCandidates(V1SellerActionsProductsCandidatesRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить товары из акции
     *
     * POST /v1/seller-actions/products/delete
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty sellerActionsProductsDelete(V1SellerActionsProductsDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список участвующих в акции товаров
     *
     * POST /v1/seller-actions/products/list
     */
    V1SellerActionsProductsListResponse sellerActionsProductsList(V1SellerActionsProductsListRequest request) throws OzonErrorException, IOException;

    /**
     * Перенести акцию в архив
     *
     * POST /v1/seller-actions/archive
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty sellerActionsArchive(V1SellerActionsArchiveRequest request) throws OzonErrorException, IOException;

    /**
     * Включить или выключить акцию
     *
     * POST /v1/seller-actions/change-activity
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty sellerActionsChangeActivity(V1SellerActionsChangeActivityRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список акций
     *
     * POST /v1/seller-actions/list
     */
    V1SellerActionsListResponse sellerActionsList(V1SellerActionsListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить файл с промокодами в формате CSV
     *
     * POST /v1/seller-actions/voucher/get
     */
    V1SellerActionsVoucherGetResponse sellerActionsVoucherGet(V1SellerActionsVoucherGetRequest request) throws OzonErrorException, IOException;

}
