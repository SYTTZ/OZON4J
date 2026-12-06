package io.github.syttz.ozon4j.core.api.questionsanswers;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
 * Questions&amp;Answers 相关接口（由 paths 生成）
 *
 * 共 8 个同步方法，失败抛 OzonErrorException。
 */
public interface QuestionsAnswersApi {

    /**
     * Создать ответ на вопрос
     *
     * POST /v1/question/answer/create
     */
    V1QuestionAnswerCreateResponse create(V1QuestionAnswerCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить ответ на вопрос
     *
     * POST /v1/question/answer/delete
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty delete(V1QuestionAnswerDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Список ответов на вопрос
     *
     * POST /v1/question/answer/list
     */
    V1QuestionAnswerListResponse list(V1QuestionAnswerListRequest request) throws OzonErrorException, IOException;

    /**
     * Изменить статус вопросов
     *
     * POST /v1/question/change-status
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty changeStatus(V1QuestionChangeStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Количество вопросов по статусам
     *
     * POST /v1/question/count
     */
    V1QuestionCountResponse count() throws OzonErrorException, IOException;

    /**
     * Информация о вопросе
     *
     * POST /v1/question/info
     */
    V1QuestionInfoResponse info(V1QuestionInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Список вопросов
     *
     * POST /v1/question/list
     */
    V1QuestionListResponse list2(V1QuestionListRequest request) throws OzonErrorException, IOException;

    /**
     * Товары с наибольшим количеством вопросов
     *
     * POST /v1/question/top-sku
     */
    V1QuestionTopSkuResponse topSku(V1QuestionTopSkuRequest request) throws OzonErrorException, IOException;

}
