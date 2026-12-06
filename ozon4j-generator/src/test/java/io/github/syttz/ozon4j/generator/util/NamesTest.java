package io.github.syttz.ozon4j.generator.util;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 命名规则测试：用例全部取自 swagger.json 里真实出现过的写法。
 */
class NamesTest {

    @Test
    void classNameCapitalizesEveryCamelWord() {
        // 只去掉非法字符 + 首字母大写，内部的驼峰原样保留
        // 开头的 v1 会被拆成一个词并大写
        assertEquals("V1PostingFbsSplitRequest", Names.toClassName("v1PostingFbsSplitRequest"));
        assertEquals("QuestionAPIGetQuestionCountBody", Names.toClassName("QuestionAPI_GetQuestionCountBody"));
    }

    @Test
    void classNameStripsDotsButDistinguishesMoney() {
        // 以 '.' 分隔的 schema 名整串首字母大写；money.Money 与 moneyMoney 基名相同，靠 aliasedName 区分
        assertEquals("Notificationv1NotificationListResponseNotificationTypeTypeEnum",
                Names.toClassName("notification.v1.NotificationListResponse.NotificationType.Type.Enum"));
        assertEquals("V1PostingFbsSplitRequest", Names.toClassName("v1PostingFbsSplitRequest"));
        assertEquals("MoneyMoney", Names.toClassName("money.Money"));
        assertEquals("MoneyMoney", Names.toClassName("moneyMoney"));
    }

    @Test
    void aliasedNameBreaksTiesStably() {
        String alias = Names.aliasedName("money.Money");
        assertFalse(alias.equals(Names.toClassName("moneyMoney")), alias);
        assertEquals(alias, Names.aliasedName("money.Money"));
    }

    @Test
    void fieldNameFromSnakeCase() {
        assertEquals("valueType", Names.toFieldName("value_type"));
        assertEquals("offerId", Names.toFieldName("offer_id"));
        // 非法字符 '@' 被丢弃并加前缀，不产生非法标识符
        assertEquals("atType", Names.toFieldName("@type"));
    }

    @Test
    void fieldNameStartingWithDigitGetsPrefix() {
        String field = Names.toFieldName("3d_model");
        assertTrue(Character.isJavaIdentifierStart(field.charAt(0)));
        assertEquals("n3dModel", field);
    }

    @Test
    void fieldNameAvoidsJavaKeywordsAndObjectMethods() {
        assertEquals("default_", Names.toFieldName("default"));
        assertEquals("class_", Names.toFieldName("class"));
        // hashCode 是 Object 的方法名，属性名改成 hashCode_，避免 getter 覆盖 Object.hashCode()
        assertEquals("hashCode_", Names.toFieldName("hash_code"));
        assertEquals("getClass_", Names.toFieldName("get_class"));
    }

    @Test
    void constantNameIsIdentifierSafe() {
        assertEquals("UNKNOWN", Names.toConstantName("UNKNOWN"));
        assertEquals("REVIEW_SCORE", Names.toConstantName("REVIEW_SCORE"));
        assertEquals("EMPTY", Names.toConstantName("-"));
        assertEquals("N2", Names.toConstantName("2"));
    }

    @Test
    void splitCamelWordsHandlesAcronyms() {
        assertEquals(java.util.List.of("Delivery", "FBS"), Names.splitCamelWords("DeliveryFBS"));
        assertEquals(java.util.List.of("FBO"), Names.splitCamelWords("FBO"));
        assertEquals(java.util.List.of("FBS", "Warehouse", "Setup"), Names.splitCamelWords("FBSWarehouseSetup"));
        assertEquals(java.util.List.of("Prices", "Stocks", "API"), Names.splitCamelWords("Prices&StocksAPI"));
        assertEquals(java.util.List.of("Draft", "Drop", "Off", "FBP"), Names.splitCamelWords("DraftDropOffFBP"));
    }

    @Test
    void uniqueNameAddsStableSuffix() {
        assertEquals("A", Names.uniqueName("A", Set.of()));
        assertEquals("A2", Names.uniqueName("A", Set.of("A")));
        assertEquals("A3", Names.uniqueName("A", Set.of("A", "A2")));
    }
}
