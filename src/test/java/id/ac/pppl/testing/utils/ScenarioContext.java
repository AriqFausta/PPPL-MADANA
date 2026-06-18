package id.ac.pppl.testing.utils;

import java.util.HashMap;
import java.util.Map;

public final class ScenarioContext {
    private static final ThreadLocal<Map<String, Object>> STORE = ThreadLocal.withInitial(HashMap::new);

    private ScenarioContext() {
    }

    public static void put(String key, Object value) {
        STORE.get().put(key, value);
    }

    @SuppressWarnings("unchecked")
    public static <T> T get(String key, Class<T> type) {
        Object value = STORE.get().get(key);
        if (value == null) return null;
        return (T) value;
    }

    public static String getString(String key) {
        Object value = STORE.get().get(key);
        return value == null ? null : value.toString();
    }

    public static void clear() {
        STORE.get().clear();
    }
}
