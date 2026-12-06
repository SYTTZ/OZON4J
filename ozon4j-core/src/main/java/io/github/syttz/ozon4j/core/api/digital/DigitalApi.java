package io.github.syttz.ozon4j.core.api.digital;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.digital.V1ListPostingCodesRequest;
import io.github.syttz.ozon4j.model.digital.V1ListPostingCodesResponse;
import io.github.syttz.ozon4j.model.digital.V1StocksImportRequest;
import io.github.syttz.ozon4j.model.digital.V1StocksImportResponse;
import io.github.syttz.ozon4j.model.digital.V1UploadPostingCodesRequest;
import io.github.syttz.ozon4j.model.digital.V1UploadPostingCodesResponse;
import java.io.IOException;

/**
 * Digital 相关接口（由 paths 生成）
 *
 * 共 3 个同步方法，失败抛 OzonErrorException。
 */
public interface DigitalApi {

    /**
     * 输送数字商品的代码
     *
     * POST /v1/posting/digital/codes/upload
     */
    V1UploadPostingCodesResponse uploadPostingCodes(V1UploadPostingCodesRequest request) throws OzonErrorException, IOException;

    /**
     * 获取发送列表
     *
     * POST /v1/posting/digital/list
     */
    V1ListPostingCodesResponse listPostingCodes(V1ListPostingCodesRequest request) throws OzonErrorException, IOException;

    /**
     * 更新数字商品数量
     *
     * POST /v1/product/digital/stocks/import
     */
    V1StocksImportResponse stocksImport(V1StocksImportRequest request) throws OzonErrorException, IOException;

}
