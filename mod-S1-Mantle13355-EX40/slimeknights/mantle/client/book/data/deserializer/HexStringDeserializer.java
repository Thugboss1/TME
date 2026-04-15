// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data.deserializer;

import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;

public class HexStringDeserializer implements JsonDeserializer<Integer>
{
    public Integer deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        if (json.isJsonPrimitive() && json.getAsJsonPrimitive().isNumber()) {
            return json.getAsInt();
        }
        if (json.isJsonPrimitive() && json.getAsJsonPrimitive().isString()) {
            try {
                final String s = json.getAsString();
                if (s.toLowerCase().startsWith("0b")) {
                    return Integer.parseInt(s.substring(2), 2);
                }
                if (s.toLowerCase().startsWith("0x")) {
                    return Integer.parseInt(s.substring(2), 16);
                }
            }
            catch (final NumberFormatException ex) {}
        }
        return null;
    }
}
