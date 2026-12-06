package com.syt.ozon4j.core.api.chatapi;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
import com.syt.ozon4j.model.chatapi.ChatChatSendFileRequest;
import com.syt.ozon4j.model.chatapi.ChatChatSendFileResponse;
import com.syt.ozon4j.model.chatapi.V3ChatHistoryRequest;
import com.syt.ozon4j.model.chatapi.V3ChatHistoryResponse;
import com.syt.ozon4j.model.chatapi.V3ChatList;
import com.syt.ozon4j.model.chatapi.V3ChatListResponse;
import java.io.IOException;

/**
 * ChatAPI 相关接口（由 paths 生成）
 *
 * 共 3 个同步方法，失败抛 OzonErrorException。
 */
public interface ChatAPIApi {

    /**
     * Отправить файл
     *
     * POST /v1/chat/send/file
     */
    ChatChatSendFileResponse chatSendFile(ChatChatSendFileRequest request) throws OzonErrorException, IOException;

    /**
     * Список чатов
     *
     * POST /v3/chat/list
     */
    V3ChatListResponse chatListV3(V3ChatList request) throws OzonErrorException, IOException;

    /**
     * История чата
     *
     * POST /v3/chat/history
     */
    V3ChatHistoryResponse chatHistoryV3(V3ChatHistoryRequest request) throws OzonErrorException, IOException;

}
