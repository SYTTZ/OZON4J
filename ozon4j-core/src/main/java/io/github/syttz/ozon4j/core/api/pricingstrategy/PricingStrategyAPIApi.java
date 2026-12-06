package io.github.syttz.ozon4j.core.api.pricingstrategy;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.pricingstrategy.V1AddStrategyItemsRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1AddStrategyItemsResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1CreatePricingStrategyRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1CreatePricingStrategyResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1DeleteStrategyItemsResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1Empty;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetCompetitorsRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetCompetitorsResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyIDsByItemIDsResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemInfoRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemInfoResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemsResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyListRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyListResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1ItemIDsRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1StrategyRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1UpdatePricingStrategyRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1UpdateStatusStrategyRequest;
import java.io.IOException;

/**
 * PricingStrategyAPI 相关接口（由 paths 生成）
 *
 * 共 12 个同步方法，失败抛 OzonErrorException。
 */
public interface PricingStrategyAPIApi {

    /**
     * Список конкурентов
     *
     * POST /v1/pricing-strategy/competitors/list
     */
    V1GetCompetitorsResponse competitors(V1GetCompetitorsRequest request) throws OzonErrorException, IOException;

    /**
     * Список стратегий
     *
     * POST /v1/pricing-strategy/list
     */
    V1GetStrategyListResponse list(V1GetStrategyListRequest request) throws OzonErrorException, IOException;

    /**
     * Создать стратегию
     *
     * POST /v1/pricing-strategy/create
     */
    V1CreatePricingStrategyResponse create(V1CreatePricingStrategyRequest request) throws OzonErrorException, IOException;

    /**
     * Информация о стратегии
     *
     * POST /v1/pricing-strategy/info
     */
    V1GetStrategyResponse info(V1StrategyRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить стратегию
     *
     * POST /v1/pricing-strategy/update
     */
    V1Empty update(V1UpdatePricingStrategyRequest request) throws OzonErrorException, IOException;

    /**
     * Добавить товары в стратегию
     *
     * POST /v1/pricing-strategy/products/add
     */
    V1AddStrategyItemsResponse itemsAdd(V1AddStrategyItemsRequest request) throws OzonErrorException, IOException;

    /**
     * Список идентификаторов стратегий
     *
     * POST /v1/pricing-strategy/strategy-ids-by-product-ids
     */
    V1GetStrategyIDsByItemIDsResponse ids(V1ItemIDsRequest request) throws OzonErrorException, IOException;

    /**
     * Список товаров в стратегии
     *
     * POST /v1/pricing-strategy/products/list
     */
    V1GetStrategyItemsResponse itemsList(V1StrategyRequest request) throws OzonErrorException, IOException;

    /**
     * Цена товара у конкурента
     *
     * POST /v1/pricing-strategy/product/info
     */
    V1GetStrategyItemInfoResponse itemsInfo(V1GetStrategyItemInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить товары из стратегии
     *
     * POST /v1/pricing-strategy/products/delete
     */
    V1DeleteStrategyItemsResponse itemsDelete(V1ItemIDsRequest request) throws OzonErrorException, IOException;

    /**
     * Изменить статус стратегии
     *
     * POST /v1/pricing-strategy/status
     */
    V1Empty status(V1UpdateStatusStrategyRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить стратегию
     *
     * POST /v1/pricing-strategy/delete
     */
    V1Empty delete(V1StrategyRequest request) throws OzonErrorException, IOException;

}
