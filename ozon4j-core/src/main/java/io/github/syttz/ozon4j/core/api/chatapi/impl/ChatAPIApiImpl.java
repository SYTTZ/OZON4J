package io.github.syttz.ozon4j.core.api.chatapi.impl;

import io.github.syttz.ozon4j.core.api.chatapi.ChatAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.chatapi.ChatChatSendFileRequest;
import io.github.syttz.ozon4j.model.chatapi.ChatChatSendFileResponse;
import io.github.syttz.ozon4j.model.chatapi.V3ChatHistoryRequest;
import io.github.syttz.ozon4j.model.chatapi.V3ChatHistoryResponse;
import io.github.syttz.ozon4j.model.chatapi.V3ChatList;
import io.github.syttz.ozon4j.model.chatapi.V3ChatListResponse;
import java.io.IOException;

/**
 * ChatAPIApi 的默认实现（OkHttp 异步）
 */
public class ChatAPIApiImpl implements ChatAPIApi {

    private final OzonHttpClient httpClient;

    public ChatAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ChatChatSendFileResponse chatSendFile(ChatChatSendFileRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.chatapi.ChatChatSendFileResponse.class).execute("/v1/chat/send/file", request);
    }

    @Override
    public V3ChatListResponse chatListV3(V3ChatList request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.chatapi.V3ChatListResponse.class).execute("/v3/chat/list", request);
    }

    @Override
    public V3ChatHistoryResponse chatHistoryV3(V3ChatHistoryRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.chatapi.V3ChatHistoryResponse.class).execute("/v3/chat/history", request);
    }

}
