package io.github.syttz.ozon4j.core.api.questionsanswers.impl;

import io.github.syttz.ozon4j.core.api.questionsanswers.QuestionsAnswersApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerCreateRequest;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerCreateResponse;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerDeleteRequest;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerListRequest;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerListResponse;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionChangeStatusRequest;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionCountResponse;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionInfoRequest;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionInfoResponse;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionListRequest;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionListResponse;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionTopSkuRequest;
import io.github.syttz.ozon4j.model.questionsanswers.V1QuestionTopSkuResponse;
import java.io.IOException;

/**
 * QuestionsAnswersApi 的默认实现（OkHttp 异步）
 */
public class QuestionsAnswersApiImpl implements QuestionsAnswersApi {

    private final OzonHttpClient httpClient;

    public QuestionsAnswersApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1QuestionAnswerCreateResponse create(V1QuestionAnswerCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerCreateResponse.class).execute("/v1/question/answer/create", request);
    }

    @Override
    public OzonHttpClient.Empty delete(V1QuestionAnswerDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/question/answer/delete", request);
    }

    @Override
    public V1QuestionAnswerListResponse list(V1QuestionAnswerListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.questionsanswers.V1QuestionAnswerListResponse.class).execute("/v1/question/answer/list", request);
    }

    @Override
    public OzonHttpClient.Empty changeStatus(V1QuestionChangeStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/question/change-status", request);
    }

    @Override
    public V1QuestionCountResponse count() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.questionsanswers.V1QuestionCountResponse.class).execute("/v1/question/count", null);
    }

    @Override
    public V1QuestionInfoResponse info(V1QuestionInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.questionsanswers.V1QuestionInfoResponse.class).execute("/v1/question/info", request);
    }

    @Override
    public V1QuestionListResponse list2(V1QuestionListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.questionsanswers.V1QuestionListResponse.class).execute("/v1/question/list", request);
    }

    @Override
    public V1QuestionTopSkuResponse topSku(V1QuestionTopSkuRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.questionsanswers.V1QuestionTopSkuResponse.class).execute("/v1/question/top-sku", request);
    }

}
