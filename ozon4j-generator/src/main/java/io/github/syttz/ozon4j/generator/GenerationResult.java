package io.github.syttz.ozon4j.generator;

import java.util.Map;

/**
 * 一次生成的结果统计。
 *
 * @param files      生成的文件数
 * @param warnings   警告数
 * @param perPackage 每个包的文件数
 */
public record GenerationResult(int files, int warnings, Map<String, Integer> perPackage) {

    public String summary() {
        StringBuilder sb = new StringBuilder();
        sb.append("包分布：\n");
        perPackage.forEach((pkg, count) -> sb.append("  ").append(pkg).append("  ").append(count).append('\n'));
        return sb.toString().stripTrailing();
    }
}
