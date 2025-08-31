package util;

import com.google.gson.*;
import java.util.Collection;


public final class JsonUtil {
    private static final Gson GSON = new GsonBuilder()
            .serializeNulls()
            .setPrettyPrinting()
            .create();


    private JsonUtil() {}


    /** Сериализация любого объекта в JSON (универсальный метод). */
    public static <T> String toJson(T obj) {
        return GSON.toJson(obj);
    }


    /** Сериализация любой коллекции (List, Set и т.п.) в JSON. */
    public static <T> String toJsonCollection(Collection<T> items) {
        return GSON.toJson(items);
    }


    /** Если нужно получить Gson напрямую (например, для адаптеров). */
    public static Gson gson() { return GSON; }
}