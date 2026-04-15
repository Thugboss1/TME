// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.serial;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import java.util.Iterator;
import java.util.Set;
import com.google.gson.JsonObject;
import java.util.Map;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import alexiil.mc.mod.load.json.JsonVariable;

public enum VariableArrayDeserialiser implements IThrowingDeserialiser<JsonVariable[]>
{
    CONSTANTS(true), 
    VARIABLES(false);
    
    final boolean constant;
    
    private VariableArrayDeserialiser(final boolean constant) {
        this.constant = constant;
    }
    
    @Override
    public JsonVariable[] deserialize0(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws InvalidExpressionException {
        final JsonObject obj = json.getAsJsonObject();
        final Set<Map.Entry<String, JsonElement>> entrySet = obj.entrySet();
        final JsonVariable[] vars = new JsonVariable[entrySet.size()];
        int i = 0;
        for (final Map.Entry<String, JsonElement> entry : entrySet) {
            final String name = entry.getKey();
            final JsonElement jvalue = entry.getValue();
            final String value = jvalue.getAsString();
            final JsonVariable var = new JsonVariable(this.constant, name, value);
            var.setSource(jvalue);
            vars[i++] = var;
        }
        return vars;
    }
}
