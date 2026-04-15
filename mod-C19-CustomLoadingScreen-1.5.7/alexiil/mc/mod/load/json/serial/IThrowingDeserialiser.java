// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.serial;

import com.google.gson.JsonParseException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;

public interface IThrowingDeserialiser<T> extends JsonDeserializer<T>
{
    default T deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        try {
            return this.deserialize0(json, typeOfT, context);
        }
        catch (final InvalidExpressionException iee) {
            throw new JsonSyntaxException((Throwable)iee);
        }
    }
    
    T deserialize0(final JsonElement p0, final Type p1, final JsonDeserializationContext p2) throws InvalidExpressionException;
}
