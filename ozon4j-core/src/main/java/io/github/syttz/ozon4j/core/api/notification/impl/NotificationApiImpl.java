package io.github.syttz.ozon4j.core.api.notification.impl;

import io.github.syttz.ozon4j.core.api.notification.NotificationApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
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
 * NotificationApi 的默认实现（OkHttp 异步）
 */
public class NotificationApiImpl implements NotificationApi {

    private final OzonHttpClient httpClient;

    public NotificationApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public OzonHttpClient.Empty setNotification(Notificationv1SetNotificationRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/notification/set", request);
    }

    @Override
    public OzonHttpClient.Empty updateNotification(Notificationv1UpdateNotificationRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/notification/update", request);
    }

    @Override
    public OzonHttpClient.Empty deleteNotification(Notificationv1DeleteNotificationRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/notification/delete", request);
    }

    @Override
    public Notificationv1CheckNotificationResponse checkNotification(Notificationv1CheckNotificationRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.notification.Notificationv1CheckNotificationResponse.class).execute("/v1/notification/check", request);
    }

    @Override
    public OzonHttpClient.Empty enableNotification(Notificationv1EnableNotificationRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/notification/enable", request);
    }

    @Override
    public Notificationv1NotificationListResponse notificationList(Notificationv1NotificationListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.notification.Notificationv1NotificationListResponse.class).execute("/v1/notification/list", request);
    }

    @Override
    public Notificationv1GetNotificationPushTypeListResponse getNotificationPushTypeList() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.notification.Notificationv1GetNotificationPushTypeListResponse.class).execute("/v1/notification/push-type/list", null);
    }

}
