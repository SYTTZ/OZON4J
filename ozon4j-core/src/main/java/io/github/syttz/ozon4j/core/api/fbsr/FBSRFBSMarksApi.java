package io.github.syttz.ozon4j.core.api.fbsr;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
 * FBS&amp;rFBSMarks 相关接口（由 paths 生成）
 *
 * 共 7 个同步方法，失败抛 OzonErrorException。
 */
public interface FBSRFBSMarksApi {

    /**
     * Собрать заказ (версия 4)
     *
     * POST /v4/posting/fbs/ship
     */
    Fbsv4FbsPostingShipV4Response shipFbsPostingV4(Fbsv4FbsPostingShipV4Request request) throws OzonErrorException, IOException;

    /**
     * Частичная сборка отправления (версия 4)
     *
     * POST /v4/posting/fbs/ship/package
     */
    V4FbsPostingShipPackageV4Response shipFbsPostingPackage(V4FbsPostingShipPackageV4Request request) throws OzonErrorException, IOException;

    /**
     * Проверить и сохранить данные экземпляров
     *
     * POST /v6/fbs/posting/product/exemplar/set
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty fbsPostingProductExemplarSetV6(V6FbsPostingProductExemplarSetV6Request request) throws OzonErrorException, IOException;

    /**
     * Получить данные созданных экземпляров
     *
     * POST /v6/fbs/posting/product/exemplar/create-or-get
     */
    V6FbsPostingProductExemplarCreateOrGetV6Response fbsPostingProductExemplarCreateOrGetV6(V6FbsPostingProductExemplarCreateOrGetV6Request request) throws OzonErrorException, IOException;

    /**
     * Получить статус добавления экземпляров
     *
     * POST /v5/fbs/posting/product/exemplar/status
     */
    V5FbsPostingProductExemplarStatusV5Response fbsPostingProductExemplarStatusV5(V5FbsPostingProductExemplarStatusV5Request request) throws OzonErrorException, IOException;

    /**
     * Валидация кодов маркировки
     *
     * POST /v5/fbs/posting/product/exemplar/validate
     */
    V5FbsPostingProductExemplarValidateV5Response fbsPostingProductExemplarValidateV5(V5FbsPostingProductExemplarValidateV5Request request) throws OzonErrorException, IOException;

    /**
     * Обновить данные экземпляров
     *
     * POST /v1/fbs/posting/product/exemplar/update
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty fbsPostingProductExemplarUpdate(V1FbsPostingProductExemplarUpdateRequest request) throws OzonErrorException, IOException;

}
