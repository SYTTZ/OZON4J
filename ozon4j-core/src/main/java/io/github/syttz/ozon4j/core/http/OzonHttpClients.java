package io.github.syttz.ozon4j.core.http;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;

import java.lang.reflect.InvocationTargetException;

/**
 * 按配置创建 {@link OzonHttpClient} 实例。
 *
 * <p>OkHttp 实现通过反射加载：这样在**没有引入 okhttp 依赖**时（本工程把它设为 optional），
 * 只要用户不选择 {@link HttpClientKind#OK_HTTP}，类加载就不会失败；选择而未引入时给出明确报错。</p>
 */
public final class OzonHttpClients {

    private OzonHttpClients() {
    }

    public static OzonHttpClient create(OzonClientConfig config) {
        return switch (config.getHttpClientKind()) {
            case JDK_HTTP -> new JdkOzonHttpClient(config);
            case JODD_HTTP -> createOptional("io.github.syttz.ozon4j.core.http.JoddOzonHttpClient", config,
                    "jodd-http", "org.jodd:jodd-http");
            case APACHE_HTTP -> createOptional("io.github.syttz.ozon4j.core.http.ApacheHttpClient4OzonHttpClient", config,
                    "httpclient", "org.apache.httpcomponents:httpclient");
            case OK_HTTP -> createOptional("io.github.syttz.ozon4j.core.http.OkHttpOzonHttpClient", config,
                    "okhttp", "com.squareup.okhttp3:okhttp");
            case HTTP_COMPONENTS -> createOptional("io.github.syttz.ozon4j.core.http.ApacheHttpClient5OzonHttpClient", config,
                    "httpclient5", "org.apache.httpcomponents.client5:httpclient5");
        };
    }

    /**
     * 反射创建可选实现。这样在未引入对应依赖时，只要不选择该实现，类加载就不会失败。
     */
    private static OzonHttpClient createOptional(String className, OzonClientConfig config,
                                                String artifactKeyword, String coordinates) {
        try {
            Class<?> type = Class.forName(className);
            return (OzonHttpClient) type.getConstructor(OzonClientConfig.class).newInstance(config);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("选择了 " + config.getHttpClientKind()
                    + " 但 classpath 中没有 " + artifactKeyword + "。请引入依赖 " + coordinates
                    + "，或改用默认的 JDK_HTTP", e);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause() == null ? e : e.getCause();
            throw new IllegalStateException("创建 " + className + " 失败：" + cause.getMessage(), cause);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("创建 " + className + " 失败：" + e.getMessage(), e);
        }
    }
}
