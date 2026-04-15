// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.serial;

import alexiil.mc.mod.load.json.subtypes.JsonFactoryVariableChange;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.json.ConfigManager;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import alexiil.mc.mod.load.json.JsonFactory;

public enum FactoryDeserialiser implements IThrowingDeserialiser<JsonFactory>
{
    INSTANCE;
    
    private static final JsonPrimitive BUILTIN_CHANGE;
    
    @Override
    public JsonFactory deserialize0(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws InvalidExpressionException {
        if (json.isJsonObject()) {
            final JsonObject obj = json.getAsJsonObject();
            if (obj.has("parent")) {
                final JsonFactory factory = deserialise0(context, obj);
                factory.setSource((JsonElement)obj);
                return factory;
            }
            throw new JsonSyntaxException("Expected either a builtin parent, or a known existing parent!");
        }
        else {
            if (!json.isJsonPrimitive()) {
                throw new JsonSyntaxException("Expected an object or a string, found " + json);
            }
            final JsonPrimitive prim = json.getAsJsonPrimitive();
            if (prim.isString()) {
                return ConfigManager.getAsFactory(prim.getAsString());
            }
            throw new JsonSyntaxException("Expected an object or a string, found " + prim);
        }
    }
    
    private static JsonFactory deserialise0(final JsonDeserializationContext context, final JsonObject obj) {
        final JsonElement pe = obj.get("parent");
        if (FactoryDeserialiser.BUILTIN_CHANGE.equals((Object)pe)) {
            return new JsonFactoryVariableChange(null, obj, context);
        }
        final JsonFactory parent = (JsonFactory)context.deserialize(pe, (Type)JsonFactory.class);
        if (parent instanceof JsonFactoryVariableChange) {
            return new JsonFactoryVariableChange((JsonFactoryVariableChange)parent, obj, context);
        }
        throw new IllegalStateException("Unknown JsonFactory " + parent.getClass());
    }
    
    static {
        BUILTIN_CHANGE = new JsonPrimitive("builtin/change");
    }
}
