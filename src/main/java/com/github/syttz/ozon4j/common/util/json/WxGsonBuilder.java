package com.github.syttz.ozon4j.common.util.json;

/**
 * @author chenzj
 */
public class OzonGsonBuilder {
  private static final GsonBuilder INSTANCE = new GsonBuilder();
  private static volatile Gson GSON_INSTANCE;

  static {
    INSTANCE.disableHtmlEscaping();
    INSTANCE.registerTypeAdapter(OzonAccessToken.class, new OzonAccessTokenAdapter());
    INSTANCE.registerTypeAdapter(OzonError.class, new OzonErrorAdapter());
    INSTANCE.registerTypeAdapter(OzonMenu.class, new OzonMenuGsonAdapter());
    INSTANCE.registerTypeAdapter(OzonMediaUploadResult.class, new OzonMediaUploadResultAdapter());
    INSTANCE.registerTypeAdapter(OzonNetCheckResult.class, new OzonNetCheckResultGsonAdapter());

  }

  public static Gson create() {
    if (Objects.isNull(GSON_INSTANCE)) {
      synchronized (INSTANCE) {
        if (Objects.isNull(GSON_INSTANCE)) {
          GSON_INSTANCE = INSTANCE.create();
        }
      }
    }
    return GSON_INSTANCE;
  }

}