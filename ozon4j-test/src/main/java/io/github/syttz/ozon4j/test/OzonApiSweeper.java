package io.github.syttz.ozon4j.test;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.config.OzonEnvironment;
import io.github.syttz.ozon4j.core.error.OzonErrorException;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 全接口扫描器：反射遍历 {@link OzonClient} 的所有服务方法，逐个调用一次并归类结果。
 *
 * <h2>用途</h2>
 * 验证「SDK 生成的 497 个方法是否都能正确构造请求」，以及找出服务端已下线的接口。
 * 这是对真实 Ozon/LOTMI 的黑盒探测，不是单元测试。
 *
 * <h2>用法</h2>
 * <pre>
 * SweepResult r = OzonApiSweeper.builder()
 *         .credentials("12345", "xxxx-...")
 *         .baseUrl("https://api-seller.lotmi.cn")
 *         .ratePerSecond(20)
 *         .build()
 *         .sweep();
 *
 * System.out.println(r.summary());
 * r.byCategory("OK").forEach(System.out::println);
 * </pre>
 *
 * <h2>结果分类</h2>
 * <ul>
 *   <li>{@code OK} —— 服务端返回 2xx，且响应被正确反序列化</li>
 *   <li>{@code PARAM_400} —— 参数校验失败；说明请求已正确到达服务端，
 *       只是缺少业务数据（如不存在 SupplyId）</li>
 *   <li>{@code GONE_404} —— 服务端已下线（HTTP 层 404 page not found）</li>
 *   <li>{@code AUTH_403} —— 该账户无此接口权限</li>
 *   <li>{@code RATE_429} —— 限流；默认会退避重试一次</li>
 * </ul>
 *
 * <h2>安全提醒</h2>
 * <p>扫描会真实调用所有接口，<b>包括写操作</b>。请只用测试店铺，
 * 并保持 {@code ratePerSecond} ≤ 20（实测安全上限）。</p>
 */
public final class OzonApiSweeper {

    private final SweepOptions options;
    private final OzonClient client;

    private OzonApiSweeper(SweepOptions options) {
        this.options = options;
        this.client = new OzonClientImpl(OzonClientConfig.builder()
                .baseUrl(options.baseUrl())
                .clientId(options.clientId())
                .apiKey(options.apiKey())
                .maxRetries(0)                 // 重试由扫描器自己控制，避免与 SDK 内置重试叠加
                .callTimeout(options.timeout())
                .build());
    }

    public static SweepOptions.Builder builder() {
        return SweepOptions.builder();
    }

    /** 直接构造（需已配置好 options）。 */
    public static OzonApiSweeper of(SweepOptions options) {
        return new OzonApiSweeper(options);
    }

    /** 一次扫描的结果。 */
    public record SweepResult(
            Map<String, List<String>> categories,
            Map<String, String> errors,
            long elapsedMillis,
            int total) {

        public List<String> byCategory(String category) {
            return categories.getOrDefault(category, List.of());
        }

        public int count(String category) {
            return byCategory(category).size();
        }

        public String summary() {
            StringBuilder sb = new StringBuilder();
            sb.append("全接口扫描：共 ").append(total).append(" 个方法，耗时 ")
                    .append(elapsedMillis / 1000).append("s\n");
            new TreeMap<>(categories).forEach((k, v) ->
                    sb.append("  ").append(pad(k)).append(v.size()).append('\n'));
            return sb.toString();
        }

        private static String pad(String s) {
            StringBuilder b = new StringBuilder(s);
            while (b.length() < 16) {
                b.append(' ');
            }
            return b.toString();
        }
    }

    /**
     * 执行扫描。会真实调用所有接口，耗时约 {@code 总方法数 / ratePerSecond} 秒。
     */
    public SweepResult sweep() throws IOException {
        Map<String, Object> known = options.harvestIds() ? harvest() : new LinkedHashMap<>();
        List<Invocation> jobs = collectMethods();

        RateLimiter limiter = new RateLimiter(options.ratePerSecond());
        Map<String, List<String>> categories = Collections.synchronizedMap(new LinkedHashMap<>());
        Map<String, String> errors = Collections.synchronizedMap(new LinkedHashMap<>());
        AtomicInteger done = new AtomicInteger();
        int total = jobs.size();
        long t0 = System.currentTimeMillis();

        ExecutorService pool = Executors.newFixedThreadPool(options.concurrency());
        List<Future<?>> futures = new ArrayList<>();
        for (Invocation job : jobs) {
            futures.add(pool.submit(() -> {
                limiter.acquire();
                String category = invoke(job, known, errors);
                categories.computeIfAbsent(category, k -> Collections.synchronizedList(new ArrayList<>()))
                        .add(job.label());
                options.listener().onProgress(done.incrementAndGet(), total, job.label(), category);
                return null;
            }));
        }
        for (Future<?> f : futures) {
            try {
                f.get();
            } catch (Exception ignored) {
                // 单个方法的异常已在 invoke 内捕获
            }
        }
        pool.shutdown();
        client.close();
        return new SweepResult(categories, errors, System.currentTimeMillis() - t0, total);
    }

