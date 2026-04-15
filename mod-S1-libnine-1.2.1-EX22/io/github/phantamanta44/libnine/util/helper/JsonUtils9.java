// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.helper;

import java.util.Iterator;
import java.util.Map;
import com.google.gson.JsonObject;
import java.util.Spliterator;
import java.util.stream.StreamSupport;
import java.util.stream.Stream;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.Gson;

public class JsonUtils9
{
    public static final Gson GSON;
    public static final JsonParser PARSER;
    private static final MirrorUtils.IMethod<? extends JsonElement> mDeepCopy;
    
    public static Stream<JsonElement> stream(final JsonArray array) {
        return StreamSupport.stream((Spliterator<JsonElement>)array.spliterator(), false);
    }
    
    public static <T extends JsonElement> T copy(final T o) {
        return (T)JsonUtils9.mDeepCopy.invoke(o, new Object[0]);
    }
    
    public static void merge(final JsonObject base, final JsonObject merger) {
        for (final Map.Entry<String, JsonElement> entry : merger.entrySet()) {
            final JsonElement baseElem = base.get((String)entry.getKey());
            if (entry.getValue().isJsonObject()) {
                if (baseElem != null && baseElem.isJsonObject()) {
                    merge(baseElem.getAsJsonObject(), entry.getValue().getAsJsonObject());
                }
                else {
                    base.add((String)entry.getKey(), copy(entry.getValue()));
                }
            }
            else {
                base.add((String)entry.getKey(), copy(entry.getValue()));
            }
        }
    }
    
    public static <T extends JsonElement> T mergeCloning(final T base, final T merger) {
        if (base.isJsonObject()) {
            final JsonObject result = copy(base.getAsJsonObject());
            merge(result, (JsonObject)merger);
            return (T)result;
        }
        return copy(merger);
    }
    
    static {
        GSON = new Gson();
        PARSER = new JsonParser();
        mDeepCopy = MirrorUtils.reflectMethod(JsonElement.class, "deepCopy", (Class<?>[])new Class[0]);
    }
}
