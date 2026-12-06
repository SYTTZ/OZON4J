package io.github.syttz.ozon4j.core.api.fbotransport;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderCreateRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderCreateResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderStatusRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderStatusResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportCreateRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportCreateResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportStatusRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportStatusResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesSuppliesGetRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesSuppliesGetResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateStatusRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateStatusResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindStatusRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindStatusResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateStatusRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateStatusResponse;
import java.io.IOException;

/**
 * FBOTransport 相关接口（由 paths 生成）
 *
 * 共 11 个同步方法，失败抛 OzonErrorException。
 */
public interface FBOTransportApi {

    /**
     * Включить или отключить транспортные грузоместа в поставке
     *
     * POST /v1/cargoes/transport/activate
     */
    Cargoesv1CargoesTransportActivateResponse cargoesTransportActivate(Cargoesv1CargoesTransportActivateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус включения или отключения транспортных грузомест
     *
     * POST /v1/cargoes/transport/activate/status
     */
    Cargoesv1CargoesTransportActivateStatusResponse cargoesTransportActivateStatus(Cargoesv1CargoesTransportActivateStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Создать транспортное грузоместо
     *
     * POST /v1/cargoes/transport/create
     */
    Cargoesv1CargoesTransportCreateResponse cargoesTransportCreate(Cargoesv1CargoesTransportCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус создания транспортного грузоместа
     *
     * POST /v1/cargoes/transport/create/status
     */
    Cargoesv1CargoesTransportCreateStatusResponse cargoesTransportCreateStatus(Cargoesv1CargoesTransportCreateStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Связать или отвязать грузоместа и транспортные грузоместа
     *
     * POST /v1/cargoes/transport/bind
     */
    Cargoesv1CargoesTransportBindResponse cargoesTransportBind(Cargoesv1CargoesTransportBindRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус связывания или отвязывания грузомест и транспортных грузомест
     *
     * POST /v1/cargoes/transport/bind/status
     */
    Cargoesv1CargoesTransportBindStatusResponse cargoesTransportBindStatus(Cargoesv1CargoesTransportBindStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о грузоместах в поставках
     *
     * POST /v1/cargoes/supplies/get
     */
    Cargoesv1CargoesSuppliesGetResponse cargoesSuppliesGet(Cargoesv1CargoesSuppliesGetRequest request) throws OzonErrorException, IOException;

    /**
     * Сгенерировать этикетки для транспортных грузомест по идентификатору поставки
     *
     * POST /v1/cargoes/label/transport-by-order/create
     */
    Cargoesv1CargoesLabelTransportByOrderCreateResponse cargoesLabelTransportByOrderCreate(Cargoesv1CargoesLabelTransportByOrderCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус генерации этикеток для транспортных грузомеcт по идентификатору поставки
     *
     * POST /v1/cargoes/label/transport-by-order/status
     */
    Cargoesv1CargoesLabelTransportByOrderStatusResponse cargoesLabelTransportByOrderStatus(Cargoesv1CargoesLabelTransportByOrderStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Сгенерировать этикетки транспортных грузомест по идентификатору грузоместа
     *
     * POST /v1/cargoes/label/transport/create
     */
    Cargoesv1CargoesLabelTransportCreateResponse cargoesLabelTransportCreate(Cargoesv1CargoesLabelTransportCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус генерации этикеток транспортных грузомест по идентификатору грузоместа
     *
     * POST /v1/cargoes/label/transport/status
     */
    Cargoesv1CargoesLabelTransportStatusResponse cargoesLabelTransportStatus(Cargoesv1CargoesLabelTransportStatusRequest request) throws OzonErrorException, IOException;

}
