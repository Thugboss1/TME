// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.serial;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.json.ConfigManager;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import alexiil.mc.mod.load.json.JsonRenderingPart;

public enum RenderingPartDeserialiser implements IThrowingDeserialiser<JsonRenderingPart>
{
    INSTANCE;
    
    @Override
    public JsonRenderingPart deserialize0(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws InvalidExpressionException {
        if (json.isJsonObject()) {
            final JsonObject obj = json.getAsJsonObject();
            JsonRenderingPart parent = null;
            if (obj.has("parent")) {
                parent = (JsonRenderingPart)context.deserialize(obj.get("parent"), (Type)JsonRenderingPart.class);
            }
            final JsonRenderingPart jrp = new JsonRenderingPart(parent, obj, context);
            jrp.setSource((JsonElement)obj);
            return jrp;
        }
        if (!json.isJsonPrimitive()) {
            throw new JsonSyntaxException("Expected an object or a string, found " + json);
        }
        final JsonPrimitive prim = json.getAsJsonPrimitive();
        if (prim.isString()) {
            return ConfigManager.getAsRenderingPart(prim.getAsString());
        }
        throw new JsonSyntaxException("Expected an object or a string, found " + prim);
    }
}
