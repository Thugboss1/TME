// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.gson;

import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializer;
import com.google.gson.JsonDeserializer;

public abstract class SerializerBase<T> implements JsonDeserializer<T>, JsonSerializer<T>
{
    public T deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        return (T)context.deserialize(json, (Type)this.getType());
    }
    
    public JsonElement serialize(final T src, final Type typeOfSrc, final JsonSerializationContext context) {
        return context.serialize((Object)src);
    }
    
    public abstract Class<T> getType();
}
