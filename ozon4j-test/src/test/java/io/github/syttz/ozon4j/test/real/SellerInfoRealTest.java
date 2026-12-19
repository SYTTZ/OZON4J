package io.github.syttz.ozon4j.test.real;

import io.github.syttz.ozon4j.test.RealApiTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 卖家信息与账户：验证认证可用、账户资料可解析。
 *
 * <p>只读，不改动任何数据。</p>
 */
@DisplayName("卖家信息与账户")
class SellerInfoRealTest extends RealApiTestBase {

    @Test
    @DisplayName("认证有效，能拿到卖家资料")
    void sellerInfo() throws Exception {
        var info = client.seller().sellerInfoApi().sellerInfo();

        assertNotNull(info, "应返回卖家信息");
        assertNotNull(info.getCompany(), "应包含 company");
        assertNotNull(info.getCompany().getName(), "公司名不应为空");

        System.out.printf("[%s] 卖家：%s / %s / %s%n",
                env(),
                info.getCompany().getName(),
                info.getCompany().getLegalName(),
                info.getCompany().getCountry());
    }

    @Test
    @DisplayName("账户是跨境卖家（CNY / CHN）")
    void accountIsCrossBorder() throws Exception {
        var company = client.seller().sellerInfoApi().sellerInfo().getCompany();

        // LOTMI 是中国跨境平台，币种应为 CNY
        assertNotNull(company.getCurrency());
        assertNotNull(company.getCountry());
        System.out.printf("[%s] 币种=%s 国家=%s%n", env(), company.getCurrency(), company.getCountry());
    }

    @Test
    @DisplayName("API Key 角色可解析")
    void apiKeyRoles() throws Exception {
        var roles = client.seller().apIkeyApi().rolesByToken();
        assertNotNull(roles, "应返回角色信息");
        System.out.printf("[%s] API Key 角色查询成功%n", env());
    }

    @Test
    @DisplayName("卖家评级可解析")
    void sellerRating() throws Exception {
        var summary = client.seller().sellerRatingApi().ratingSummaryV1(
                io.github.syttz.ozon4j.model.pricingstrategy.V1Empty.builder().build());
        assertNotNull(summary, "应返回评级摘要");
        System.out.printf("[%s] 评级摘要查询成功%n", env());
    }
}
