package io.github.syttz.ozon4j.generator.doc;

import java.util.HashMap;
import java.util.Map;

/**
 * 已在服务端下线、但仍在官方 swagger 中的接口。
 *
 * <p>数据来源：用真实凭据对 {@code api-seller.lotmi.cn} 与 {@code api-seller.ozon.ru}
 * 各扫一遍全部接口，返回 HTTP 层 {@code 404 page not found} 的即视为下线
 * （两个域名一致，排除单边可用的情况）。</p>
 *
 * <p>生成器据此在 Javadoc 中标注 {@code @deprecated}，并指出可用的替代版本，
 * 避免使用者踩坑。</p>
 */
public final class DeadEndpoints {

    /** 路径 -> 说明（含替代版本）。 */
    private static final Map<String, String> DEAD = new HashMap<>();

    private static void dead(String path, String note) {
        DEAD.put(path, note);
    }

    static {
        // 有更高版本可替代
        dead("/v1/product/pictures/import", "已被 /v2/product/pictures/import 取代");
        dead("/v1/product/info/stocks-by-warehouse/fbs", "已被 /v2/product/info/stocks-by-warehouse/fbs 取代");
        dead("/v1/product/certification/list", "已被 /v2/product/certification/list 取代");
        dead("/v1/product/certificate/create", "已被 /v2/product/certificate/create 取代");
        dead("/v1/warehouse/list", "已被 /v2/warehouse/list 取代");
        dead("/v1/delivery-method/list", "已被 /v2/delivery-method/list 取代");
        dead("/v2/posting/fbo/list", "已被 /v3/posting/fbo/list 取代");
        dead("/v1/carriage/delivery/list", "已被 /v2/carriage/delivery/list 取代");
        dead("/v3/posting/fbs/unfulfilled/list", "已被 /v4/posting/fbs/unfulfilled/list 取代");
        dead("/v3/posting/fbs/list", "已被 /v4/posting/fbs/list 取代");
        dead("/v1/posting/fbs/package-label/create", "已被 /v3/posting/fbs/package-label/create 取代");
        dead("/v2/posting/fbs/package-label/create", "已被 /v3/posting/fbs/package-label/create 取代");
        dead("/v1/posting/fbs/package-label/get", "已被 /v2/posting/fbs/package-label/get 取代");
        dead("/v1/actions/auto-add/products/list", "已被 /v2/actions/auto-add/products/list 取代");
        dead("/v1/actions/auto-add/products/candidates", "已被 /v2/actions/auto-add/products/candidates 取代");
        dead("/v1/actions/auto-add/products/delete", "已被 /v2/actions/auto-add/products/delete 取代");
        dead("/v1/actions/auto-add/products/update", "已被 /v2/actions/auto-add/products/update 取代");

        // 官方已移除、无同路径替代
        dead("/v1/posting/carriage-available/list", "官方已下线，无同路径替代");
        dead("/v2/posting/fbs/act/create", "官方已下线，无同路径替代");
        dead("/v2/posting/fbs/digital/act/check-status", "官方已下线，无同路径替代");
        dead("/v2/posting/fbs/digital/act/get-pdf", "官方已下线，无同路径替代");
        dead("/v3/finance/transaction/list", "官方已下线，无同路径替代");
        dead("/v3/finance/transaction/totals", "官方已下线，无同路径替代");
        dead("/v1/analytics/manage/stocks", "官方已下线，无同路径替代");
        dead("/v1/review/first-reviews-collection/planned-product/activate", "官方已下线，无同路径替代");
    }

    private DeadEndpoints() {
    }

    /** 该路径是否已在服务端下线；下线时返回说明，否则返回 null。 */
    public static String note(String path) {
        return DEAD.get(path);
    }

    /** 已下线接口总数。 */
    public static int count() {
        return DEAD.size();
    }
}
