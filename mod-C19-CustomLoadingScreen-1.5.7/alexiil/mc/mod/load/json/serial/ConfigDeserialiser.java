// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.serial;

import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import com.google.gson.JsonPrimitive;
import java.util.List;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.json.ConfigManager;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import alexiil.mc.mod.load.json.JsonVariable;
import alexiil.mc.mod.load.json.JsonAction;
import alexiil.mc.mod.load.json.JsonFactory;
import alexiil.mc.mod.load.json.JsonRenderingPart;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import alexiil.mc.mod.load.json.JsonConfig;

public enum ConfigDeserialiser implements IThrowingDeserialiser<JsonConfig>
{
    INSTANCE;
    
    @Override
    public JsonConfig deserialize0(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws InvalidExpressionException {
        if (json.isJsonObject()) {
            final JsonObject obj = json.getAsJsonObject();
            final JsonConfig parent = obj.has("parent") ? ((JsonConfig)JsonUtils.func_188174_a(obj, "parent", context, (Class)JsonConfig.class)) : null;
            final JsonRenderingPart[] renders = (JsonRenderingPart[])JsonUtils.func_188174_a(obj, "renders", context, (Class)JsonRenderingPart[].class);
            final JsonFactory[] factories = (JsonFactory[])JsonUtils.func_188174_a(obj, "factories", context, (Class)JsonFactory[].class);
            final JsonAction[] actions = (JsonAction[])JsonUtils.func_188174_a(obj, "actions", context, (Class)JsonAction[].class);
            final JsonVariable[] constants = (JsonVariable[])(obj.has("constants") ? JsonUtils.func_188174_a(obj, "constants", context, (Class)JsonVariable.JsonConstant[].class) : new JsonVariable[0]);
            final JsonVariable[] variables = (JsonVariable[])(obj.has("variables") ? JsonUtils.func_188174_a(obj, "variables", context, (Class)JsonVariable[].class) : new JsonVariable[0]);
            final List<String[]> functions = new ArrayList<String[]>();
            if (obj.has("functions")) {
                deserializeFunctions(obj.get("functions"), functions);
            }
            final JsonConfig cfg = new JsonConfig(parent, renders, functions.toArray(new String[0][]), factories, actions, constants, variables);
            cfg.setSource((JsonElement)obj);
            return cfg;
        }
        if (!json.isJsonPrimitive()) {
            throw new JsonSyntaxException("Expected an object or a string, found " + json);
        }
        final JsonPrimitive prim = json.getAsJsonPrimitive();
        if (prim.isString()) {
            return ConfigManager.getAsConfig(prim.getAsString());
        }
        throw new JsonSyntaxException("Expected an object or a string, found " + prim);
    }
    
    private static void deserializeFunctions(final JsonElement json, final List<String[]> functions) {
        if (!json.isJsonObject()) {
            return;
        }
        final JsonObject obj = json.getAsJsonObject();
        final Set<Map.Entry<String, JsonElement>> entrySet = obj.entrySet();
        for (final Map.Entry<String, JsonElement> entry : entrySet) {
            final String name = entry.getKey();
            final JsonElement jvalue = entry.getValue();
            final String value = jvalue.getAsString();
            functions.add(new String[] { name, value });
        }
    }
}
