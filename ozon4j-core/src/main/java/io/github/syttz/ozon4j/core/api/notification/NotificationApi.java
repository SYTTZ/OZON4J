package io.github.syttz.ozon4j.core.api.notification;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.notification.Notificationv1CheckNotificationRequest;
import io.github.syttz.ozon4j.model.notification.Notificationv1CheckNotificationResponse;
import io.github.syttz.ozon4j.model.notification.Notificationv1DeleteNotificationRequest;
import io.github.syttz.ozon4j.model.notification.Notificationv1EnableNotificationRequest;
import io.github.syttz.ozon4j.model.notification.Notificationv1GetNotificationPushTypeListResponse;
import io.github.syttz.ozon4j.model.notification.Notificationv1NotificationListRequest;
import io.github.syttz.ozon4j.model.notification.Notificationv1NotificationListResponse;
import io.github.syttz.ozon4j.model.notification.Notificationv1SetNotificationRequest;
import io.github.syttz.ozon4j.model.notification.Notificationv1UpdateNotificationRequest;
import java.io.IOException;

/**
 * Notification 相关接口（由 paths 生成）
 *
 * 共 7 个同步方法，失败抛 OzonErrorException。
 */
public interface NotificationApi {

    /**
     * Подключить URL-адрес для уведомлений
     *
     * POST /v1/notification/set
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty setNotification(Notificationv1SetNotificationRequest request) throws OzonErrorException, IOException;

    /**
     * Изменить URL-адрес для уведомлений
     *
     * POST /v1/notification/update
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty updateNotification(Notificationv1UpdateNotificationRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить URL-адрес для уведомлений
     *
     * POST /v1/notification/delete
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty deleteNotification(Notificationv1DeleteNotificationRequest request) throws OzonErrorException, IOException;

    /**
     * Проверить URL-адрес для уведомлений
     *
     * POST /v1/notification/check
     */
    Notificationv1CheckNotificationResponse checkNotification(Notificationv1CheckNotificationRequest request) throws OzonErrorException, IOException;

    /**
     * Включить или выключить уведомления на URL-адрес
     *
     * POST /v1/notification/enable
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty enableNotification(Notificationv1EnableNotificationRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию по подключённым URL-адресам
     *
     * POST /v1/notification/list
     */
    Notificationv1NotificationListResponse notificationList(Notificationv1NotificationListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить типы пуш-уведомлений
     *
     * POST /v1/notification/push-type/list
     */
    Notificationv1GetNotificationPushTypeListResponse getNotificationPushTypeList() throws OzonErrorException, IOException;

}