    // ------------------------------------------------------------------ 调用

    private String invoke(Invocation job, Map<String, Object> known, Map<String, String> errors) {
        try {
            Object[] args = buildArgs(job.method(), known);
            try {
                job.method().invoke(job.target(), args);
                return "OK";
            } catch (InvocationTargetException e) {
                if (e.getCause() instanceof OzonErrorException oe
                        && oe.getHttpStatus() == 429 && options.retryOn429()) {
                    sleep(2000);
                    job.method().invoke(job.target(), args);
                    return "OK";
                }
                throw e;
            }
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause() == null ? e : e.getCause();
            if (cause instanceof OzonErrorException oe) {
                int status = oe.getHttpStatus();
                String msg = String.valueOf(oe.getMessage());
                errors.put(job.label(), status + " " + brief(msg));
                if (status == 400) {
                    return "PARAM_400";
                }
                if (status == 404) {
                    return msg.contains("page not found") ? "GONE_404" : "NOTFOUND_404";
                }
                if (status == 403) {
                    return "AUTH_403";
                }
                if (status == 429) {
                    return "RATE_429";
                }
                return "HTTP_" + status;
            }
            errors.put(job.label(), brief(cause.toString()));
            return cause instanceof IOException ? "NET_IO" : "OTHER";
        } catch (Exception e) {
            errors.put(job.label(), brief(e.toString()));
            return "DISPATCH_ERR";
        }
    }

    private record Invocation(String service, Object target, Method method) {
        String label() {
            return service + "#" + method.getName();
        }
    }

    private List<Invocation> collectMethods() {
        Map<String, Invocation> uniq = new LinkedHashMap<>();
        // 门面的领域服务已归到 seller() 子类型下，遍历 SellerClient 的方法
        Object seller = client.seller();
        for (Method svcMethod : seller.getClass().getMethods()) {
            if (!svcMethod.getName().endsWith("Api")) {
                continue;
            }
            if (svcMethod.getParameterCount() != 0) {
                continue;
            }
            Object svc;
            try {
                svc = svcMethod.invoke(seller);
            } catch (Exception e) {
                continue;
            }
            if (svc == null) {
                continue;
            }
            for (Method m : svc.getClass().getMethods()) {
                if (isApiMethod(m)) {
                    uniq.putIfAbsent(svcMethod.getName() + "#" + m.getName(),
                            new Invocation(svcMethod.getName(), svc, m));
                }
            }
        }
        return new ArrayList<>(uniq.values());
    }

