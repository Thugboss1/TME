// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.mc;

import java.util.Iterator;
import java.util.Map;
import java.util.Arrays;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class JsonUtils
{
    public static void set(final JsonObject root, final String[] path, final String key, final JsonElement element) {
        get(root, path).add(key, element);
    }
    
    public static JsonObject tryGet(final JsonObject root, final String[] path) {
        JsonObject current = root;
        for (int i = 0; i < path.length; ++i) {
            if (!current.has(path[i])) {
                return null;
            }
            final JsonElement e = current.get(path[i]);
            if (!e.isJsonObject()) {
                throw new RuntimeException("Could not create path " + Arrays.toString(path) + " in " + root);
            }
            current = (JsonObject)e;
        }
        return current;
    }
    
    public static JsonObject get(final JsonObject root, final String[] path) {
        JsonObject current = root;
        for (int i = 0; i < path.length; ++i) {
            if (current.has(path[i])) {
                final JsonElement e = current.get(path[i]);
                if (!e.isJsonObject()) {
                    throw new RuntimeException("Could not create path " + Arrays.toString(path) + " in " + root);
                }
                current = (JsonObject)e;
            }
            else {
                final JsonObject newObject = new JsonObject();
                current.add(path[i], (JsonElement)newObject);
                current = newObject;
            }
        }
        return current;
    }
    
    public static boolean cleanUp(final JsonObject json) {
        final Iterator iterator = json.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<String, JsonElement> type = iterator.next();
            if (type.getValue() instanceof JsonObject && cleanUp((JsonObject)type.getValue())) {
                iterator.remove();
            }
        }
        return json.size() == 0;
    }
}
