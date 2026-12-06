package io.github.syttz.ozon4j.core.api.pass;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassCreateRequest;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassCreateResponse;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassDeleteRequest;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassListRequest;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassListResponse;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassUpdateRequest;
import io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassCreateRequest;
import io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassCreateResponse;
import io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassDeleteRequest;
import io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassUpdateRequest;
import java.io.IOException;

/**
 * Pass 相关接口（由 paths 生成）
 *
 * 共 7 个同步方法，失败抛 OzonErrorException。
 */
public interface PassApi {

    /**
     * Список пропусков
     *
     * POST /v1/pass/list
     */
    ArrivalpassArrivalPassListResponse passList(ArrivalpassArrivalPassListRequest request) throws OzonErrorException, IOException;

    /**
     * Создать пропуск
     *
     * POST /v1/carriage/pass/create
     */
    SellerSellerAPIArrivalPassCreateResponse carriagePassCreate(SellerSellerAPIArrivalPassCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить пропуск
     *
     * POST /v1/carriage/pass/update
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty carriagePassUpdate(SellerSellerAPIArrivalPassUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить пропуск
     *
     * POST /v1/carriage/pass/delete
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty carriagePassDelete(SellerSellerAPIArrivalPassDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Создать пропуск для возврата
     *
     * POST /v1/return/pass/create
     */
    ArrivalpassArrivalPassCreateResponse returnPassCreate(ArrivalpassArrivalPassCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить пропуск для возврата
     *
     * POST /v1/return/pass/update
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty returnPassUpdate(ArrivalpassArrivalPassUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить пропуск для возврата
     *
     * POST /v1/return/pass/delete
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty returnPassDelete(ArrivalpassArrivalPassDeleteRequest request) throws OzonErrorException, IOException;

}