    private static boolean isApiMethod(Method m) {
        if (m.isSynthetic() || Modifier.isStatic(m.getModifiers())) {
            return false;
        }
        String name = m.getName();
        if (Set.of("hashCode", "equals", "toString", "close").contains(name)) {
            return false;
        }
        // 生成的 API 方法都声明 throws OzonErrorException；这是最可靠的判别
        for (Class<?> ex : m.getExceptionTypes()) {
            if (ex.getSimpleName().equals("OzonErrorException")) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------ 参数构造

    private static Object[] buildArgs(Method m, Map<String, Object> known) {
        Class<?>[] types = m.getParameterTypes();
        Object[] args = new Object[types.length];
        for (int i = 0; i < types.length; i++) {
            args[i] = fill(types[i], known, 0);
        }
        return args;
    }

    private static Object fill(Class<?> type, Map<String, Object> known, int depth) {
        if (depth > 4) {
            return null;
        }
        if (type == String.class) return "";
        if (type == int.class || type == Integer.class) return 0;
        if (type == long.class || type == Long.class) return 0L;
        if (type == double.class || type == Double.class) return 0.0;
        if (type == float.class || type == Float.class) return 0f;
        if (type == boolean.class || type == Boolean.class) return false;
        if (type == short.class || type == Short.class) return (short) 0;
        if (type == byte.class || type == Byte.class) return (byte) 0;
        if (type == char.class || type == Character.class) return 'a';
        if (List.class.isAssignableFrom(type)) return new ArrayList<>();
        if (Set.class.isAssignableFrom(type)) return new LinkedHashSet<>();
        if (Map.class.isAssignableFrom(type)) return new LinkedHashMap<>();
        if (type.isEnum()) return type.getEnumConstants()[0];
        if (type == LocalDate.class) return LocalDate.now();
        if (type == OffsetDateTime.class) return OffsetDateTime.now();
        if (type == LocalDateTime.class) return LocalDateTime.now();
        if (!type.getName().startsWith("io.github.syttz.ozon4j.model")) return null;

        Object obj;
        try {
            Constructor<?> ctor = type.getDeclaredConstructor();
            ctor.setAccessible(true);
            obj = ctor.newInstance();
        } catch (Exception e) {
            return null;
        }
        for (Field f : type.getDeclaredFields()) {
            if (Modifier.isStatic(f.getModifiers()) || f.isSynthetic()) {
                continue;
            }
            Object knownValue = lookupKnown(f.getName(), known);
            Object value = knownValue != null ? coerce(knownValue, f.getType()) : fill(f.getType(), known, depth + 1);
            if (value == null) {
                continue;
            }
            try {
                f.setAccessible(true);
                f.set(obj, value);
            } catch (Exception ignored) {
                // 某些字段可能不可写，跳过
            }
        }
        return obj;
    }

    private static Object lookupKnown(String fieldName, Map<String, Object> known) {
        Object direct = known.get(fieldName);
        if (direct != null) {
            return direct;
        }
        String norm = fieldName.toLowerCase().replace("_", "");
        for (var e : known.entrySet()) {
            if (e.getKey().toLowerCase().replace("_", "").equals(norm)) {
                return e.getValue();
            }
        }
        return switch (norm) {
            case "limit" -> known.get("limit");
            case "offset" -> known.get("offset");
            case "page" -> known.get("page");
            case "pagesize" -> known.get("page_size");
            default -> null;
        };
    }

    private static Object coerce(Object value, Class<?> target) {
        if (value == null || target.isInstance(value)) {
            return value;
        }
        try {
            if (target == long.class || target == Long.class) return ((Number) value).longValue();
            if (target == int.class || target == Integer.class) return ((Number) value).intValue();
            if (target == String.class) return String.valueOf(value);
        } catch (Exception ignored) {
            // 类型不兼容时放弃填充
        }
        return null;
    }

    // ------------------------------------------------------------------ 采集真实 ID

    /**
     * 用几个轻量只读接口采集真实 ID（类目、仓库），供后续填充必填字段。
     * 采集失败不影响扫描，只是成功率会低一些。
     */
    private Map<String, Object> harvest() {
        Map<String, Object> known = new LinkedHashMap<>();
        try {
            var tree = client.seller().categoryAPIApi().getTree(
                    io.github.syttz.ozon4j.model.categoryapi.V1GetTreeRequest.builder().build());
            if (tree != null && tree.getResult() != null && !tree.getResult().isEmpty()) {
                var top = tree.getResult().get(0);
                known.put("description_category_id", top.getDescriptionCategoryId());
                known.put("category_id", top.getDescriptionCategoryId());
                if (top.getChildren() != null && !top.getChildren().isEmpty()) {
                    var second = top.getChildren().get(0);
                    known.put("description_category_id_2lvl", second.getDescriptionCategoryId());
                    var third = second.getChildren() != null && !second.getChildren().isEmpty()
                            ? second.getChildren().get(0) : second;
                    if (third.getDescriptionCategoryId() != null) {
                        known.put("description_category_id_3lvl", third.getDescriptionCategoryId());
                    }
                    if (third.getTypeId() != null) {
                        known.put("type_id", third.getTypeId());
                    }
                }
            }
        } catch (Exception ignored) {
            // 采集失败继续，用默认值
        }
        known.put("limit", 100);
        known.put("offset", 0);
        known.put("page", 1);
        known.put("page_size", 100);
        return known;
    }

    // ------------------------------------------------------------------ 工具

    /** 令牌桶限速器：保证平均速率不超过配置值。 */
    private static final class RateLimiter {
        private final Semaphore permits;
        private final int capacity;

        RateLimiter(int perSecond) {
            this.capacity = perSecond;
            this.permits = new Semaphore(perSecond);
            ScheduledExecutorService refill = Executors.newSingleThreadScheduledExecutor(r -> {
                Thread t = new Thread(r, "sweep-rate-limiter");
                t.setDaemon(true);
                return t;
            });
            long periodMs = Math.max(1, 1000L / perSecond);
            refill.scheduleAtFixedRate(() -> {
                if (permits.availablePermits() < capacity) {
                    permits.release();
                }
            }, periodMs, periodMs, TimeUnit.MILLISECONDS);
        }

        void acquire() {
            try {
                permits.acquire();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static String brief(String s) {
        if (s == null) {
            return "null";
        }
        String one = s.replaceAll("\\s+", " ").strip();
        return one.length() > 140 ? one.substring(0, 140) + "..." : one;
    }
}
