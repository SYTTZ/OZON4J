package io.github.syttz.ozon4j.core.api.apikey;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.apikey.V1RolesByTokenResponse;
import java.io.IOException;

/**
 * APIkey 相关接口（由 paths 生成）
 *
 * 共 1 个同步方法，失败抛 OzonErrorException。
 */
public interface APIkeyApi {

    /**
     * Получить список ролей и методов по API-ключу
     *
     * POST /v1/roles
     */
    V1RolesByTokenResponse rolesByToken() throws OzonErrorException, IOException;

}
