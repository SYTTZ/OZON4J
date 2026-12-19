package io.github.syttz.ozon4j.test.real;

import io.github.syttz.ozon4j.model.categoryapi.V1GetTreeRequest;
import io.github.syttz.ozon4j.model.categoryapi.V1GetTreeResponseItem;
import io.github.syttz.ozon4j.test.RealApiTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 类目与属性：商品创建前的必要环节，验证三级类目树与属性查询。
 *
 * <p>只读。</p>
 */
@DisplayName("类目与属性")
class CategoryRealTest extends RealApiTestBase {

    @Test
    @DisplayName("类目树可解析，且层级结构正确")
    void categoryTree() throws Exception {
        var tree = client.seller().categoryAPIApi().getTree(V1GetTreeRequest.builder().build());

        assertNotNull(tree, "应返回类目树");
        assertNotNull(tree.getResult(), "应包含 result");
        assertFalse(tree.getResult().isEmpty(), "类目树不应为空");

        var top = tree.getResult().get(0);
        assertNotNull(top.getDescriptionCategoryId());
        assertNotNull(top.getCategoryName());

        System.out.printf("[%s] 顶层类目 %d 个，第一个：%d / %s%n",
                env(), tree.getResult().size(),
                top.getDescriptionCategoryId(), top.getCategoryName());

        assertNotNull(top.getChildren(), "顶层类目应有子类目");
        assertFalse(top.getChildren().isEmpty());
    }

    @Test
    @DisplayName("能查到第三级类目与 type_id（创建商品的必需值）")
    void findThirdLevelCategory() throws Exception {
        var tree = client.seller().categoryAPIApi().getTree(V1GetTreeRequest.builder().build());
        var top = tree.getResult().get(0);

        // 真实结构：顶层 → 二级（有 description_category_id）→ 三级（只有 type_id）
        assertNotNull(top.getChildren(), "顶层应有子类目");
        assertFalse(top.getChildren().isEmpty(), "顶层应有子类目");

        var second = top.getChildren().get(0);
        assertNotNull(second.getDescriptionCategoryId(), "二级类目应有 description_category_id");

        // 三级节点只有 type_id，没有 description_category_id —— 这是 Ozon 的真实结构
        var third = findTypeNode(second.getChildren());
        assertNotNull(third, "二级类目下应有带 type_id 的三级节点");
        assertNotNull(third.getTypeId(), "三级节点应有 type_id");

        System.out.printf("[%s] 类目链：%d %s → %d → type_id=%d%n",
                env(), top.getDescriptionCategoryId(), top.getCategoryName(),
                second.getDescriptionCategoryId(), third.getTypeId());
    }

    @Test
    @DisplayName("属性列表可查询（构造商品前需要）")
    void attributes() throws Exception {
        var tree = client.seller().categoryAPIApi().getTree(V1GetTreeRequest.builder().build());
        var second = tree.getResult().get(0).getChildren().get(0);

        // category_id 用二级的，type_id 用三级的
        var typeNode = findTypeNode(second.getChildren());
        assertNotNull(typeNode, "需要 type_id");

        var attributes = client.seller().categoryAPIApi().getAttributes(
                io.github.syttz.ozon4j.model.categoryapi.V1GetAttributesRequest.builder()
                        .descriptionCategoryId(second.getDescriptionCategoryId())
                        .typeId(typeNode.getTypeId())
                        .build());

        assertNotNull(attributes, "应返回属性列表");
        int count = attributes.getResult() == null ? 0 : attributes.getResult().size();
        System.out.printf("[%s] 类目 %d (type %d) 有 %d 个属性%n",
                env(), second.getDescriptionCategoryId(), typeNode.getTypeId(), count);
        assertTrue(count > 0, "商品类目应有属性");
    }

    /** 递归找第一个带 type_id 的节点。 */
    private static V1GetTreeResponseItem findTypeNode(List<V1GetTreeResponseItem> nodes) {
        if (nodes == null) {
            return null;
        }
        for (var node : nodes) {
            if (node.getTypeId() != null) {
                return node;
            }
            var found = findTypeNode(node.getChildren());
            if (found != null) {
                return found;
            }
        }
        return null;
    }
}
