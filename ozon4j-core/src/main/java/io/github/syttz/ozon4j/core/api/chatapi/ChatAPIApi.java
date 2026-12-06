package io.github.syttz.ozon4j.core.api.chatapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.chatapi.ChatChatSendFileRequest;
import io.github.syttz.ozon4j.model.chatapi.ChatChatSendFileResponse;
import io.github.syttz.ozon4j.model.chatapi.V3ChatHistoryRequest;
import io.github.syttz.ozon4j.model.chatapi.V3ChatHistoryResponse;
import io.github.syttz.ozon4j.model.chatapi.V3ChatList;
import io.github.syttz.ozon4j.model.chatapi.V3ChatListResponse;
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
