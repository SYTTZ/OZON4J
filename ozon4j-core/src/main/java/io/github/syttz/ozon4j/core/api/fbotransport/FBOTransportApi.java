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
     * 关闭或启动输送中的运输货物座位
     *
     * POST /v1/cargoes/transport/activate
     */
    Cargoesv1CargoesTransportActivateResponse cargoesTransportActivate(Cargoesv1CargoesTransportActivateRequest request) throws OzonErrorException, IOException;

    /**
     * 获得交通运输货物位置的启动或关闭状态
     *
     * POST /v1/cargoes/transport/activate/status
     */
    Cargoesv1CargoesTransportActivateStatusResponse cargoesTransportActivateStatus(Cargoesv1CargoesTransportActivateStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 建立交通运输货物站
     *
     * POST /v1/cargoes/transport/create
     */
    Cargoesv1CargoesTransportCreateResponse cargoesTransportCreate(Cargoesv1CargoesTransportCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 获得交通运输货物站的建立地位
     *
     * POST /v1/cargoes/transport/create/status
     */
    Cargoesv1CargoesTransportCreateStatusResponse cargoesTransportCreateStatus(Cargoesv1CargoesTransportCreateStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 连接或脱的货物座位和运输货物座位
     *
     * POST /v1/cargoes/transport/bind
     */
    Cargoesv1CargoesTransportBindResponse cargoesTransportBind(Cargoesv1CargoesTransportBindRequest request) throws OzonErrorException, IOException;

    /**
     * 获得连接或脱的货物位置和交通货物位置的地位
     *
     * POST /v1/cargoes/transport/bind/status
     */
    Cargoesv1CargoesTransportBindStatusResponse cargoesTransportBindStatus(Cargoesv1CargoesTransportBindStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 获取有关供应中的货物位置的信息
     *
     * POST /v1/cargoes/supplies/get
     */
    Cargoesv1CargoesSuppliesGetResponse cargoesSuppliesGet(Cargoesv1CargoesSuppliesGetRequest request) throws OzonErrorException, IOException;

    /**
     * 生成出货标识符的运输货物位置标签
     *
     * POST /v1/cargoes/label/transport-by-order/create
     */
    Cargoesv1CargoesLabelTransportByOrderCreateResponse cargoesLabelTransportByOrderCreate(Cargoesv1CargoesLabelTransportByOrderCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 获得交付标识符的交通货物标签生成状态
     *
     * POST /v1/cargoes/label/transport-by-order/status
     */
    Cargoesv1CargoesLabelTransportByOrderStatusResponse cargoesLabelTransportByOrderStatus(Cargoesv1CargoesLabelTransportByOrderStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 根据货物位置标识符生成运输货物位置标签
     *
     * POST /v1/cargoes/label/transport/create
     */
    Cargoesv1CargoesLabelTransportCreateResponse cargoesLabelTransportCreate(Cargoesv1CargoesLabelTransportCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 获得货物位置标识符的运输货物位置标签生成状态
     *
     * POST /v1/cargoes/label/transport/status
     */
    Cargoesv1CargoesLabelTransportStatusResponse cargoesLabelTransportStatus(Cargoesv1CargoesLabelTransportStatusRequest request) throws OzonErrorException, IOException;

}
