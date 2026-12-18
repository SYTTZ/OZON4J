package io.github.syttz.ozon4j.generator;

import java.nio.file.Path;

/**
 * 命令行参数。
 *
 * <pre>
 * --input  &lt;path&gt;    OpenAPI/Swagger JSON 文件
 * --output &lt;dir&gt;     生成 Java 文件的根目录（maven 的 src/main/java）
 * --package &lt;pkg&gt;    基础包名，例如 io.github.syttz.ozon4j.model
 * --shared-package &lt;s&gt;  无 operation 引用的类型所属子包，默认 shared
 * --clean            生成前删除输出包目录下的 .java
 * --dry-run          只统计不写文件
 * </pre>
 */
public final class GeneratorOptions {

    public String input;
    public Path output;
    public String basePackage = "io.github.syttz.ozon4j.model";
    public String sharedPackage = "shared";
    public boolean clean;
    public boolean dryRun;
    public boolean help;

    /** 配置了 --client-output 时，额外生成 client 代码到这个目录（例如 ozon4j-core/src/main/java）。 */
    public Path clientOutput;
    /** 生成 client 的基础包名，默认 io.github.syttz.ozon4j.core。 */
    public String clientPackage = "io.github.syttz.ozon4j.core";

    /** 生成代码引用的支持类所在包；默认 {@code clientPackage + ".impl"}。 */
    public String supportPackage;
    /** 配置了 --doc-output 时，额外生成 Markdown 接口文档到这个目录。 */
    public Path docOutput;

    /** --models-only：只生成 POJO（忽略 client 生成）。 */
    public boolean modelsOnly;

    public static GeneratorOptions parse(String[] args) {
        GeneratorOptions options = new GeneratorOptions();
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            switch (arg) {
                case "-h", "--help" -> options.help = true;
                case "--clean" -> options.clean = true;
                case "--dry-run" -> options.dryRun = true;
                case "--input" -> options.input = value(args, ++i, arg);
                case "--output" -> options.output = Path.of(value(args, ++i, arg));
                case "--package" -> options.basePackage = requirePackage(value(args, ++i, arg));
                case "--shared-package" -> options.sharedPackage = value(args, ++i, arg);
                case "--client-output" -> options.clientOutput = Path.of(value(args, ++i, arg));
                case "--client-package" -> options.clientPackage = requirePackage(value(args, ++i, arg));
                case "--support-package" -> options.supportPackage = requirePackage(value(args, ++i, arg));
                case "--doc-output" -> options.docOutput = Path.of(value(args, ++i, arg));
                case "--models-only" -> options.modelsOnly = true;
                default -> {
                    if (arg.startsWith("--") && arg.contains("=")) {
                        int eq = arg.indexOf('=');
                        String key = arg.substring(0, eq);
                        String val = arg.substring(eq + 1);
                        switch (key) {
                            case "--input" -> options.input = val;
                            case "--output" -> options.output = Path.of(val);
                            case "--package" -> options.basePackage = requirePackage(val);
                            case "--shared-package" -> options.sharedPackage = val;
                            case "--client-output" -> options.clientOutput = Path.of(val);
                            case "--client-package" -> options.clientPackage = requirePackage(val);
                            case "--support-package" -> options.supportPackage = requirePackage(val);
                            case "--doc-output" -> options.docOutput = Path.of(val);
                            case "--models-only" -> options.modelsOnly = Boolean.parseBoolean(val);
                            default -> throw new IllegalArgumentException("未知参数：" + arg);
                        }
                    } else {
                        throw new IllegalArgumentException("未知参数：" + arg);
                    }
                }
            }
        }
        if (!options.help) {
            if (options.input == null) {
                throw new IllegalArgumentException("缺少 --input");
            }
            if (options.output == null) {
                throw new IllegalArgumentException("缺少 --output");
            }
        }
        if (options.modelsOnly) {
            // 二选一：只生成模型时忽略 client 输出
            options.clientOutput = null;
        }
        return options;
    }

    private static String value(String[] args, int index, String name) {
        if (index >= args.length || args[index].startsWith("--")) {
            throw new IllegalArgumentException(name + " 需要一个值");
        }
        return args[index];
    }

    private static String requirePackage(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("包名不能为空");
        }
        for (String segment : value.split("\\.", -1)) {
            if (segment.isEmpty() || !Character.isJavaIdentifierStart(segment.charAt(0))
                    || !segment.chars().allMatch(Character::isJavaIdentifierPart)) {
                throw new IllegalArgumentException("非法包名：" + value);
            }
        }
        return value;
    }

    public static String usage() {
        return """
                用法：ozon4j-generator --input <swagger.json> --output <src/main/java> [选项]

                选项：
                  --input <path>           OpenAPI/Swagger JSON（必填）
                  --output <dir>           生成 Java 文件的根目录，例如 ozon4j-model/src/main/java（必填）
                  --package <pkg>          基础包名（默认 io.github.syttz.ozon4j.model）
                  --shared-package <name>  没有被任何 operation 引用到的类型放哪个子包（默认 shared）
                  --client-output <dir>    同时生成 client 代码（子 Service 接口 + 门面），例如 ozon4j-core/src/main/java
                  --client-package <pkg>   client 的基础包名（默认 io.github.syttz.ozon4j.core）
                  --models-only           只生成模型，不生成 client
                  --doc-output <dir>      同时生成 Markdown 接口文档，例如 docs/api
                  --clean                  生成前删除输出包目录下的 .java 文件
                  --dry-run                只输出统计，不写文件
                  --help                   显示帮助
                """;
    }
}
